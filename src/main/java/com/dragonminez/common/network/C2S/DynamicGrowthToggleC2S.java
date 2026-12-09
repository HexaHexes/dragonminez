package com.dragonminez.common.network.C2S;

import com.dragonminez.common.config.ConfigManager;
import com.dragonminez.common.network.StatsDeltaSync;
import com.dragonminez.common.stats.StatsCapability;
import com.dragonminez.common.stats.StatsProvider;
import com.dragonminez.common.stats.extras.DynamicGrowthStat;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.FriendlyByteBuf;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.server.level.ServerPlayer;


public class DynamicGrowthToggleC2S {

	private final String stat;
	private final boolean enabled;

	public DynamicGrowthToggleC2S(String stat, boolean enabled) {
		this.stat = stat;
		this.enabled = enabled;
	}

	public DynamicGrowthToggleC2S(FriendlyByteBuf buffer) {
		this.stat = buffer.readUtf(16);
		this.enabled = buffer.readBoolean();
	}

	public void encode(FriendlyByteBuf buffer) {
		buffer.writeUtf(stat);
		buffer.writeBoolean(enabled);
	}

	public void handle(PacketContext contextSupplier) {
				contextSupplier.enqueueWork(() -> {
			ServerPlayer player = contextSupplier.sender();
			if (player == null) return;
			if (!ConfigManager.getServerConfig().getDynamicGrowth().isEnabled()) return;

			DynamicGrowthStat parsed;
			try {
				parsed = DynamicGrowthStat.valueOf(stat);
			} catch (IllegalArgumentException e) {
				return;
			}

			StatsProvider.get(StatsCapability.INSTANCE, player).ifPresent(data -> {
				if (data.getDynamicGrowth().isGrowthEnabled(parsed) == enabled) return;
				data.getDynamicGrowth().setGrowthEnabled(parsed, enabled);
				StatsDeltaSync.markDirty(player);
			});
		});
		contextSupplier.setPacketHandled(true);
	}
}
