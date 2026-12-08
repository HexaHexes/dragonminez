package com.dragonminez.common.network.C2S;

import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.FriendlyByteBuf;
import com.dragonminez.common.network.PacketContext;


public class TrainingRewardC2S {
	private final String minigameId;
	private final int levelsCleared;

	public TrainingRewardC2S(String minigameId, int levelsCleared) {
		this.minigameId = minigameId;
		this.levelsCleared = levelsCleared;
	}

	public TrainingRewardC2S(FriendlyByteBuf buf) {
		this.minigameId = buf.readUtf(32);
		this.levelsCleared = buf.readInt();
	}

	public void toBytes(FriendlyByteBuf buf) {
		buf.writeUtf(minigameId, 32);
		buf.writeInt(levelsCleared);
	}

	public void handle(PacketContext ctx) {
		ctx.setPacketHandled(true);
	}
}
