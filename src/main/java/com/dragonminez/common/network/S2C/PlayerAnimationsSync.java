package com.dragonminez.common.network.S2C;

import com.dragonminez.common.network.ClientPacketHandler;
import com.dragonminez.common.network.PacketContext;
import com.dragonminez.common.network.DistGuard;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;

import java.util.UUID;

public class PlayerAnimationsSync {
	private final UUID playerUUID;
	private final boolean isFlying;

	public PlayerAnimationsSync(UUID playerUUID, boolean isFlying) {
		this.playerUUID = playerUUID;
		this.isFlying = isFlying;
	}

	public PlayerAnimationsSync(FriendlyByteBuf buf) {
		this.playerUUID = buf.readUUID();
		this.isFlying = buf.readBoolean();
	}

	public void encode(FriendlyByteBuf buf) {
		buf.writeUUID(playerUUID);
		buf.writeBoolean(isFlying);
	}

	public boolean handle(PacketContext ctx) {
		ctx.enqueueWork(() -> DistGuard.ifClient(ctx, () -> ClientPacketHandler.handlePlayerAnimationsSyncPacket(playerUUID, isFlying)));
		ctx.setPacketHandled(true);
		return true;
	}
}
