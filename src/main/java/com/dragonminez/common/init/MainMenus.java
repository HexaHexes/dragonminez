package com.dragonminez.common.init;

import com.dragonminez.Reference;
import com.dragonminez.common.init.menu.menutypes.FuelGeneratorMenu;
import com.dragonminez.common.init.menu.menutypes.GravityDeviceMenu;
import com.dragonminez.common.init.menu.menutypes.KikonoStationMenu;
import com.dragonminez.common.init.menu.menutypes.PatternStationMenu;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraft.world.inventory.AbstractContainerMenu;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraft.world.inventory.MenuType;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraftforge.common.extensions.IForgeMenuType;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraftforge.eventbus.api.IEventBus;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraftforge.network.IContainerFactory;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraftforge.registries.DeferredRegister;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraftforge.registries.ForgeRegistries;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraftforge.registries.RegistryObject;

public class MainMenus {
	public static final DeferredRegister<MenuType<?>> MENUS =
			DeferredRegister.create(ForgeRegistries.MENU_TYPES, Reference.MOD_ID);

	public static final ModHolder<MenuType<FuelGeneratorMenu>> FUEL_GENERATOR_MENU =
			registerMenuType("fuel_generator_menu", FuelGeneratorMenu::new);

	public static final ModHolder<MenuType<KikonoStationMenu>> KIKONO_STATION_MENU =
			registerMenuType("kikono_station_menu", KikonoStationMenu::new);

	public static final ModHolder<MenuType<PatternStationMenu>> PATTERN_STATION_MENU =
			registerMenuType("pattern_station_menu", PatternStationMenu::new);

	public static final ModHolder<MenuType<GravityDeviceMenu>> GRAVITY_DEVICE_MENU =
			registerMenuType("gravity_device_menu", GravityDeviceMenu::new);

	private static <T extends AbstractContainerMenu> ModHolder<MenuType<T>> registerMenuType(String name, IContainerFactory<T> factory) {
		return MENUS.register(name, () -> IForgeMenuType.create(factory));
	}

	public static void register(IEventBus eventBus) {
		MENUS.register(eventBus);
	}
}