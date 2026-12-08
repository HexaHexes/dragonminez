package com.dragonminez.common.network.S2C;

import com.dragonminez.client.gui.hud.SagaTitleCardHUD;
import lombok.Getter;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.FriendlyByteBuf;
import com.dragonminez.common.network.PacketContext;
import net.minecraftforge.api.distmarker.Dist;
import com.dragonminez.common.network.PacketContext;
import net.minecraftforge.fml.DistExecutor;
import com.dragonminez.common.network.PacketContext;


/** Triggers the cinematic saga title-card splash when a player starts a saga's first quest. */
@Getter
public class SagaTitleCardS2C {

	private final String sagaName;

	public SagaTitleCardS2C(String sagaName) {
		this.sagaName = sagaName == null ? "" : sagaName;
	}

	public static void encode(SagaTitleCardS2C msg, FriendlyByteBuf buf) {
		buf.writeUtf(msg.sagaName);
	}

	public static SagaTitleCardS2C decode(FriendlyByteBuf buf) {
		return new SagaTitleCardS2C(buf.readUtf());
	}

	public static void handle(SagaTitleCardS2C msg, PacketContext ctx) {
		ctx.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT,
				() -> () -> SagaTitleCardHUD.show(msg.sagaName)));
		ctx.setPacketHandled(true);
	}
}
