package com.dragonminez.common.network.C2S;

import com.dragonminez.common.network.PacketRateLimiter;
import com.dragonminez.common.racial.capture.CaptureRequest;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.FriendlyByteBuf;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.server.level.ServerPlayer;


public class RacialRequestReplyC2S {
	private final boolean accepted;

	public RacialRequestReplyC2S(boolean accepted) {
		this.accepted = accepted;
	}

	public RacialRequestReplyC2S(FriendlyByteBuf buf) {
		this.accepted = buf.readBoolean();
	}

	public void encode(FriendlyByteBuf buf) {
		buf.writeBoolean(accepted);
	}

	public void handle(PacketContext contextSupplier) {
				contextSupplier.enqueueWork(() -> {
			ServerPlayer player = contextSupplier.sender();
			if (player == null) return;
			if (!PacketRateLimiter.allow(player.getUUID(), "racial_request_reply", player.level().getGameTime(), 20L)) return;

			CaptureRequest.reply(player, accepted);
		});
		contextSupplier.setPacketHandled(true);
	}
}
