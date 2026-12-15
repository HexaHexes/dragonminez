package com.dragonminez.common.network.C2S;

import com.dragonminez.common.init.MainEntities;
import com.dragonminez.common.init.entities.SpacePodEntity;
import com.dragonminez.common.network.PacketRateLimiter;
import com.dragonminez.common.spacepod.SpacePodDestinationDefinition;
import com.dragonminez.common.spacepod.SpacePodDestinationRegistry;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.FriendlyByteBuf;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.resources.ResourceKey;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.resources.ResourceLocation;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.server.level.ServerLevel;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.server.level.ServerPlayer;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.world.entity.Entity;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.world.level.Level;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.world.phys.Vec3;
import com.dragonminez.common.init.registry.RLCompat;


public class TravelToPlanetC2S {
	private final String destinationId;

	public TravelToPlanetC2S(String destinationId) {
		this.destinationId = destinationId;
	}

	public static void encode(TravelToPlanetC2S msg, FriendlyByteBuf buf) {
		buf.writeUtf(msg.destinationId, 256);
	}

	public static TravelToPlanetC2S decode(FriendlyByteBuf buf) {
		return new TravelToPlanetC2S(buf.readUtf(256));
	}

	public void handle(PacketContext context) {
		context.enqueueWork(() -> {
			ServerPlayer player = context.sender();
			if (player == null || !player.isAlive()) return;
			if (!(player.getVehicle() instanceof SpacePodEntity)) return;
			if (!PacketRateLimiter.allow(player.getUUID(), "space_pod_travel", player.level().getGameTime(), 20L)) return;

			ServerLevel currentLevel = player.serverLevel();
			SpacePodDestinationDefinition destination = SpacePodDestinationRegistry.getServerDestination(destinationId);
			if (destination == null || !destination.unlockRules().test(player)) {
				return;
			}

			ResourceLocation targetId = RLCompat.tryParse(destination.dimension());
			if (targetId == null) {
				return;
			}

			ResourceKey<Level> targetKey = ResourceKey.create(net.minecraft.core.registries.Registries.DIMENSION, targetId);
			ServerLevel targetLevel = player.server.getLevel(targetKey);
			if (targetLevel == null || targetLevel == currentLevel) {
				return;
			}

			Entity vehicle = player.getVehicle();
			player.stopRiding();
			if (vehicle instanceof SpacePodEntity ownPod) {
				ownPod.discard();
			}

			Vec3 targetPos = destination.resolvePosition(player.position());
			player.teleportTo(targetLevel, targetPos.x, targetPos.y, targetPos.z, player.getYRot(), player.getXRot());

			SpacePodEntity newPod = new SpacePodEntity(MainEntities.SPACE_POD.get(), targetLevel);
			newPod.setPos(targetPos.x, targetPos.y, targetPos.z);

			if (targetLevel.addFreshEntity(newPod)) {
				player.startRiding(newPod);
			}
		});
		context.setPacketHandled(true);
	}
}
