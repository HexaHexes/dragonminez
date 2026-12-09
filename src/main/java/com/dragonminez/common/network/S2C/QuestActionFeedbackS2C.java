package com.dragonminez.common.network.S2C;

import com.dragonminez.common.network.ClientPacketHandler;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.FriendlyByteBuf;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.chat.Component;
import com.dragonminez.common.network.PacketContext;
import net.minecraftforge.api.distmarker.Dist;
import com.dragonminez.common.network.PacketContext;
import net.minecraftforge.fml.DistExecutor;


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
                contextSupplier.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT,
                () -> () -> ClientPacketHandler.handleQuestActionFeedback(message)));
        contextSupplier.setPacketHandled(true);
    }
}
