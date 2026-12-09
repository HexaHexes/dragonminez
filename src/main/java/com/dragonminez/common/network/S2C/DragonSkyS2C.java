package com.dragonminez.common.network.S2C;

import com.dragonminez.common.network.ClientPacketHandler;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.FriendlyByteBuf;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.resources.ResourceLocation;
import com.dragonminez.common.network.PacketContext;
import net.minecraftforge.api.distmarker.Dist;
import com.dragonminez.common.network.PacketContext;
import net.minecraftforge.fml.DistExecutor;


public class DragonSkyS2C {
	private final ResourceLocation dimension;
	private final boolean active;

	public DragonSkyS2C(ResourceLocation dimension, boolean active) {
		this.dimension = dimension;
		this.active = active;
	}

	public DragonSkyS2C(FriendlyByteBuf buf) {
		this.dimension = buf.readResourceLocation();
		this.active = buf.readBoolean();
	}

	public void encode(FriendlyByteBuf buf) {
		buf.writeResourceLocation(dimension);
		buf.writeBoolean(active);
	}

	public void handle(PacketContext contextSupplier) {
				contextSupplier.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT,
				() -> () -> ClientPacketHandler.handleDragonSky(dimension, active)));
		contextSupplier.setPacketHandled(true);
	}
}
