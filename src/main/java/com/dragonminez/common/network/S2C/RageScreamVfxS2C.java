package com.dragonminez.common.network.S2C;

import com.dragonminez.client.render.effects.RageScreamEffect;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.FriendlyByteBuf;
import com.dragonminez.common.network.PacketContext;
import net.minecraftforge.api.distmarker.Dist;
import com.dragonminez.common.network.PacketContext;
import net.minecraftforge.fml.DistExecutor;
import com.dragonminez.common.network.PacketContext;


public class RageScreamVfxS2C {

	private final int entityId;
	private final int durationTicks;

	public RageScreamVfxS2C(int entityId, int durationTicks) {
		this.entityId = entityId;
		this.durationTicks = durationTicks;
	}

	public RageScreamVfxS2C(FriendlyByteBuf buf) {
		this.entityId = buf.readInt();
		this.durationTicks = buf.readInt();
	}

	public void encode(FriendlyByteBuf buf) {
		buf.writeInt(entityId);
		buf.writeInt(durationTicks);
	}

	public void handle(PacketContext ctx) {
		ctx.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT,
				() -> () -> RageScreamEffect.start(entityId, durationTicks)));
		ctx.setPacketHandled(true);
	}
}
