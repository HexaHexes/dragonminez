package com.dragonminez.common.network.S2C;

import com.dragonminez.client.render.effects.InstantTransmissionEffect;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.FriendlyByteBuf;
import com.dragonminez.common.network.PacketContext;
import net.minecraftforge.api.distmarker.Dist;
import com.dragonminez.common.network.PacketContext;
import net.minecraftforge.fml.DistExecutor;
import com.dragonminez.common.network.PacketContext;


public class InstantTransmissionVfxS2C {

	private final int entityId;
	private final boolean arrival;

	public InstantTransmissionVfxS2C(int entityId, boolean arrival) {
		this.entityId = entityId;
		this.arrival = arrival;
	}

	public InstantTransmissionVfxS2C(FriendlyByteBuf buf) {
		this.entityId = buf.readInt();
		this.arrival = buf.readBoolean();
	}

	public void encode(FriendlyByteBuf buf) {
		buf.writeInt(entityId);
		buf.writeBoolean(arrival);
	}

	public void handle(PacketContext ctx) {
		ctx.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT,
				() -> () -> InstantTransmissionEffect.handle(entityId, arrival)));
		ctx.setPacketHandled(true);
	}
}
