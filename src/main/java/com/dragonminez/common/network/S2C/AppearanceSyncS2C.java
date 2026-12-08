package com.dragonminez.common.network.S2C;

import com.dragonminez.common.network.ClientPacketHandler;
import com.dragonminez.common.network.StatsGroupsPacket;
import com.dragonminez.common.stats.StatsCapability;
import com.dragonminez.common.stats.StatsProvider;
import com.dragonminez.common.stats.character.SkinPixels;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.nbt.CompoundTag;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.FriendlyByteBuf;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.server.level.ServerPlayer;
import com.dragonminez.common.network.PacketContext;
import net.minecraftforge.api.distmarker.Dist;
import com.dragonminez.common.network.PacketContext;
import net.minecraftforge.fml.DistExecutor;
import com.dragonminez.common.network.PacketContext;


public class AppearanceSyncS2C implements StatsGroupsPacket {
	private final int playerId;
	private final CompoundTag nbt;

	public AppearanceSyncS2C(ServerPlayer player) {
		this.playerId = player.getId();
		this.nbt = new CompoundTag();
		StatsProvider.get(StatsCapability.INSTANCE, player).ifPresent(data -> {
			CompoundTag characterTag = data.getCharacter().save();
			characterTag.remove(SkinPixels.NBT_KEY);
			this.nbt.put("Character", characterTag);
		});
	}

	public AppearanceSyncS2C(int playerId, CompoundTag nbt) {
		this.playerId = playerId;
		this.nbt = nbt;
	}

	@Override
	public int playerId() {
		return this.playerId;
	}

	@Override
	public CompoundTag groups() {
		return this.nbt;
	}

	public static void encode(AppearanceSyncS2C msg, FriendlyByteBuf buf) {
		buf.writeInt(msg.playerId);
		buf.writeNbt(msg.nbt);
	}

	public static AppearanceSyncS2C decode(FriendlyByteBuf buf) {
		return new AppearanceSyncS2C(buf.readInt(), buf.readNbt());
	}

	public static void handle(AppearanceSyncS2C msg, PacketContext ctx) {
		ctx.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> ClientPacketHandler.handleStatsSyncPacket(msg.playerId, msg.nbt)));
		ctx.setPacketHandled(true);
	}
}