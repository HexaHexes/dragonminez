package com.dragonminez.common.network.S2C;

import com.dragonminez.client.render.effects.NamekAssimilationEffect;
import com.dragonminez.common.network.PacketContext;
import com.dragonminez.common.network.DistGuard;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;


public class AssimilationVfxS2C {

	private final int targetId;
	private final int assimilatorId;

	public AssimilationVfxS2C(int targetId, int assimilatorId) {
		this.targetId = targetId;
		this.assimilatorId = assimilatorId;
	}

	public AssimilationVfxS2C(FriendlyByteBuf buf) {
		this.targetId = buf.readInt();
		this.assimilatorId = buf.readInt();
	}

	public void encode(FriendlyByteBuf buf) {
		buf.writeInt(targetId);
		buf.writeInt(assimilatorId);
	}

	public void handle(PacketContext ctx) {
		ctx.enqueueWork(() -> DistGuard.ifClient(ctx, () -> NamekAssimilationEffect.consume(targetId, assimilatorId)));
		ctx.setPacketHandled(true);
	}
}
