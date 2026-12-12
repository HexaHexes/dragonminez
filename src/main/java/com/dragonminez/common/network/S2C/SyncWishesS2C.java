package com.dragonminez.common.network.S2C;

import com.dragonminez.common.network.CompressionUtil;
import com.dragonminez.common.util.gson.GsonUtils;
import com.dragonminez.common.wish.Wish;
import com.dragonminez.common.wish.WishManager;
import com.google.gson.reflect.TypeToken;
import com.dragonminez.common.network.PacketContext;
import com.dragonminez.common.network.DistGuard;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

public class SyncWishesS2C {


    private final byte[] compressedWishes;

    public SyncWishesS2C(Map<String, List<Wish>> wishes) {
        this.compressedWishes = CompressionUtil.compress(GsonUtils.NETWORK.toJson(wishes));
    }

    public SyncWishesS2C(FriendlyByteBuf buf) {
        this.compressedWishes = buf.readByteArray();
    }

    public void encode(FriendlyByteBuf buf) {
        buf.writeByteArray(compressedWishes);
    }

    public void handle(PacketContext ctx) {
        ctx.enqueueWork(() -> {
            DistGuard.ifClient(ctx, () -> {
                String decompressedJson = CompressionUtil.decompress(compressedWishes);
                Type mapType = new TypeToken<Map<String, List<Wish>>>(){}.getType();
                Map<String, List<Wish>> wishes = GsonUtils.NETWORK.fromJson(decompressedJson, mapType);
                if (wishes != null) WishManager.applySyncedWishes(wishes);
            });
        });
        ctx.setPacketHandled(true);
    }
}
