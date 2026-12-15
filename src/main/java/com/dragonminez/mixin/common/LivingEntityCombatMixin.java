package com.dragonminez.mixin.common;

import com.dragonminez.common.combat.logic.player.PlayerAttackHelper;
import com.dragonminez.common.combat.logic.player.PlayerAttackProperties;
import com.dragonminez.common.init.entities.IBattlePower;
import com.dragonminez.common.init.entities.MobBattlePowerHelper;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * The combat/stats half of the {@link LivingEntity} mixin surface (issue
 * HexaHexes/dragonminez#111): the knockdown visibility, the battle power, and
 * the off-hand attribute swap. Split from {@link LivingEntityMixin} (which
 * keeps the health-restore, death/heal hooks and knockback) because these
 * handlers reference the stats/combat trees - this half is owned by the server
 * tree's port and stays out of the interim fabric compile.
 */
@Mixin(LivingEntity.class)
public abstract class LivingEntityCombatMixin implements IBattlePower {
	@Shadow public abstract float getMaxHealth();
	@Shadow public abstract AttributeMap getAttributes();

	@Unique
	public int battlePower = 0;

	@Inject(method = "canBeSeenAsEnemy()Z", at = @At("HEAD"), cancellable = true)
	private void dragonminez$hideKnockedDownPlayers(CallbackInfoReturnable<Boolean> cir) {
		if (!((Object) this instanceof Player player)) return;
		com.dragonminez.common.stats.StatsProvider.get(player).ifPresent(data -> {
			if (data.getStatus().isKnockedDown() || com.dragonminez.server.util.BabaReviveService.isHiddenFromMobs(data)) cir.setReturnValue(false);
		});
	}

	@Override
	public int getBattlePower() {
		if (this.battlePower == 0) {
			LivingEntity self = (LivingEntity) (Object) this;
			boolean accurate = com.dragonminez.common.config.ConfigManager.getCombatConfig().getAccurateMobBattlePower()
					&& self instanceof net.minecraft.world.entity.Mob
					&& !MobBattlePowerHelper.isDmzManaged(self);
			if (accurate) {
				this.battlePower = MobBattlePowerHelper.calculate(self);
			} else {
				double attackDamage = 0;
				if (this.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE)) attackDamage = this.getAttributes().getValue(Attributes.ATTACK_DAMAGE);
				this.battlePower = (int) (this.getMaxHealth() + attackDamage * 5);
			}
		}
		return Math.max(5, this.battlePower);
	}

	@Override
	public void setBattlePower(int power) {
		this.battlePower = power;
	}

	@Inject(method = "getAttributeValue*", at = @At("HEAD"), cancellable = true)
	public void dragonminez$getAttributeValue_Inject(Holder<Attribute> attribute, CallbackInfoReturnable<Double> cir) {
		Object object = this;
		if (object instanceof Player player) {
			var comboCount = ((PlayerAttackProperties) player).dragonminez$getComboCount();
			if (player.level().isClientSide
					&& comboCount > 0
					&& PlayerAttackHelper.shouldAttackWithOffHand(player, comboCount)) {

				PlayerAttackHelper.offhandAttributes(player, () -> {
					var value = player.getAttributes().getValue(attribute.value());
					cir.setReturnValue(value);
				});
				cir.cancel();
			}
		}
	}
}
