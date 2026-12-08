package com.dragonminez.common.network.C2S;

import com.dragonminez.common.combat.clash.BeamClashManager;
import com.dragonminez.common.network.PacketRateLimiter;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.FriendlyByteBuf;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.server.level.ServerPlayer;
import com.dragonminez.common.network.PacketContext;


public class BeamClashInputC2S {
	private final float pressTime;
	private final float marker;

	public BeamClashInputC2S(float pressTime, float marker) {
		this.pressTime = pressTime;
		this.marker = marker;
	}

	public BeamClashInputC2S(FriendlyByteBuf buf) {
		this.pressTime = buf.readFloat();
		this.marker = buf.readFloat();
	}

	public void toBytes(FriendlyByteBuf buf) {
		buf.writeFloat(pressTime);
		buf.writeFloat(marker);
	}

	public static void handle(BeamClashInputC2S msg, PacketContext ctx) {
		ctx.enqueueWork(() -> {
			ServerPlayer player = ctx.getSender();
			if (player == null) return;
			if (!PacketRateLimiter.allow(player.getUUID(), "beam_clash_press", player.level().getGameTime(), 1L)) return;
			BeamClashManager.handlePlayerPress(player, msg.pressTime, msg.marker);
		});
		ctx.setPacketHandled(true);
	}
}
