package com.dragonminez.common.network.S2C;

import com.dragonminez.client.render.effects.ImpactBurstEffect;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.network.FriendlyByteBuf;
import com.dragonminez.common.network.PacketContext;
import net.minecraft.world.phys.Vec3;
import com.dragonminez.common.network.PacketContext;
import net.minecraftforge.api.distmarker.Dist;
import com.dragonminez.common.network.PacketContext;
import net.minecraftforge.fml.DistExecutor;
import com.dragonminez.common.network.PacketContext;


public class ImpactBurstVfxS2C {

	private final double x;
	private final double y;
	private final double z;
	private final float dirX;
	private final float dirY;
	private final float dirZ;
	private final float scale;
	private final int color1;
	private final int color2;
	private final boolean twoTone;
	private final int lifetime;

	public ImpactBurstVfxS2C(Vec3 pos, Vec3 direction, float scale, int color1, int color2, boolean twoTone, int lifetime) {
		this.x = pos.x;
		this.y = pos.y;
		this.z = pos.z;
		this.dirX = (float) direction.x;
		this.dirY = (float) direction.y;
		this.dirZ = (float) direction.z;
		this.scale = scale;
		this.color1 = color1;
		this.color2 = color2;
		this.twoTone = twoTone;
		this.lifetime = lifetime;
	}

	public ImpactBurstVfxS2C(FriendlyByteBuf buf) {
		this.x = buf.readDouble();
		this.y = buf.readDouble();
		this.z = buf.readDouble();
		this.dirX = buf.readFloat();
		this.dirY = buf.readFloat();
		this.dirZ = buf.readFloat();
		this.scale = buf.readFloat();
		this.color1 = buf.readInt();
		this.color2 = buf.readInt();
		this.twoTone = buf.readBoolean();
		this.lifetime = buf.readVarInt();
	}

	public void encode(FriendlyByteBuf buf) {
		buf.writeDouble(x);
		buf.writeDouble(y);
		buf.writeDouble(z);
		buf.writeFloat(dirX);
		buf.writeFloat(dirY);
		buf.writeFloat(dirZ);
		buf.writeFloat(scale);
		buf.writeInt(color1);
		buf.writeInt(color2);
		buf.writeBoolean(twoTone);
		buf.writeVarInt(lifetime);
	}

	public void handle(PacketContext ctx) {
		ctx.enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT,
				() -> () -> ImpactBurstEffect.spawn(x, y, z, dirX, dirY, dirZ, scale, color1, color2, twoTone, lifetime)));
		ctx.setPacketHandled(true);
	}
}
