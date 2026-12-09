package com.dragonminez.common.network.C2S;

import com.dragonminez.common.network.PacketRateLimiter;
import com.dragonminez.server.world.worldboss.WorldBossManager;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.FriendlyByteBuf;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.server.level.ServerPlayer;
import com.dragonminez.common.network.PacketContext;


public class WorldBossReviveC2S {
	private final int targetEntityId;

	public WorldBossReviveC2S(int targetEntityId) {
		this.targetEntityId = targetEntityId;
	}

	public WorldBossReviveC2S(FriendlyByteBuf buf) {
		this.targetEntityId = buf.readVarInt();
	}

	public void encode(FriendlyByteBuf buf) {
		buf.writeVarInt(targetEntityId);
	}

	public void handle(PacketContext ctx) {
				ctx.enqueueWork(() -> {
			ServerPlayer player = ctx.sender();
			if (player == null) return;
			if (!PacketRateLimiter.allow(player.getUUID(), "worldboss_revive", player.level().getGameTime(), 10L)) return;
			WorldBossManager.requestRevive(player, targetEntityId);
		});
		ctx.setPacketHandled(true);
	}
}
