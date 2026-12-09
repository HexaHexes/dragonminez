package com.dragonminez.common.network.S2C;

import com.dragonminez.common.network.ClientPacketHandler;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.FriendlyByteBuf;
import com.dragonminez.common.network.PacketContext;
import net.minecraftforge.api.distmarker.Dist;
import com.dragonminez.common.network.PacketContext;
import net.minecraftforge.fml.DistExecutor;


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
                contextSupplier.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT,
                () -> () -> ClientPacketHandler.handlePartyInviteToastPacket(inviterName)));
        contextSupplier.setPacketHandled(true);
    }
}
