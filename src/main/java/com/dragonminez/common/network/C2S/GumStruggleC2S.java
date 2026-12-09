package com.dragonminez.common.network.C2S;

import com.dragonminez.common.init.entities.ki.GumBindEntity;
import com.dragonminez.common.network.PacketRateLimiter;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.FriendlyByteBuf;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.server.level.ServerPlayer;


public class GumStruggleC2S {

	public GumStruggleC2S() {
	}

	public GumStruggleC2S(FriendlyByteBuf buffer) {
	}

	public void encode(FriendlyByteBuf buffer) {
	}

	public void handle(PacketContext contextSupplier) {
				contextSupplier.enqueueWork(() -> {
			ServerPlayer player = contextSupplier.sender();
			if (player == null || !player.isAlive()) return;
			if (!PacketRateLimiter.allow(player.getUUID(), "gum_struggle", player.level().getGameTime(), 2L)) return;
			GumBindEntity.struggle(player);
		});
		contextSupplier.setPacketHandled(true);
	}
}
