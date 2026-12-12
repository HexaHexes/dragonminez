package com.dragonminez.common.network.S2C;

import com.dragonminez.common.network.ClientPacketHandler;
import com.dragonminez.common.network.PacketContext;
import com.dragonminez.common.network.DistGuard;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;


public class OpenMinigameS2C {
	private final String minigameId;

	public OpenMinigameS2C(String minigameId) {
		this.minigameId = minigameId;
	}

	public OpenMinigameS2C(FriendlyByteBuf buf) {
		this.minigameId = buf.readUtf(32);
	}

	public void encode(FriendlyByteBuf buf) {
		buf.writeUtf(minigameId, 32);
	}

	public void handle(PacketContext ctx) {
		ctx.enqueueWork(() -> DistGuard.ifClient(ctx, () -> ClientPacketHandler.handleOpenMinigame(minigameId)));
		ctx.setPacketHandled(true);
	}
}
