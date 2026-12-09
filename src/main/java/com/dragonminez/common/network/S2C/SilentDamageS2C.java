package com.dragonminez.common.network.S2C;

import com.dragonminez.common.network.ClientPacketHandler;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.FriendlyByteBuf;
import com.dragonminez.common.network.PacketContext;
import net.minecraftforge.api.distmarker.Dist;
import com.dragonminez.common.network.PacketContext;
import net.minecraftforge.fml.DistExecutor;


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
				contextSupplier.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT,
				() -> () -> ClientPacketHandler.handleSilentDamage(amount)));
		contextSupplier.setPacketHandled(true);
	}
}
