package com.dragonminez.common.network.C2S;

import com.dragonminez.common.network.NetworkHandler;
import com.dragonminez.common.network.S2C.ProgressionSyncS2C;
import com.dragonminez.common.stats.StatsCapability;
import com.dragonminez.common.stats.StatsProvider;
import com.dragonminez.common.stats.techniques.ReviveTechniqueData;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.chat.Component;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.FriendlyByteBuf;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.server.level.ServerPlayer;

import java.util.function.Supplier;

public class DeleteTechniqueC2S {
	private final String techniqueId;

	public DeleteTechniqueC2S(String techniqueId) {
		this.techniqueId = techniqueId;
	}

	public DeleteTechniqueC2S(FriendlyByteBuf buf) {
		this.techniqueId = buf.readUtf();
	}

	public void toBytes(FriendlyByteBuf buf) {
		buf.writeUtf(this.techniqueId);
	}

	public boolean handle(PacketContext supplier) {
				supplier.enqueueWork(() -> {
			ServerPlayer player = supplier.sender();
			if (player != null) {
				StatsProvider.get(StatsCapability.INSTANCE, player).ifPresent(data -> {
					if (data.getStatus().isFused() || data.getStatus().getFusionPartnerUUID() != null) {
						player.displayClientMessage(Component.translatable("message.dragonminez.fusion.action_blocked"), true);
						NetworkHandler.sendToPlayer(new ProgressionSyncS2C(player), player);
						return;
					}
					if (techniqueId == null || ReviveTechniqueData.isRevive(techniqueId) || !data.getTechniques().getUnlockedTechniques().containsKey(techniqueId)) {
						NetworkHandler.sendToPlayer(new ProgressionSyncS2C(player), player);
						return;
					}
					data.getTechniques().removeTechnique(techniqueId);
					data.getSkills().removeSkill(techniqueId);
					NetworkHandler.sendToPlayer(new ProgressionSyncS2C(player), player);
				});
			}
		});
		supplier.setPacketHandled(true);
		return true;
	}
}