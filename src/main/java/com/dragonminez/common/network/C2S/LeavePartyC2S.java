package com.dragonminez.common.network.C2S;

import com.dragonminez.common.quest.PartyFeedback;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.FriendlyByteBuf;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.server.level.ServerPlayer;


public class LeavePartyC2S {

    public LeavePartyC2S() {
    }

    public LeavePartyC2S(FriendlyByteBuf ignored) {
    }

    public void encode(FriendlyByteBuf ignored) {
    }

    public void handle(PacketContext contextSupplier) {
                contextSupplier.enqueueWork(() -> {
            ServerPlayer player = contextSupplier.sender();
            if (player == null) return;

            PartyFeedback.leaveRequested(player);
        });
        contextSupplier.setPacketHandled(true);
    }
}
