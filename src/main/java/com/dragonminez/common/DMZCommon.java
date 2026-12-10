package com.dragonminez.common;

import com.dragonminez.Env;
import com.dragonminez.LogUtil;
import com.dragonminez.common.config.ConfigManager;
import com.dragonminez.common.init.*;
import com.dragonminez.common.network.NetworkHandler;
import com.dragonminez.common.quest.QuestRegistry;
import com.dragonminez.common.racial.RacialRegistry;
import com.dragonminez.common.racial.impl.BioAndroidEvolution;
import com.dragonminez.common.racial.impl.FrostDemonReserve;
import com.dragonminez.common.racial.impl.GlindDivinity;
import com.dragonminez.common.racial.impl.HumanAdaptation;
import com.dragonminez.common.racial.impl.MajinAbsorption;
import com.dragonminez.common.racial.impl.NamekAssimilation;
import com.dragonminez.common.racial.impl.SaiyanZenkai;
import com.dragonminez.common.wish.WishManager;
import software.bernie.geckolib.GeckoLib;

public class DMZCommon {

    public static void init() {
		LogUtil.info(Env.COMMON, "Initializing DragonMineZ Common...");
		registerRacialAbilities();
        ConfigManager.initialize();
        QuestRegistry.init();
		WishManager.init();
        NetworkHandler.register();
        GeckoLib.initialize();

		MainAttributes.register();
		EntityAttributes.register();
		MainBlocks.register();
		MainBlockEntities.register();
		MainItems.register();
		MainFluids.register();
		MainSounds.register();
		MainTabs.register();
        MainEntities.register();
        MainVillagers.register();
        MainParticles.register();
		MainRecipes.register();
		MainMenus.register();
        MainEffects.register();
		MainPotions.register();
		MainEnchants.register();
		MainLootModifiers.register();




		MainGameRules.register();
		MainDamageTypes.register();

    }

	private static void registerRacialAbilities() {
		RacialRegistry.register(new SaiyanZenkai());
		RacialRegistry.register(new NamekAssimilation());
		RacialRegistry.register(new MajinAbsorption());
		RacialRegistry.register(new HumanAdaptation());
		RacialRegistry.register(new FrostDemonReserve());
		RacialRegistry.register(new BioAndroidEvolution());
		RacialRegistry.register(new GlindDivinity());
	}
}
