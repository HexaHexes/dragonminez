package com.dragonminez.common.network.S2C;

import com.dragonminez.common.network.ClientPacketHandler;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.FriendlyByteBuf;
import com.dragonminez.common.network.PacketContext;
import net.minecraftforge.api.distmarker.Dist;
import com.dragonminez.common.network.PacketContext;
import net.minecraftforge.fml.DistExecutor;
import com.dragonminez.common.network.PacketContext;


public class RaidMusicS2C {

	private final String soundId;

	public RaidMusicS2C(String soundId) {
		this.soundId = soundId == null ? "" : soundId;
	}

	public RaidMusicS2C(FriendlyByteBuf buf) {
		this.soundId = buf.readUtf();
	}

	public static void encode(RaidMusicS2C msg, FriendlyByteBuf buf) {
		buf.writeUtf(msg.soundId);
	}

	public static void handle(RaidMusicS2C msg, PacketContext ctx) {
		ctx.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT,
				() -> () -> ClientPacketHandler.handleRaidMusic(msg.soundId)));
		ctx.setPacketHandled(true);
	}
}
