package com.dragonminez.common.network;

import com.dragonminez.client.events.ClientStatsEvents;
import com.dragonminez.server.events.players.combat.KiTechniqueHandler;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.FriendlyByteBuf;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.server.level.ServerPlayer;
import com.dragonminez.common.network.PacketContext;
import net.minecraftforge.api.distmarker.Dist;
import com.dragonminez.common.network.PacketContext;
import net.minecraftforge.fml.DistExecutor;


public final class TriBeamPackets {

	private TriBeamPackets() {}

	public static class FollowUpWindowS2C {
		private final int windowTicks;

		public FollowUpWindowS2C(int windowTicks) {
			this.windowTicks = windowTicks;
		}

		public static FollowUpWindowS2C decode(FriendlyByteBuf buf) {
			return new FollowUpWindowS2C(buf.readVarInt());
		}

		public void encode(FriendlyByteBuf buf) {
			buf.writeVarInt(Math.max(0, windowTicks));
		}

		public void handle(PacketContext ctx) {
			ctx.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT,
					() -> () -> ClientStatsEvents.setTriBeamFollowUpWindow(windowTicks)));
			ctx.setPacketHandled(true);
		}
	}

	public static class FollowUpC2S {

		public FollowUpC2S() {}

		public static FollowUpC2S decode(FriendlyByteBuf buf) {
			return new FollowUpC2S();
		}

		public void encode(FriendlyByteBuf buf) {}

		public void handle(PacketContext ctx) {
						ctx.enqueueWork(() -> {
				ServerPlayer player = ctx.sender();
				if (player == null) return;
				if (!PacketRateLimiter.allow(player.getUUID(), "tri_beam_follow_up", player.level().getGameTime(), 4L)) return;
				KiTechniqueHandler.TriBeam.requestFollowUp(player);
			});
			ctx.setPacketHandled(true);
		}
	}
}
