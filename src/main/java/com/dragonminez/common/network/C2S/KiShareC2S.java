package com.dragonminez.common.network.C2S;

import com.dragonminez.common.network.PacketRateLimiter;
import com.dragonminez.server.events.players.KiShareService;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.FriendlyByteBuf;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.server.level.ServerPlayer;


public class KiShareC2S {
	private static final int NO_TARGET = -1;

	private final boolean start;
	private final int targetId;

	private KiShareC2S(boolean start, int targetId) {
		this.start = start;
		this.targetId = targetId;
	}

	public static KiShareC2S start(int targetId) {
		return new KiShareC2S(true, targetId);
	}

	public static KiShareC2S stop() {
		return new KiShareC2S(false, NO_TARGET);
	}

	public KiShareC2S(FriendlyByteBuf buffer) {
		this.start = buffer.readBoolean();
		this.targetId = buffer.readVarInt();
	}

	public void encode(FriendlyByteBuf buffer) {
		buffer.writeBoolean(start);
		buffer.writeVarInt(targetId);
	}

	public void handle(PacketContext contextSupplier) {
				contextSupplier.enqueueWork(() -> {
			ServerPlayer player = contextSupplier.sender();
			if (player == null) return;
			if (!start) {
				KiShareService.requestStop(player);
				return;
			}
			if (!PacketRateLimiter.allow(player.getUUID(), "kiShareStart", player.level().getGameTime(), 5L)) return;
			KiShareService.requestStart(player, targetId);
		});
		contextSupplier.setPacketHandled(true);
	}
}
