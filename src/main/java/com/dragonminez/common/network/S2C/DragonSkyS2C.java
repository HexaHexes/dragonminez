package com.dragonminez.common.network.S2C;

import com.dragonminez.common.network.ClientPacketHandler;
import com.dragonminez.common.network.PacketContext;
import com.dragonminez.common.network.DistGuard;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;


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
				contextSupplier.enqueueWork(() -> DistGuard.ifClient(contextSupplier, () -> ClientPacketHandler.handleDragonSky(dimension, active)));
		contextSupplier.setPacketHandled(true);
	}
}
