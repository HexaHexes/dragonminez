package com.dragonminez.common.network.C2S;

import com.dragonminez.common.quest.QuestService;
import com.dragonminez.server.storage.StorageManager;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.FriendlyByteBuf;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.server.level.ServerPlayer;


public class ClaimQuestRewardC2S {
	private final String questId;

	public ClaimQuestRewardC2S(String questId) {
		this.questId = questId;
	}

	public ClaimQuestRewardC2S(FriendlyByteBuf buffer) {
		this.questId = buffer.readUtf(256);
	}

	public void encode(FriendlyByteBuf buffer) {
		buffer.writeUtf(questId, 256);
	}

	public void handle(PacketContext contextSupplier) {
				contextSupplier.enqueueWork(() -> {
			ServerPlayer player = contextSupplier.sender();
			if (player != null && !StorageManager.isLoadPending(player)) {
				QuestService.claimRewards(player, questId);
			}
		});
		contextSupplier.setPacketHandled(true);
	}
}
