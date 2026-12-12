package com.dragonminez.common.network.S2C;

import com.dragonminez.common.network.ClientPacketHandler;
import com.dragonminez.common.network.PacketContext;
import com.dragonminez.common.network.DistGuard;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;


public class QuestActionFeedbackS2C {
    private final Component message;

    public QuestActionFeedbackS2C(Component message) {
        this.message = message == null ? Component.empty() : message;
    }

    public QuestActionFeedbackS2C(FriendlyByteBuf buf) {
        this.message = buf.readComponent();
    }

    public void encode(FriendlyByteBuf buf) {
        buf.writeComponent(message);
    }

    public void handle(PacketContext contextSupplier) {
                contextSupplier.enqueueWork(() -> DistGuard.ifClient(contextSupplier, () -> ClientPacketHandler.handleQuestActionFeedback(message)));
        contextSupplier.setPacketHandled(true);
    }
}
