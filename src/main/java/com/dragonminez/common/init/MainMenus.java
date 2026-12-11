package com.dragonminez.common.init;

import com.dragonminez.common.init.menu.menutypes.FuelGeneratorMenu;
import com.dragonminez.common.init.menu.menutypes.GravityDeviceMenu;
import com.dragonminez.common.init.menu.menutypes.KikonoStationMenu;
import com.dragonminez.common.init.menu.menutypes.PatternStationMenu;
import com.dragonminez.common.init.registry.ModHolder;
import com.dragonminez.common.init.registry.ModPlatforms;
import com.dragonminez.common.init.registry.ModRegistrar;
import com.dragonminez.Reference;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.network.IContainerFactory;


public class MainMenus {
	public static final ModRegistrar REGISTRAR = ModPlatforms.registrar();
	public static final ModHolder<MenuType<FuelGeneratorMenu>> FUEL_GENERATOR_MENU =
			registerMenuType("fuel_generator_menu", FuelGeneratorMenu::new);

	public static final ModHolder<MenuType<KikonoStationMenu>> KIKONO_STATION_MENU =
			registerMenuType("kikono_station_menu", KikonoStationMenu::new);

	public static final ModHolder<MenuType<PatternStationMenu>> PATTERN_STATION_MENU =
			registerMenuType("pattern_station_menu", PatternStationMenu::new);

	public static final ModHolder<MenuType<GravityDeviceMenu>> GRAVITY_DEVICE_MENU =
			registerMenuType("gravity_device_menu", GravityDeviceMenu::new);

	private static <T extends AbstractContainerMenu> ModHolder<MenuType<T>> registerMenuType(String name, IContainerFactory<T> factory) {
		return REGISTRAR.menu(name, () -> IForgeMenuType.create(factory));
	}

	public static void register() {
	}
}