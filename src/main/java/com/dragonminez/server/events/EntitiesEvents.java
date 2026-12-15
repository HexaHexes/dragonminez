package com.dragonminez.server.events;

import com.dragonminez.common.stats.techniques.KiType;

import com.dragonminez.common.config.ConfigManager;
import com.dragonminez.common.config.EntitiesConfig;
import com.dragonminez.common.init.EntityAttributes;
import com.dragonminez.common.init.MainDamageTypes;
import com.dragonminez.common.init.MainEffects;
import com.dragonminez.common.init.entities.ITextureVariant;
import com.dragonminez.common.init.entities.MastersEntity;
import com.dragonminez.common.init.entities.ki.AbstractKiProjectile;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.damagesource.DamageSource;
import com.dragonminez.common.init.entities.sagas.DBSagasEntity;
import com.dragonminez.common.network.NetworkHandler;
import com.dragonminez.common.network.S2C.AppearanceSyncS2C;
import com.dragonminez.common.network.S2C.StatsSyncS2C;
import com.dragonminez.common.network.C2S.SummonPlayerShadowDummyC2S;
import com.dragonminez.common.init.entities.ShadowDummyEntity;
import com.dragonminez.common.quest.Difficulty;
import com.dragonminez.common.stats.StatsCapability;
import com.dragonminez.common.stats.StatsProvider;
import com.dragonminez.server.world.dimension.SacredKaiDimension;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.animal.MushroomCow;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraft.server.MinecraftServer;
import com.dragonminez.common.quest.QuestService;
import com.dragonminez.server.world.data.PartySavedData;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * The entity-lifecycle logic (issue HexaHexes/dragonminez#111): the quest-entity
 * stats configuration, the stun mechanics, the ki-hit slow, the quest tethering
 * and the Instant-Transmission master interactions.
 *
 * <p>Converted to loader-neutral methods (the former {@code @SubscribeEvent}
 * handlers now live in the forge glue as thin delegations). The cancel-shaped
 * queries (the stunned-attacker veto) return booleans; the observers take the
 * vanilla arguments directly. The fabric wiring lands with this file's
 * compile - the stats/quest refs keep it gated for now.
 */
public class EntitiesEvents {

	private static final double QUEST_TETHER_RANGE_SQR = 31250.0;
	private static final double SHADOW_DUMMY_TETHER_SQR = 100.0 * 100.0;

	private static final int QUEST_COMBAT_TICK_INTERVAL = 20;
	private static final int QUEST_COMBAT_GRACE_TICKS = 100;

	public static void onEntityJoinWorld(Level level, Entity eventEntity) {
		if (level.isClientSide() || !(eventEntity instanceof LivingEntity entity)) return;
		if (entity.getPersistentData().getBoolean("dmz_stats_configured")) return;

		Difficulty difficulty = Difficulty.fromName(entity.getPersistentData().getString("dmz_difficulty"));
		double hpMult = difficulty.hpMultiplier();
		double dmgMult = difficulty.damageMultiplier();

		boolean isQuestEntity = entity.getPersistentData().contains("dmz_quest_hp");

		if (isQuestEntity) {
			double finalHealth = entity.getPersistentData().getDouble("dmz_quest_hp") * hpMult;
			double finalMelee = entity.getPersistentData().getDouble("dmz_quest_melee") * dmgMult;
			double finalKi = entity.getPersistentData().getDouble("dmz_quest_ki") * dmgMult;

			applyStatsToEntity(entity, finalHealth, finalMelee, finalKi);

			if (entity.getPersistentData().contains("dmz_quest_texture_variant") && entity instanceof ITextureVariant variantEntity) {
				variantEntity.setTextureVariant(entity.getPersistentData().getInt("dmz_quest_texture_variant"));
			}

			if (entity.getPersistentData().contains("dmz_quest_ai_tier") && entity instanceof DBSagasEntity sagasEntity) {
				sagasEntity.setAiTierById(entity.getPersistentData().getInt("dmz_quest_ai_tier"));
			}

			if (entity.getPersistentData().getBoolean("dmz_quest_no_transform") && entity instanceof DBSagasEntity sagasEntity) {
				sagasEntity.setTransformationDisabled(true);
			}
		} else {
			String registryName = BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType()).toString();
			EntitiesConfig.EntityStats defaultStats = ConfigManager.getEntityStats(registryName);

			if (defaultStats != null) {
				double finalHealth = (defaultStats.getHealth() != null ? defaultStats.getHealth() : 20.0) * hpMult;
				double finalMelee = (defaultStats.getMeleeDamage() != null ? defaultStats.getMeleeDamage() : 1.0) * dmgMult;
				double finalKi = (defaultStats.getKiDamage() != null ? defaultStats.getKiDamage() : 1.0) * dmgMult;

				applyStatsToEntity(entity, finalHealth, finalMelee, finalKi);
			}
		}

		entity.getPersistentData().putBoolean("dmz_stats_configured", true);
	}

	public static void onMooshroomSpawnVariant(Level level, Entity eventEntity) {
		if (level.isClientSide()) return;
		if (!(eventEntity instanceof MushroomCow cow)) return;
		if (!level.dimension().equals(SacredKaiDimension.SACREDKAI_KEY)) return;
		if (cow.getPersistentData().getBoolean("dmz_mooshroom_variant")) return;
		cow.getPersistentData().putBoolean("dmz_mooshroom_variant", true);
		if (cow.getRandom().nextBoolean()) {
			cow.setVariant(MushroomCow.MushroomType.BROWN);
		}
	}

	/**
	 * The stunned-attacker veto: {@code true} when the attack must be canceled
	 * because the direct attacker carries the stun effect.
	 */
	public static boolean shouldCancelAttack(Level targetLevel, DamageSource source) {
		if (targetLevel.isClientSide()) return false;
		return source.getDirectEntity() instanceof LivingEntity attacker
				&& attacker.hasEffect(MainEffects.STUN.get());
	}

	public static void onStunApplied(LivingEntity entity, MobEffectInstance effect) {
		if (entity.level().isClientSide() || entity instanceof Player) return;
		if (effect.getEffect() != MainEffects.STUN.get()) return;

		if (entity instanceof DBSagasEntity saga && saga.isCasting()) {
			saga.stopCasting();
		}

		List<AbstractKiProjectile> owned = entity.level().getEntitiesOfClass(AbstractKiProjectile.class,
				entity.getBoundingBox().inflate(64.0),
				p -> p.getOwner() != null && p.getOwner().getUUID().equals(entity.getUUID()));
		for (AbstractKiProjectile projectile : owned) projectile.discard();
	}

	public static void onStunnedEntityTick(LivingEntity entity) {
		if (entity.level().isClientSide() || entity instanceof Player) return;
		if (!entity.hasEffect(MainEffects.STUN.get())) return;

		Vec3 movement = entity.getDeltaMovement();
		entity.setDeltaMovement(0.0D, Math.min(movement.y, 0.0D), 0.0D);
		if (entity instanceof Mob mob) {
			mob.getNavigation().stop();
			mob.setJumping(false);
		}
	}

	private static final int KI_SLOW_DURATION_TICKS = 30;

	public static void onKiHitSlow(LivingEntity entity, DamageSource source, float amount) {
		if (entity.level().isClientSide()) return;
		if (amount <= 0.0f) return;
		if (!MainDamageTypes.isKiblastDamage(source)) return;
		if (isSmallKiBlast(source)) return;
		entity.addEffect(new MobEffectInstance(MainEffects.KI_SLOW.get(), KI_SLOW_DURATION_TICKS, 0, false, false, true));
	}

	private static boolean isSmallKiBlast(DamageSource source) {
		return source.getDirectEntity() instanceof AbstractKiProjectile projectile
				&& projectile.getKiType() == KiType.SMALL_BALL;
	}

	private static void applyStatsToEntity(LivingEntity entity, double health, double melee, double ki) {
		if (entity.getAttributes().hasAttribute(Attributes.MAX_HEALTH)) {
			entity.getAttribute(Attributes.MAX_HEALTH).setBaseValue(health);
			entity.heal((float) health);
		}
		if (entity.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE)) {
			entity.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(melee);
		}
		if (entity.getAttributes().hasAttribute(EntityAttributes.KI_BLAST_DAMAGE.get())) {
			entity.getAttribute(EntityAttributes.KI_BLAST_DAMAGE.get()).setBaseValue(ki);
		}
	}

	public static void onPlayerLoggedOut(ServerPlayer player) {
		if (!player.level().isClientSide()) {
			cleanupQuestEntities(player.serverLevel(), player.getUUID());
		}
	}

	public static void onPlayerChangedDimension(ServerPlayer player, net.minecraft.resources.ResourceKey<Level> from) {
		if (!player.level().isClientSide()) {
			ServerLevel oldLevel = player.getServer().getLevel(from);
			if (oldLevel != null) cleanupQuestEntities(oldLevel, player.getUUID());
		}
	}

	public static void onPlayerRespawn(ServerPlayer player) {
		if (!player.level().isClientSide()) {
			cleanupQuestEntities(player.serverLevel(), player.getUUID());
		}
	}

	public static void onEntityTick(LivingEntity entity) {
		if (entity.level().isClientSide() || entity.tickCount % 1000 != 0) return;

		if (!entity.getPersistentData().contains("dmz_quest_owner")) return;

		String ownerUUIDStr = entity.getPersistentData().getString("dmz_quest_owner");
		try {
			UUID ownerUUID = UUID.fromString(ownerUUIDStr);
			MinecraftServer server = entity.getServer();

			if (entity.getPersistentData().contains(QuestService.QUEST_KEY_TAG)) {
				if (!hasQuestGuardianInRange(server, entity, ownerUUID, null)) {
					entity.discard();
				}
				return;
			}

			ServerPlayer player = server.getPlayerList().getPlayer(ownerUUID);

			if (entity instanceof ShadowDummyEntity shadow && entity.getPersistentData().getBoolean(SummonPlayerShadowDummyC2S.TAG_PLAYER_SHADOW)) {
				if (player == null || player.level() != entity.level() || entity.distanceToSqr(player) > SHADOW_DUMMY_TETHER_SQR) {
					SummonPlayerShadowDummyC2S.dismissByDummy(shadow);
				}
				return;
			}

			if (player == null || player.level() != entity.level() || entity.distanceToSqr(player) > QUEST_TETHER_RANGE_SQR) {
				entity.discard();
			}
		} catch (Exception e) {
			entity.discard();
		}
	}

	public static void onQuestCombatTick(LivingEntity entity) {
		if (entity.level().isClientSide() || entity.tickCount % QUEST_COMBAT_TICK_INTERVAL != 0) return;
		if (!(entity instanceof Mob mob)) return;
		if (!mob.getPersistentData().contains(QuestService.QUEST_KEY_TAG)
				|| !mob.getPersistentData().contains(QuestService.QUEST_OWNER_TAG)) return;

		MinecraftServer server = mob.getServer();
		if (server == null) return;

		UUID ownerUUID;
		try {
			ownerUUID = UUID.fromString(mob.getPersistentData().getString(QuestService.QUEST_OWNER_TAG));
		} catch (IllegalArgumentException e) {
			return;
		}

		boolean anyLivingGuardian = false;
		ServerPlayer nearestLivingInRange = null;
		double nearestSqr = Double.MAX_VALUE;
		for (ServerPlayer guardian : questGuardians(server, ownerUUID)) {
			if (guardian.isDeadOrDying() || guardian.isSpectator()) continue;
			anyLivingGuardian = true;
			if (guardian.level() != mob.level()) continue;
			double distSqr = mob.distanceToSqr(guardian);
			if (distSqr <= QUEST_TETHER_RANGE_SQR && distSqr < nearestSqr) {
				nearestSqr = distSqr;
				nearestLivingInRange = guardian;
			}
		}

		if (!anyLivingGuardian) {
			if (mob.tickCount >= QUEST_COMBAT_GRACE_TICKS) mob.discard();
			return;
		}

		LivingEntity current = mob.getTarget();
		if ((current == null || !current.isAlive()) && nearestLivingInRange != null) {
			mob.setTarget(nearestLivingInRange);
		}
	}

	public static void cleanupQuestEntities(ServerLevel level, UUID playerUUID) {
		String uuidStr = playerUUID.toString();
		MinecraftServer server = level.getServer();

		for (Entity entity : level.getAllEntities()) {
			if (!(entity instanceof LivingEntity)) continue;
			if (!entity.getPersistentData().contains("dmz_quest_owner")) continue;

			String ownerUUID = entity.getPersistentData().getString("dmz_quest_owner");
			if (!ownerUUID.equals(uuidStr)) continue;

			if (entity instanceof ShadowDummyEntity shadow && shadow.getPersistentData().getBoolean(SummonPlayerShadowDummyC2S.TAG_PLAYER_SHADOW)) {
				SummonPlayerShadowDummyC2S.dismissByDummy(shadow);
				continue;
			}

			if (entity.getPersistentData().contains(QuestService.QUEST_KEY_TAG)
					&& hasQuestGuardianInRange(server, entity, playerUUID, playerUUID)) {
				continue;
			}

			entity.discard();
		}
	}

	private static boolean hasQuestGuardianInRange(MinecraftServer server, Entity questEntity, UUID ownerUUID, UUID excluded) {
		for (ServerPlayer guardian : questGuardians(server, ownerUUID)) {
			if (excluded != null && guardian.getUUID().equals(excluded)) continue;
			if (guardian.level() == questEntity.level() && questEntity.distanceToSqr(guardian) <= QUEST_TETHER_RANGE_SQR) {
				return true;
			}
		}
		return false;
	}

	private static List<ServerPlayer> questGuardians(MinecraftServer server, UUID ownerUUID) {
		List<ServerPlayer> guardians = new ArrayList<>();
		if (server == null || ownerUUID == null) return guardians;

		PartySavedData.PartyInstance party = PartySavedData.get(server).getPartyOf(ownerUUID);
		if (party != null) {
			for (UUID memberId : party.getMembers()) {
				ServerPlayer member = server.getPlayerList().getPlayer(memberId);
				if (member != null) guardians.add(member);
			}
			return guardians;
		}

		ServerPlayer owner = server.getPlayerList().getPlayer(ownerUUID);
		if (owner != null) guardians.add(owner);
		return guardians;
	}

	public static void onEntityInteract(Player player, Entity target, Level level) {
		if (level.isClientSide) return;
		if (!(target instanceof MastersEntity master)) return;
		if (!(player instanceof ServerPlayer serverPlayer)) return;
		StatsProvider.get(serverPlayer).ifPresent(data -> {
			// Only players who know Instant Transmission can memorize a master's Ki signature.
			if (data.getSkills().getSkillLevel("instant_transmission") < 1) return;

			String masterId = master.getStringUUID();
			boolean alreadyKnown = data.getCharacter().getInteractedMasters().containsKey(masterId);

			String dimId = serverPlayer.level().dimension().location().toString();
			data.getCharacter().addInteractedMaster(masterId, master.getName().getString(), dimId, master.blockPosition());
			NetworkHandler.sendToTrackingEntityAndSelf(new AppearanceSyncS2C(serverPlayer), serverPlayer);

			if (!alreadyKnown) {
				serverPlayer.displayClientMessage(
						Component.translatable("message.dragonminez.instant_transmission.ki_learned", master.getName()), false);
			}
		});
	}
}
