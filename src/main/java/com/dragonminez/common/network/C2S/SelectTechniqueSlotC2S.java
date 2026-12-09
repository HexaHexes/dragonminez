package com.dragonminez.common.network.C2S;

import com.dragonminez.common.network.NetworkHandler;
import com.dragonminez.common.network.S2C.ProgressionSyncS2C;
import com.dragonminez.common.stats.StatsCapability;
import com.dragonminez.common.stats.StatsProvider;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.FriendlyByteBuf;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.server.level.ServerPlayer;

import java.util.function.Supplier;

public class SelectTechniqueSlotC2S {
	private final int slotIndex;

	public SelectTechniqueSlotC2S(int slotIndex) {
		this.slotIndex = slotIndex;
	}

	public SelectTechniqueSlotC2S(FriendlyByteBuf buf) {
		this.slotIndex = buf.readInt();
	}

	public void toBytes(FriendlyByteBuf buf) {
		buf.writeInt(this.slotIndex);
	}

	public boolean handle(PacketContext supplier) {
				supplier.enqueueWork(() -> {
			ServerPlayer player = supplier.sender();
			if (player != null) {
				StatsProvider.get(StatsCapability.INSTANCE, player).ifPresent(data -> {
					data.getTechniques().selectSlot(slotIndex);
					NetworkHandler.sendToPlayer(new ProgressionSyncS2C(player), player);
				});
			}
		});
		supplier.setPacketHandled(true);
		return true;
	}
}