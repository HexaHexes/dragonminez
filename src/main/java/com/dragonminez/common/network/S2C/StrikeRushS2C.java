package com.dragonminez.common.network.S2C;

import com.dragonminez.common.network.ClientPacketHandler;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.FriendlyByteBuf;
import com.dragonminez.common.network.PacketContext;
import net.minecraftforge.api.distmarker.Dist;
import com.dragonminez.common.network.PacketContext;
import net.minecraftforge.fml.DistExecutor;


public class StrikeRushS2C {
	private final int playerId;
	private final int ticks;
	private final int targetId;
	private final boolean connected;

	public StrikeRushS2C(int playerId, int ticks, int targetId, boolean connected) {
		this.playerId = playerId;
		this.ticks = ticks;
		this.targetId = targetId;
		this.connected = connected;
	}

	public StrikeRushS2C(FriendlyByteBuf buf) {
		this.playerId = buf.readInt();
		this.ticks = buf.readVarInt();
		this.targetId = buf.readInt();
		this.connected = buf.readBoolean();
	}

	public void encode(FriendlyByteBuf buf) {
		buf.writeInt(playerId);
		buf.writeVarInt(ticks);
		buf.writeInt(targetId);
		buf.writeBoolean(connected);
	}

	public void handle(PacketContext contextSupplier) {
				contextSupplier.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT,
				() -> () -> ClientPacketHandler.handleStrikeRush(playerId, ticks, targetId, connected)));
		contextSupplier.setPacketHandled(true);
	}
}
