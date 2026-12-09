package com.dragonminez.common.network.C2S;

import com.dragonminez.common.network.PacketRateLimiter;
import com.dragonminez.common.racial.RacialContext;
import com.dragonminez.common.racial.RacialRegistry;
import com.dragonminez.common.stats.StatsCapability;
import com.dragonminez.common.stats.StatsProvider;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.FriendlyByteBuf;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.server.level.ServerPlayer;


public class RacialSecondaryActionC2S {

	public RacialSecondaryActionC2S() {
	}

	public RacialSecondaryActionC2S(FriendlyByteBuf ignored) {
	}

	public void encode(FriendlyByteBuf ignored) {
	}

	public void handle(PacketContext contextSupplier) {
				contextSupplier.enqueueWork(() -> {
			ServerPlayer player = contextSupplier.sender();
			if (player == null) return;
			if (!PacketRateLimiter.allow(player.getUUID(), "racial_secondary_action", player.level().getGameTime(), 20L)) return;

			StatsProvider.get(StatsCapability.INSTANCE, player).ifPresent(data -> {
				if (data.getStatus().isStunned()) return;
				RacialRegistry.forPlayer(data).ifPresent(ability -> ability.onSecondaryActivate(new RacialContext(player, data)));
			});
		});
		contextSupplier.setPacketHandled(true);
	}
}
