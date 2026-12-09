package com.dragonminez.common.network.C2S;

import com.dragonminez.common.quest.PartyManager;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.ChatFormatting;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.FriendlyByteBuf;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.chat.Component;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.server.level.ServerPlayer;

import java.util.UUID;

public class RejectPartyInviteC2S {
    private final UUID partyId;

    public RejectPartyInviteC2S() {
        this((UUID) null);
    }

    public RejectPartyInviteC2S(UUID partyId) {
        this.partyId = partyId;
    }

    public RejectPartyInviteC2S(FriendlyByteBuf buffer) {
        this.partyId = buffer.readBoolean() ? buffer.readUUID() : null;
    }

    public void encode(FriendlyByteBuf buffer) {
        buffer.writeBoolean(partyId != null);
        if (partyId != null) buffer.writeUUID(partyId);
    }

    public void handle(PacketContext contextSupplier) {
                contextSupplier.enqueueWork(() -> {
            ServerPlayer player = contextSupplier.sender();
            if (player == null) return;

            PartyManager.PendingInvite invite = PartyManager.getPendingInvite(player, partyId);
            if (invite == null) {
                player.sendSystemMessage(Component.translatable("quest.dmz.party.invite.none")
                        .withStyle(ChatFormatting.RED));
                return;
            }

            PartyManager.rejectInvite(player, partyId);
            player.sendSystemMessage(Component.translatable("quest.dmz.party.invite.rejected")
                    .withStyle(ChatFormatting.YELLOW));

            ServerPlayer inviter = player.getServer().getPlayerList().getPlayer(invite.getInviterUUID());
            if (inviter != null) {
                inviter.sendSystemMessage(Component.translatable("quest.dmz.party.player.rejected", player.getName())
                        .withStyle(ChatFormatting.YELLOW));
            }
        });
        contextSupplier.setPacketHandled(true);
    }
}
