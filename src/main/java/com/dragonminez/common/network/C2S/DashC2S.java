package com.dragonminez.common.network.C2S;

import com.dragonminez.server.events.players.combat.CombatEvent;
import com.dragonminez.server.events.players.combat.DashHandler;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.FriendlyByteBuf;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.server.level.ServerPlayer;


public class DashC2S {
	private final float xInput;
	private final float zInput;
	private final boolean isDoubleDash;

	public DashC2S(float xInput, float zInput, boolean isDoubleDash) {
		this.xInput = xInput;
		this.zInput = zInput;
		this.isDoubleDash = isDoubleDash;
	}

	public DashC2S(FriendlyByteBuf buffer) {
		this.xInput = buffer.readFloat();
		this.zInput = buffer.readFloat();
		this.isDoubleDash = buffer.readBoolean();
	}

	public void encode(FriendlyByteBuf buffer) {
		buffer.writeFloat(xInput);
		buffer.writeFloat(zInput);
		buffer.writeBoolean(isDoubleDash);
	}

	public void handle(PacketContext contextSupplier) {
				contextSupplier.enqueueWork(() -> {
			ServerPlayer player = contextSupplier.sender();
			if (player == null) return;
			if (player.isDeadOrDying() || player.isSpectator()) return;
			if (!Float.isFinite(xInput) || !Float.isFinite(zInput)) return;
			DashHandler.handleDash(player, xInput, zInput, isDoubleDash);
		});
		contextSupplier.setPacketHandled(true);
	}
}
