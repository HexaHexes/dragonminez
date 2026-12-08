package com.dragonminez.common.network.C2S;

import com.dragonminez.server.events.players.combat.StrikeAttackHandler;
import com.dragonminez.common.training.MinigameSessionManager;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.FriendlyByteBuf;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.server.level.ServerPlayer;
import com.dragonminez.common.network.PacketContext;


public class StrikeAttackC2S {
	private final int targetId;

	public StrikeAttackC2S(int targetId) {
		this.targetId = targetId;
	}

	public StrikeAttackC2S(FriendlyByteBuf buf) {
		this.targetId = buf.readInt();
	}

	public void toBytes(FriendlyByteBuf buf) {
		buf.writeInt(this.targetId);
	}

	public void handle(PacketContext ctx) {
		ctx.enqueueWork(() -> {
			ServerPlayer player = ctx.getSender();
			if (player == null) return;
			MinigameSessionManager.onPlayerAction(player, "strike");
			StrikeAttackHandler.requestStrike(player, targetId);
		});
		ctx.setPacketHandled(true);
	}
}

