package com.dragonminez.common.network.C2S;

import com.dragonminez.common.config.ConfigManager;
import com.dragonminez.common.network.NetworkHandler;
import com.dragonminez.common.network.S2C.ProgressionSyncS2C;
import com.dragonminez.common.stats.StatsCapability;
import com.dragonminez.common.stats.StatsProvider;
import com.dragonminez.common.stats.techniques.Techniques;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.FriendlyByteBuf;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.server.level.ServerPlayer;

import java.util.function.Supplier;

public class EquipTechniqueC2S {
	private final int slotIndex;
	private final String techniqueId;

	public EquipTechniqueC2S(int slotIndex, String techniqueId) {
		this.slotIndex = slotIndex;
		this.techniqueId = techniqueId;
	}

	public EquipTechniqueC2S(FriendlyByteBuf buf) {
		this.slotIndex = buf.readInt();
		this.techniqueId = buf.readUtf();
	}

	public void toBytes(FriendlyByteBuf buf) {
		buf.writeInt(this.slotIndex);
		buf.writeUtf(this.techniqueId);
	}

	public boolean handle(PacketContext supplier) {
				supplier.enqueueWork(() -> {
			ServerPlayer player = supplier.sender();
			if (player != null) {
				StatsProvider.get(StatsCapability.INSTANCE, player).ifPresent(data -> {
					boolean lockedSlot = data.getTechniques().isFormLoadoutActive()
							&& slotIndex < Techniques.FORM_LOADOUT_SIZE;
					boolean raceLocked = techniqueId != null && !techniqueId.isEmpty()
							&& !ConfigManager.getSkillsConfig().isSkillAllowedForRace(techniqueId, data.getCharacter().getRaceName(), data.getStatus().isAndroidUpgraded());
					if (!lockedSlot && !raceLocked) data.getTechniques().equipOrSwapTechnique(slotIndex, techniqueId);
					NetworkHandler.sendToPlayer(new ProgressionSyncS2C(player), player);
				});
			}
		});
		supplier.setPacketHandled(true);
		return true;
	}
}