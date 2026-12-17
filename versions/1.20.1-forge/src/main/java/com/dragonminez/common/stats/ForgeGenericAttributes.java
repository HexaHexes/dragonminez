package com.dragonminez.common.stats;

import com.dragonminez.Reference;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLLoadCompleteEvent;

/**
 * The forge node's attribute-maxima wiring (issue HexaHexes/dragonminez#111):
 * the {@code @SubscribeEvent} load-complete handler that used to live on
 * {@code GenericAttributes}, delegating to its loader-neutral method.
 */
@Mod.EventBusSubscriber(modid = Reference.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class ForgeGenericAttributes {

	@SubscribeEvent
	public static void onLoadComplete(FMLLoadCompleteEvent event) {
		GenericAttributes.raiseAttributeMaxima();
	}
}
