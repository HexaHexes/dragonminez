package com.dragonminez.common.network.S2C;

import com.dragonminez.client.systems.worldboss.ClientWorldBossState;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.core.BlockPos;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.FriendlyByteBuf;
import com.dragonminez.common.network.PacketContext;
import net.minecraftforge.api.distmarker.Dist;
import com.dragonminez.common.network.PacketContext;
import net.minecraftforge.fml.DistExecutor;
import com.dragonminez.common.network.PacketContext;


public class WorldBossStateS2C {

	private final String bossKey;
	private final boolean lairKnown;
	private final BlockPos lair;
	private final boolean bossAlive;
	private final long respawnTicks;

	public WorldBossStateS2C(String bossKey, boolean lairKnown, BlockPos lair, boolean bossAlive, long respawnTicks) {
		this.bossKey = bossKey;
		this.lairKnown = lairKnown;
		this.lair = lair == null ? BlockPos.ZERO : lair;
		this.bossAlive = bossAlive;
		this.respawnTicks = respawnTicks;
	}

	public WorldBossStateS2C(FriendlyByteBuf buf) {
		this.bossKey = buf.readUtf(64);
		this.lairKnown = buf.readBoolean();
		this.lair = buf.readBlockPos();
		this.bossAlive = buf.readBoolean();
		this.respawnTicks = buf.readVarLong();
	}

	public void encode(FriendlyByteBuf buf) {
		buf.writeUtf(bossKey, 64);
		buf.writeBoolean(lairKnown);
		buf.writeBlockPos(lair);
		buf.writeBoolean(bossAlive);
		buf.writeVarLong(Math.max(0L, respawnTicks));
	}

	public void handle(PacketContext ctx) {
		ctx.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT,
				() -> () -> ClientWorldBossState.update(bossKey, lairKnown, lair, bossAlive, respawnTicks)));
		ctx.setPacketHandled(true);
	}
}
