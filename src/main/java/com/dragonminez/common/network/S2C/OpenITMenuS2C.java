package com.dragonminez.common.network.S2C;

import com.dragonminez.common.network.ClientPacketHandler;
import com.dragonminez.common.network.ITTargetEntry;
import com.dragonminez.common.network.PacketContext;
import com.dragonminez.common.network.DistGuard;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;

import java.util.ArrayList;
import java.util.List;

public class OpenITMenuS2C {

	private final List<ITTargetEntry> entries;

	public OpenITMenuS2C(List<ITTargetEntry> entries) {
		this.entries = entries;
	}

	public OpenITMenuS2C(FriendlyByteBuf buf) {
		int count = buf.readVarInt();
		this.entries = new ArrayList<>(count);
		for (int i = 0; i < count; i++) entries.add(ITTargetEntry.read(buf));
	}

	public void encode(FriendlyByteBuf buf) {
		buf.writeVarInt(entries.size());
		for (ITTargetEntry entry : entries) entry.write(buf);
	}

	public void handle(PacketContext ctx) {
				ctx.enqueueWork(() -> DistGuard.ifClient(ctx, () -> ClientPacketHandler.handleOpenITMenu(entries)));
		ctx.setPacketHandled(true);
	}
}
