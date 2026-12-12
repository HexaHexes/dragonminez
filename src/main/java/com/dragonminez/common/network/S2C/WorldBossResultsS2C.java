package com.dragonminez.common.network.S2C;

import com.dragonminez.client.gui.worldboss.WorldBossResultsScreen;
import com.dragonminez.common.worldboss.WorldBossResults;
import com.dragonminez.common.network.PacketContext;
import com.dragonminez.common.network.DistGuard;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;


public class WorldBossResultsS2C {
	private final WorldBossResults results;

	public WorldBossResultsS2C(WorldBossResults results) {
		this.results = results;
	}

	public WorldBossResultsS2C(FriendlyByteBuf buf) {
		this.results = WorldBossResults.decode(buf);
	}

	public void encode(FriendlyByteBuf buf) {
		results.encode(buf);
	}

	public void handle(PacketContext ctx) {
		ctx.enqueueWork(() -> DistGuard.ifClient(ctx, () -> WorldBossResultsScreen.open(results)));
		ctx.setPacketHandled(true);
	}
}
