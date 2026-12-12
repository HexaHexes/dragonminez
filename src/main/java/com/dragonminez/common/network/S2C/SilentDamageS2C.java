package com.dragonminez.common.network.S2C;

import com.dragonminez.common.network.ClientPacketHandler;
import com.dragonminez.common.network.PacketContext;
import com.dragonminez.common.network.DistGuard;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;


public class SilentDamageS2C {
	private final float amount;

	public SilentDamageS2C(float amount) {
		this.amount = amount;
	}

	public SilentDamageS2C(FriendlyByteBuf buf) {
		this.amount = buf.readFloat();
	}

	public void encode(FriendlyByteBuf buf) {
		buf.writeFloat(amount);
	}

	public void handle(PacketContext contextSupplier) {
				contextSupplier.enqueueWork(() -> DistGuard.ifClient(contextSupplier, () -> ClientPacketHandler.handleSilentDamage(amount)));
		contextSupplier.setPacketHandled(true);
	}
}
