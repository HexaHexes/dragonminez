package com.dragonminez.common.network.C2S;

import com.dragonminez.common.network.PacketRateLimiter;
import com.dragonminez.common.init.entities.ki.KiBlastEntity;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.FriendlyByteBuf;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.server.level.ServerPlayer;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.world.phys.AABB;
import com.dragonminez.common.network.PacketContext;

import java.util.List;

public class SokidanControlC2S {

    public SokidanControlC2S() {
    }

    public SokidanControlC2S(FriendlyByteBuf buf) {
    }

    public void toBytes(FriendlyByteBuf buf) {
    }

    public void handle(PacketContext ctx) {
        ctx.enqueueWork(() -> {
            ServerPlayer player = ctx.getSender();
            if (player != null && player.level() != null
                    && PacketRateLimiter.allow(player.getUUID(), "sokidan_control", player.level().getGameTime(), 4L)) {
                double searchRadius = 64.0;
                AABB searchBox = player.getBoundingBox().inflate(searchRadius);

                List<KiBlastEntity> blasts = player.level().getEntitiesOfClass(KiBlastEntity.class, searchBox);

                for (KiBlastEntity blast : blasts) {
                    if (blast.isControllable() && blast.getOwner() != null && blast.getOwner().getUUID().equals(player.getUUID())) {
                        blast.toggleSokidanControl();
                    }
                }
            }
        });
        ctx.setPacketHandled(true);
    }
}
