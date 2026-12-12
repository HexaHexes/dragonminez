package com.dragonminez.common.network.S2C;

import com.dragonminez.common.network.ClientPacketHandler;
import com.dragonminez.common.network.PacketContext;
import com.dragonminez.common.network.DistGuard;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;


public class PartyInviteToastS2C {
    private final String inviterName;

    public PartyInviteToastS2C(String inviterName) {
        this.inviterName = inviterName == null ? "" : inviterName;
    }

    public PartyInviteToastS2C(FriendlyByteBuf buf) {
        this.inviterName = buf.readUtf();
    }

    public void encode(FriendlyByteBuf buf) {
        buf.writeUtf(inviterName);
    }

    public void handle(PacketContext contextSupplier) {
                contextSupplier.enqueueWork(() -> DistGuard.ifClient(contextSupplier, () -> ClientPacketHandler.handlePartyInviteToastPacket(inviterName)));
        contextSupplier.setPacketHandled(true);
    }
}
