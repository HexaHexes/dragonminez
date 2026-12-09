package com.dragonminez.common.network.C2S;

import com.dragonminez.common.quest.QuestService;
import com.dragonminez.server.storage.StorageManager;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.FriendlyByteBuf;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.server.level.ServerPlayer;


public class ClaimAllQuestRewardsC2S {

	public ClaimAllQuestRewardsC2S() {
	}

	public ClaimAllQuestRewardsC2S(FriendlyByteBuf buffer) {
	}

	public void encode(FriendlyByteBuf buffer) {
	}

	public void handle(PacketContext contextSupplier) {
				contextSupplier.enqueueWork(() -> {
			ServerPlayer player = contextSupplier.sender();
			if (player != null && !StorageManager.isLoadPending(player)) {
				QuestService.claimAllRewards(player);
			}
		});
		contextSupplier.setPacketHandled(true);
	}
}
