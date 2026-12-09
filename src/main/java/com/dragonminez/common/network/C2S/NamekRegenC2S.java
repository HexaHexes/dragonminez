package com.dragonminez.common.network.C2S;

import com.dragonminez.common.network.PacketRateLimiter;
import com.dragonminez.common.racial.impl.NamekAssimilation;
import com.dragonminez.common.stats.StatsCapability;
import com.dragonminez.common.stats.StatsProvider;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.FriendlyByteBuf;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.server.level.ServerPlayer;


public class NamekRegenC2S {

	public NamekRegenC2S() {
	}

	public NamekRegenC2S(FriendlyByteBuf ignored) {
	}

	public void encode(FriendlyByteBuf ignored) {
	}

	public void handle(PacketContext contextSupplier) {
				contextSupplier.enqueueWork(() -> {
			ServerPlayer player = contextSupplier.sender();
			if (player == null) return;
			if (!PacketRateLimiter.allow(player.getUUID(), "namek_regen", player.level().getGameTime(), 20L)) return;

			StatsProvider.get(StatsCapability.INSTANCE, player).ifPresent(data -> {
				if (data.getStatus().isStunned()) return;
				if (!"namekian".equals(data.getCharacter().getRaceName())) return;
				NamekAssimilation.startRegen(player, data);
			});
		});
		contextSupplier.setPacketHandled(true);
	}
}
