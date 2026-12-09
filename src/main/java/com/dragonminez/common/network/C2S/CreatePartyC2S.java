package com.dragonminez.common.network.C2S;

import com.dragonminez.common.quest.PartyManager;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.FriendlyByteBuf;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.server.level.ServerPlayer;


public class CreatePartyC2S {

    public CreatePartyC2S() {
    }

    public CreatePartyC2S(FriendlyByteBuf ignored) {
    }

    public void encode(FriendlyByteBuf ignored) {
    }

    public void handle(PacketContext contextSupplier) {
                contextSupplier.enqueueWork(() -> {
            ServerPlayer player = contextSupplier.sender();
            if (player == null) return;
            if (!PartyManager.canInvitePlayers(player)) return;
            PartyManager.getOrCreateParty(player);
        });
        contextSupplier.setPacketHandled(true);
    }
}
