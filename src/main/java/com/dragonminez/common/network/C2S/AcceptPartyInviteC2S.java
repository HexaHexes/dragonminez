package com.dragonminez.common.network.C2S;

import com.dragonminez.common.quest.PartyFeedback;
import com.dragonminez.common.quest.PartyManager;
import com.dragonminez.server.commands.DMZPermissions;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.ChatFormatting;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.FriendlyByteBuf;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.chat.Component;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.server.level.ServerPlayer;

import java.util.UUID;

public class AcceptPartyInviteC2S {

    private final boolean confirmedDifficultyChange;
    private final UUID partyId;

    public AcceptPartyInviteC2S() {
        this(false, null);
    }

    public AcceptPartyInviteC2S(boolean confirmedDifficultyChange) {
        this(confirmedDifficultyChange, null);
    }

    public AcceptPartyInviteC2S(boolean confirmedDifficultyChange, UUID partyId) {
        this.confirmedDifficultyChange = confirmedDifficultyChange;
        this.partyId = partyId;
    }

    public AcceptPartyInviteC2S(FriendlyByteBuf buffer) {
        this.confirmedDifficultyChange = buffer.readBoolean();
        this.partyId = buffer.readBoolean() ? buffer.readUUID() : null;
    }

    public void encode(FriendlyByteBuf buffer) {
        buffer.writeBoolean(confirmedDifficultyChange);
        buffer.writeBoolean(partyId != null);
        if (partyId != null) buffer.writeUUID(partyId);
    }

    public void handle(PacketContext contextSupplier) {
                contextSupplier.enqueueWork(() -> {
            ServerPlayer player = contextSupplier.sender();
            if (player == null) return;
            if (!DMZPermissions.hasPermission(player.createCommandSourceStack(), DMZPermissions.PARTY_USE)) return;

            PartyManager.PendingInvite invite = PartyManager.getPendingInvite(player, partyId);
            if (invite == null) {
                player.sendSystemMessage(Component.translatable("quest.dmz.party.invite.none")
                        .withStyle(ChatFormatting.RED));
                return;
            }

            PartyManager.InviteAcceptResult result = PartyManager.acceptInvite(player, confirmedDifficultyChange, partyId);
            PartyFeedback.inviteAccept(player, invite, result);
        });
        contextSupplier.setPacketHandled(true);
    }
}
