package com.dragonminez.common.network.S2C;

import com.dragonminez.common.network.ClientPacketHandler;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.FriendlyByteBuf;
import com.dragonminez.common.network.PacketContext;
import net.minecraftforge.api.distmarker.Dist;
import com.dragonminez.common.network.PacketContext;
import net.minecraftforge.fml.DistExecutor;


public class StrikeCinematicS2C {
	private final boolean active;
	private final int attackerId;
	private final int victimId;

	public StrikeCinematicS2C(boolean active, int attackerId, int victimId) {
		this.active = active;
		this.attackerId = attackerId;
		this.victimId = victimId;
	}

	public static StrikeCinematicS2C start(int attackerId, int victimId) {
		return new StrikeCinematicS2C(true, attackerId, victimId);
	}

	public static StrikeCinematicS2C stop(int attackerId) {
		return new StrikeCinematicS2C(false, attackerId, -1);
	}

	public StrikeCinematicS2C(FriendlyByteBuf buf) {
		this.active = buf.readBoolean();
		this.attackerId = buf.readInt();
		this.victimId = buf.readInt();
	}

	public void encode(FriendlyByteBuf buf) {
		buf.writeBoolean(active);
		buf.writeInt(attackerId);
		buf.writeInt(victimId);
	}

	public void handle(PacketContext contextSupplier) {
				contextSupplier.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT,
				() -> () -> ClientPacketHandler.handleStrikeCinematic(active, attackerId, victimId)));
		contextSupplier.setPacketHandled(true);
	}
}
