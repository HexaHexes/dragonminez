package com.dragonminez.common.init;

import com.dragonminez.Reference;
import com.dragonminez.common.init.entities.*;
import com.dragonminez.common.dragonball.DragonBallDefinitions;
import com.dragonminez.common.dragonball.DragonDefinition;
import com.dragonminez.common.init.entities.bioandroid.CellJrEntity;
import com.dragonminez.common.init.entities.dragon.DragonWishEntity;
import com.dragonminez.common.init.entities.animal.*;
import com.dragonminez.common.init.entities.ki.*;
import com.dragonminez.common.init.entities.worldboss.*;
import com.dragonminez.common.init.entities.demon.DemonVillagersEntity;
import com.dragonminez.common.init.entities.namek.CCNamekianEntity;
import com.dragonminez.common.init.entities.namek.NamekTraderEntity;
import com.dragonminez.common.init.entities.namek.NamekWarriorEntity;
import com.dragonminez.common.init.entities.questnpc.QuestNPCEntity;
import com.dragonminez.common.init.entities.redribbon.BanditEntity;
import com.dragonminez.common.init.entities.redribbon.RedRibbonSoldierEntity;
import com.dragonminez.common.init.entities.redribbon.RobotEntity;
import com.dragonminez.common.init.entities.sagas.*;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraft.resources.ResourceLocation;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraft.world.entity.EntityType;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraft.world.entity.Mob;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraft.world.entity.MobCategory;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraft.world.entity.SpawnPlacements;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraft.world.level.levelgen.Heightmap;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
import com.dragonminez.common.init.registry.ModHolder;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraftforge.fml.common.Mod;
import com.dragonminez.common.init.registry.ModHolder;
import com.dragonminez.common.init.registry.ModHolder;
import com.dragonminez.common.init.registry.ModHolder;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Mod.EventBusSubscriber(modid = Reference.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class MainEntities {
    public static final int WILD_ENEMY_CAP = 14;
    public static final MobCategory WILD_ENEMY =
            MobCategory.create("DRAGONMINEZ_WILD_ENEMY", "dragonminez:wild_enemy", WILD_ENEMY_CAP, false, false, 128);

    private static final Map<String, ModHolder<EntityType<DragonWishEntity>>> DRAGON_WISH_ENTITIES = registerDragonWishEntities();

    public static final ModHolder<EntityType<DragonWishEntity>> SHENRON = getDragonWishEntityOrThrow("shenron");
    public static final ModHolder<EntityType<DragonWishEntity>> PORUNGA = getDragonWishEntityOrThrow("porunga");

    public static List<ModHolder<? extends EntityType<? extends Mob>>> getWildEnemies() {
        return List.of(
                BANDIT, RED_RIBBON_ROBOT1, RED_RIBBON_ROBOT2, RED_RIBBON_ROBOT3, RED_RIBBON_SOLDIER, SABERTOOTH,
                MINI_BUU, SAGA_FRIEZA_SOLDIER, SAGA_FRIEZA_SOLDIER2, SAGA_FRIEZA_SOLDIER3
        );
    }

    public static List<ModHolder<? extends EntityType<? extends Mob>>> getEvilClones() {
        return List.of(EVIL_CLONE_GOKU, EVIL_CLONE_VEGETA, EVIL_CLONE_PICCOLO, EVIL_CLONE_NAPPA, EVIL_CLONE_KRILLIN);
    }

    public static List<ModHolder<? extends EntityType<?>>> getMasterEntities() {
        return List.of(
                MASTER_KARIN, MASTER_GOKU, MASTER_KAIOSAMA, MASTER_ROSHI, MASTER_URANAI, MASTER_ENMA, MASTER_DENDE,
                MASTER_GERO, MASTER_POPO, MASTER_GURU, MASTER_TORIBOT, MASTER_PICCOLO, MASTER_GOHAN, MASTER_BABIDI,
                MASTER_OLDKAI, MASTER_CELL, MASTER_VEGETA, MASTER_FRIEZA, MASTER_TRUNKS, MASTER_YAMCHA, MASTER_KRILLIN, MASTER_TIEN,
                MASTER_BEERUS, MASTER_WHIS, MASTER_URANAI_EARTH, MASTER_GRANDKAI, MASTER_OTHERWORLD_ANNOUNCER,
                WORLD_TOURNAMENT_ANNOUNCER
        );
    }

    public static List<ModHolder<? extends EntityType<? extends Mob>>> getSagaEntities() {
        return List.of(
                //SAGA CLASICO
                SAGA_KID_GOKU, SAGA_KID_KRILLIN, SAGA_OOLONG, SAGA_OOLONG_TRANSFORMED, SAGA_GIRAN, SAGA_NAM,
                SAGA_JACKIE_CHUN, SAGA_JACKIE_CHUN_FP, SAGA_COLONEL_SILVER, SAGA_GENERAL_BLUE,
                SAGA_NINJA_MURASAKI, SAGA_SERGEANT_METALLIC, SAGA_A8,
                SAGA_TAO_PAI_PAI, SAGA_TAO_PAI_PAI_CYBORG, SAGA_GENERAL_RED, SAGA_GENERAL_BLACK_ROBOT, SAGA_MUMMY, SAGA_INVISIBLE_MAN, SAGA_AKKUMAN, SAGA_DRACULA, SAGA_MASKED_WARRIOR, SAGA_YOUNG_YAMCHA, SAGA_YOUNG_TIEN, SAGA_GOKU_T23, SAGA_YAMCHA_T23, SAGA_TIEN_T23,
                SAGA_YAJIROBE, SAGA_CHICHI, SAGA_TAMBOURINE, SAGA_DRUM, SAGA_PICCOLO_DAIMAO_OLD, SAGA_PICCOLO_DAIMAO_YOUNG,
                SAGA_MAJUNIA, SAGA_MAJUNIA_GIANT,
                SAGA_PILAF_ROBOT, SAGA_SHU_ROBOT, SAGA_MAI_ROBOT, SAGA_PILAF_ROBOT_FUSED,

                // SAGA SAIYAN
                SAGA_GOKU_EARLY, SAGA_GOKU_EARLY_NOWEIGHTS, SAGA_PICCOLO_EARLY, SAGA_CHAOZ,
                SAGA_SAIBAMAN, SAGA_SAIBAMAN2, SAGA_SAIBAMAN3, SAGA_SAIBAMAN4, SAGA_SAIBAMAN5, SAGA_SAIBAMAN6, SAGA_BIOMAN,
                SAGA_RADITZ, SAGA_NAPPA, SAGA_VEGETA, SAGA_OZARU_VEGETA, SAGA_OZARU,

                // SAGA FRIEZA
                SAGA_FRIEZA_SOLDIER, SAGA_FRIEZA_SOLDIER2, SAGA_FRIEZA_SOLDIER3, SAGA_MORO_SOLDIER,
                SAGA_CUI, SAGA_DODORIA, SAGA_VEGETA_NAMEK, SAGA_ZARBON, SAGA_ZARBON_TRANSF,
                SAGA_GULDO, SAGA_RECOOME, SAGA_BURTER, SAGA_JEICE, SAGA_GINYU, SAGA_GINYU_GOKU, SAGA_NAIL,
                SAGA_FREEZER_FIRST, SAGA_FREEZER_SECOND, SAGA_FREEZER_THIRD, SAGA_FREEZER_BASE, SAGA_FREEZER_FP,
                SAGA_KID_GOHAN, SAGA_KRILLIN, SAGA_TIEN_EARLY, SAGA_TEEN_YAMCHA, SAGA_YAMCHA, SAGA_GOKU_MID_BASE, SAGA_GOKU_MID_SSJ,

                // SAGA ANDROIDES / CELL
                SAGA_MECHA_FRIEZA, SAGA_KING_COLD, SAGA_DRGERO, SAGA_A19, SAGA_A18, SAGA_A17, SAGA_A16,
                SAGA_CELL_IMPERFECT, SAGA_PICCOLO_KAMI, SAGA_CELL_SEMIPERFECT,
                SAGA_VEGETA_MID, SAGA_VEGETA_MID_SSJ, SAGA_VEGETA_MID_SSG2,
                SAGA_FUTURE_TRUNKS_KID_BASE, SAGA_FUTURE_TRUNKS_KID_SSJ, SAGA_FUTURE_TRUNKS_BASE, SAGA_FUTURE_TRUNKS_SSJ, SAGA_FUTURE_TRUNKS_SSG3,
                SAGA_CELL_PERFECT, SAGA_GOHAN_MID_BASE, SAGA_GOHAN_MID_SSJ, SAGA_GOHAN_MID_SSJ2,
                SAGA_FUTURE_GOHAN_BASE, SAGA_FUTURE_GOHAN_SSJ, SAGA_CELL_SUPERPERFECT, SAGA_CELL_JR, SAGA_MR_SATAN,

                // SAGA MAJIN BUU
                SAGA_GOKU_END_BASE, SAGA_GOKU_END_SSJ, SAGA_GOKU_END_SSJ2, SAGA_GOKU_END_SSJ3,
                SAGA_VEGETA_END_BASE, SAGA_VEGETA_END_SSJ, SAGA_VEGETA_END_SSJ2, SAGA_VEGETA_MAJIN,
                SAGA_GOHAN_END_BASE, SAGA_GOHAN_END_SSJ, SAGA_GOHAN_END_SSJ2, SAGA_GOHAN_END_ULTIMATE,
                SAGA_GOTEN, SAGA_GOTEN_SSJ, SAGA_KID_TRUNKS, SAGA_KID_TRUNKS_SSJ,
                SAGA_GOTENKS, SAGA_GOTENKS_SSJ, SAGA_GOTENKS_SSJ3,
                SAGA_SHIN, SAGA_VIDEL, SAGA_BULMA, SAGA_KIBITO,
                SAGA_SPOPOVITCH, SAGA_PUIPUI, SAGA_YAKON, SAGA_DABURA, SAGA_BABIDI,
                SAGA_BUU_FAT, SAGA_EVILBUU, SAGA_SUPERBUU, SAGA_SUPERBUU_PICCOLO, SAGA_SUPERBUU_GOTENKS, SAGA_SUPERBUU_GOHAN, SAGA_KIDBUU,
                SAGA_VEGETTO_BASE, SAGA_VEGETTO_SSJ,

                // PELICULAS
                SAGA_GARLICK_JR, SAGA_GARLICK_JR_TRANSFORMED, SAGA_DR_WHEELO, SAGA_TURLES,
                SAGA_SLUG_SOLDIER, SAGA_SLUG, SAGA_SLUG_GIANT,
                SAGA_DORE, SAGA_SALZA, SAGA_NEIZ, SAGA_COOLER, SAGA_COOLER_5TA, SAGA_GETE_ROBOT, SAGA_METAL_COOLER, SAGA_METAL_COOLER_CORE,
                SAGA_A14, SAGA_A15, SAGA_A13, SAGA_SUPER_A13,
                SAGA_PARAGUS, SAGA_BROLY_BASE, SAGA_BROLY_SSJ_RESTRICTED, SAGA_BROLY_SSJ, SAGA_BROLY_LSSJ,
                SAGA_ZANGYA, SAGA_GOKUA, SAGA_BIDO, SAGA_BUJIN, SAGA_BOJACK, SAGA_BOJACK_FP,
                SAGA_BIO_BROLY, SAGA_BIO_BROLY_GIANT, SAGA_PAIKUHAN, SAGA_JANEMBA_FAT, SAGA_SUPER_JANEMBA, SAGA_GOGETA_SSJ,
                SAGA_HIRUDEGARN, SAGA_HIRUDEGARN_INCOMPLETE_1, SAGA_HIRUDEGARN_INCOMPLETE_2, SAGA_SUPER_HIRUDEGARN,

                // SAGA GT
                SAGA_UUB, SAGA_MAJUUB,
                SAGA_GOKU_GT, SAGA_GOKU_GT_SSJ, SAGA_GOKU_GT_SSJ3, SAGA_GOKU_GT_SSJ4,
                SAGA_VEGETA_GT, SAGA_VEGETA_GT_SSJ, SAGA_VEGETA_GT_SSJ2, SAGA_VEGETA_GT_SSJ4,
                SAGA_GOHAN_GT, SAGA_GOHAN_GT_SSJ, SAGA_GOHAN_GT_BABY,
                SAGA_GOTEN_GT, SAGA_GOTEN_GT_SSJ, SAGA_GOTEN_GT_BABY,
                SAGA_TRUNKS_GT, SAGA_TRUNKS_GT_SSJ, SAGA_TRUNKS_GT_BABY,
                SAGA_PAN, SAGA_GOGETA_SSJ4, SAGA_A18_GT,
                SAGA_LEDGIC, SAGA_BON_PARA, SAGA_DON_PARA, SAGA_SON_PARA, SAGA_LUUD,
                SAGA_RILLDO, SAGA_METAL_RILLDO, SAGA_HYPER_RILLDO,
                SAGA_BABY_VEGETA, SAGA_SUPER_BABY_VEGETA, SAGA_SUPER_BABY_VEGETA2, SAGA_BABY_GOLDEN_OZARU, SAGA_BABY,
                SAGA_SUPER_17,
                SAGA_LIANG_XING_LONG, SAGA_WU_XING_LONG, SAGA_WU_XING_LONG_TRANSFORMED,
                SAGA_LIU_XING_LONG, SAGA_LIU_XING_LONG_TRANSFORMED, SAGA_QI_XING_LONG, SAGA_QI_XING_LONG_TRANSFORMED,
                SAGA_NEO_SHENRON, SAGA_NEO_SHENRON_TRANSFORMED, SAGA_EIS_SHENRON, SAGA_SYN_SHENRON, SAGA_OMEGA_SHENRON,

                // SAGA DAIMA
                SAGA_GOKU_DAIMA, SAGA_GOKU_DAIMA_SSJ, SAGA_GOKU_DAIMA_SSJ2, SAGA_GOKU_DAIMA_SSJ3, SAGA_GOKU_DAIMA_SSJ4,
                SAGA_GOKU_MINI, SAGA_GOKU_MINI_SSJ, SAGA_GOKU_MINI_SSJ2, SAGA_GOKU_MINI_SSJ3, SAGA_GOKU_MINI_SSJ4,
                SAGA_VEGETA_DAIMA, SAGA_VEGETA_DAIMA_SSJ, SAGA_VEGETA_DAIMA_SSJ2, SAGA_VEGETA_DAIMA_SSJ3,
                SAGA_VEGETA_MINI, SAGA_VEGETA_MINI_SSJ, SAGA_VEGETA_MINI_SSJ2, SAGA_VEGETA_MINI_SSJ3,
                SAGA_GLORIO, SAGA_GOMAH_MINI, SAGA_GOMAH_THIRD_EYE, SAGA_GOMAH_SOLDIER_1, SAGA_GOMAH_SOLDIER_2, SAGA_MAJIN_DUU, SAGA_MAJIN_KUU,
                SAGA_TAMAGAMI_1, SAGA_TAMAGAMI_1_POWERED, SAGA_TAMAGAMI_2, SAGA_TAMAGAMI_2_POWERED, SAGA_TAMAGAMI_3, SAGA_TAMAGAMI_3_POWERED,

                // EXTRA
                SHADOW_DUMMY, MINI_BUU, WILD_GIRAN, SAGA_OGRE_RED, SAGA_OGRE_BLUE, MINI_JANEMBA_STAMPEDE,

                // WORLD BOSSES
                WORLDBOSS_JANEMBA_FAT, WORLDBOSS_SUPER_JANEMBA, WORLDBOSS_MINI_JANEMBA, WORLDBOSS_TURLES,
                WORLDBOSS_METAL_COOLER_CORE, WORLDBOSS_METAL_COOLER, WORLDBOSS_METAL_COOLER_COPY,
                WORLDBOSS_TAMAGAMI_3, WORLDBOSS_TAMAGAMI_3_POWERED, WORLDBOSS_TAMAGAMI_2, WORLDBOSS_TAMAGAMI_2_POWERED,
                WORLDBOSS_TAMAGAMI_1, WORLDBOSS_TAMAGAMI_1_POWERED, WORLDBOSS_GOMAH
        );
    }

    private static Map<String, ModHolder<EntityType<DragonWishEntity>>> registerDragonWishEntities() {
        Map<String, ModHolder<EntityType<DragonWishEntity>>> registered = new LinkedHashMap<>();
        for (DragonDefinition definition : DragonBallDefinitions.getBootstrapDragons()) {
            ModHolder<EntityType<DragonWishEntity>> entity = REGISTRAR.entity(definition.getEntityRegistryName(),
                    () -> EntityType.Builder.<DragonWishEntity>of((type, level) -> new DragonWishEntity(type, level, definition.getId()), MobCategory.CREATURE)
                            .sized(definition.getEntityWidth(), definition.getEntityHeight())
                            .clientTrackingRange(32)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, definition.getEntityRegistryName()).toString()));
            registered.put(definition.getId(), entity);
        }
        return Map.copyOf(registered);
    }

    public static ModHolder<EntityType<DragonWishEntity>> getDragonWishEntityOrThrow(String dragonId) {
        ModHolder<EntityType<DragonWishEntity>> entity = DRAGON_WISH_ENTITIES.get(dragonId);
        if (entity == null) {
            throw new IllegalArgumentException("No dragon wish entity registered for dragon '" + dragonId + "'");
        }
        return entity;
    }

    public static Map<String, ModHolder<EntityType<DragonWishEntity>>> getDragonWishEntities() {
        return DRAGON_WISH_ENTITIES;
    }

    public static final ModHolder<EntityType<AllMastersEntity.MasterKarinEntity>> MASTER_KARIN =
            REGISTRAR.entity("master_karin",
                    () -> EntityType.Builder.of(AllMastersEntity.MasterKarinEntity::new, MobCategory.CREATURE)
                            .sized(0.8f, 0.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "master_karin").toString()));
    public static final ModHolder<EntityType<AllMastersEntity.MasterGokuEntity>> MASTER_GOKU =
            REGISTRAR.entity("master_goku",
                    () -> EntityType.Builder.of(AllMastersEntity.MasterGokuEntity::new, MobCategory.CREATURE)
                            .sized(0.8f, 2.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "master_goku").toString()));
    public static final ModHolder<EntityType<AllMastersEntity.MasterKaiosamaEntity>> MASTER_KAIOSAMA =
            REGISTRAR.entity("master_kaiosama",
                    () -> EntityType.Builder.of(AllMastersEntity.MasterKaiosamaEntity::new, MobCategory.CREATURE)
                            .sized(0.8f, 1.5f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "master_kaiosama").toString()));
    public static final ModHolder<EntityType<AllMastersEntity.MasterRoshiEntity>> MASTER_ROSHI =
            REGISTRAR.entity("master_roshi",
                    () -> EntityType.Builder.of(AllMastersEntity.MasterRoshiEntity::new, MobCategory.CREATURE)
                            .sized(0.8f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "master_roshi").toString()));
    public static final ModHolder<EntityType<AllMastersEntity.MasterUranaiEntity>> MASTER_URANAI =
            REGISTRAR.entity("master_uranai",
                    () -> EntityType.Builder.of(AllMastersEntity.MasterUranaiEntity::new, MobCategory.CREATURE)
                            .sized(0.8f, 1.4f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "master_uranai").toString()));
    public static final ModHolder<EntityType<AllMastersEntity.MasterUranaiEarthEntity>> MASTER_URANAI_EARTH =
            REGISTRAR.entity("master_uranai_earth",
                    () -> EntityType.Builder.of(AllMastersEntity.MasterUranaiEarthEntity::new, MobCategory.CREATURE)
                            .sized(0.8f, 1.4f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "master_uranai_earth").toString()));
    public static final ModHolder<EntityType<AllMastersEntity.MasterEnmaEntity>> MASTER_ENMA =
            REGISTRAR.entity("master_enma",
                    () -> EntityType.Builder.of(AllMastersEntity.MasterEnmaEntity::new, MobCategory.CREATURE)
                            .sized(5.5f, 7.5f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "master_enma").toString()));
    public static final ModHolder<EntityType<AllMastersEntity.MasterDendeEntity>> MASTER_DENDE =
            REGISTRAR.entity("master_dende",
                    () -> EntityType.Builder.of(AllMastersEntity.MasterDendeEntity::new, MobCategory.CREATURE)
                            .sized(0.8f, 2.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "master_dende").toString()));
    public static final ModHolder<EntityType<AllMastersEntity.MasterGeroEntity>> MASTER_GERO =
            REGISTRAR.entity("master_gero",
                    () -> EntityType.Builder.of(AllMastersEntity.MasterGeroEntity::new, MobCategory.CREATURE)
                            .sized(0.8f, 2.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "master_gero").toString()));
    public static final ModHolder<EntityType<AllMastersEntity.MasterPopoEntity>> MASTER_POPO =
            REGISTRAR.entity("master_popo",
                    () -> EntityType.Builder.of(AllMastersEntity.MasterPopoEntity::new, MobCategory.CREATURE)
                            .sized(0.8f, 2.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "master_popo").toString()));
    public static final ModHolder<EntityType<AllMastersEntity.MasterGuruEntity>> MASTER_GURU =
            REGISTRAR.entity("master_guru",
                    () -> EntityType.Builder.of(AllMastersEntity.MasterGuruEntity::new, MobCategory.CREATURE)
                            .sized(1.3f, 3.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "master_guru").toString()));
    public static final ModHolder<EntityType<AllMastersEntity.MasterToribotEntity>> MASTER_TORIBOT =
            REGISTRAR.entity("master_toribot",
                    () -> EntityType.Builder.of(AllMastersEntity.MasterToribotEntity::new, MobCategory.CREATURE)
                            .sized(0.6f, 1.4f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "master_toribot").toString()));

    public static final ModHolder<EntityType<AllMastersEntity.MasterPiccolo>> MASTER_PICCOLO =
            REGISTRAR.entity("master_piccolo",
                    () -> EntityType.Builder.of(AllMastersEntity.MasterPiccolo::new, MobCategory.CREATURE)
                            .sized(0.8f, 2.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "master_piccolo").toString()));
    public static final ModHolder<EntityType<AllMastersEntity.MasterGohan>> MASTER_GOHAN =
            REGISTRAR.entity("master_gohan",
                    () -> EntityType.Builder.of(AllMastersEntity.MasterGohan::new, MobCategory.CREATURE)
                            .sized(0.8f, 2.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "master_gohan").toString()));
    public static final ModHolder<EntityType<AllMastersEntity.MasterBabidi>> MASTER_BABIDI =
            REGISTRAR.entity("master_babidi",
                    () -> EntityType.Builder.of(AllMastersEntity.MasterBabidi::new, MobCategory.CREATURE)
                            .sized(0.6f, 1.2f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "master_babidi").toString()));
    public static final ModHolder<EntityType<AllMastersEntity.MasterOldKai>> MASTER_OLDKAI =
            REGISTRAR.entity("master_oldkai",
                    () -> EntityType.Builder.of(AllMastersEntity.MasterOldKai::new, MobCategory.CREATURE)
                            .sized(0.6f, 1.6f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "master_oldkai").toString()));
    public static final ModHolder<EntityType<AllMastersEntity.MasterCell>> MASTER_CELL =
            REGISTRAR.entity("master_cell",
                    () -> EntityType.Builder.of(AllMastersEntity.MasterCell::new, MobCategory.CREATURE)
                            .sized(0.8f, 2.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "master_cell").toString()));
    public static final ModHolder<EntityType<AllMastersEntity.MasterVegeta>> MASTER_VEGETA =
            REGISTRAR.entity("master_vegeta",
                    () -> EntityType.Builder.of(AllMastersEntity.MasterVegeta::new, MobCategory.CREATURE)
                            .sized(0.8f, 2.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "master_vegeta").toString()));
    public static final ModHolder<EntityType<AllMastersEntity.MasterFrieza>> MASTER_FRIEZA =
            REGISTRAR.entity("master_frieza",
                    () -> EntityType.Builder.of(AllMastersEntity.MasterFrieza::new, MobCategory.CREATURE)
                            .sized(0.8f, 2.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "master_frieza").toString()));
    public static final ModHolder<EntityType<AllMastersEntity.MasterTrunks>> MASTER_TRUNKS =
            REGISTRAR.entity("master_trunks",
                    () -> EntityType.Builder.of(AllMastersEntity.MasterTrunks::new, MobCategory.CREATURE)
                            .sized(0.8f, 2.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "master_trunks").toString()));
    public static final ModHolder<EntityType<AllMastersEntity.MasterYamcha>> MASTER_YAMCHA =
            REGISTRAR.entity("master_yamcha",
                    () -> EntityType.Builder.of(AllMastersEntity.MasterYamcha::new, MobCategory.CREATURE)
                            .sized(0.8f, 2.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "master_yamcha").toString()));
    public static final ModHolder<EntityType<AllMastersEntity.MasterKrillin>> MASTER_KRILLIN =
            REGISTRAR.entity("master_krillin",
                    () -> EntityType.Builder.of(AllMastersEntity.MasterKrillin::new, MobCategory.CREATURE)
                            .sized(0.6f, 1.6f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "master_krillin").toString()));
    public static final ModHolder<EntityType<AllMastersEntity.MasterTien>> MASTER_TIEN =
            REGISTRAR.entity("master_tien",
                    () -> EntityType.Builder.of(AllMastersEntity.MasterTien::new, MobCategory.CREATURE)
                            .sized(0.8f, 2.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "master_tien").toString()));
    public static final ModHolder<EntityType<AllMastersEntity.MasterBeerus>> MASTER_BEERUS =
            REGISTRAR.entity("master_beerus",
                    () -> EntityType.Builder.of(AllMastersEntity.MasterBeerus::new, MobCategory.CREATURE)
                            .sized(0.8f, 2.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "master_beerus").toString()));
    public static final ModHolder<EntityType<AllMastersEntity.MasterWhis>> MASTER_WHIS =
            REGISTRAR.entity("master_whis",
                    () -> EntityType.Builder.of(AllMastersEntity.MasterWhis::new, MobCategory.CREATURE)
                            .sized(0.8f, 2.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "master_whis").toString()));
    public static final ModHolder<EntityType<AllMastersEntity.MasterGrandKaiEntity>> MASTER_GRANDKAI =
            REGISTRAR.entity("master_grandkai",
                    () -> EntityType.Builder.of(AllMastersEntity.MasterGrandKaiEntity::new, MobCategory.CREATURE)
                            .sized(0.8f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "master_grandkai").toString()));
    public static final ModHolder<EntityType<AllMastersEntity.MasterOtherworldAnnouncerEntity>> MASTER_OTHERWORLD_ANNOUNCER =
            REGISTRAR.entity("master_otherworld_announcer",
                    () -> EntityType.Builder.of(AllMastersEntity.MasterOtherworldAnnouncerEntity::new, MobCategory.CREATURE)
                            .sized(0.8f, 2.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "master_otherworld_announcer").toString()));
    public static final ModHolder<EntityType<AllMastersEntity.WorldTournamentAnnouncerEntity>> WORLD_TOURNAMENT_ANNOUNCER =
            REGISTRAR.entity("saga_world_tournament_announcer",
                    () -> EntityType.Builder.of(AllMastersEntity.WorldTournamentAnnouncerEntity::new, MobCategory.CREATURE)
                            .sized(0.6f, 1.9f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_world_tournament_announcer").toString()));

    public static final ModHolder<EntityType<Dino1Entity>> DINOSAUR1 =
            REGISTRAR.entity("dino1",
                    () -> EntityType.Builder.of(Dino1Entity::new, MobCategory.MONSTER)
                            .sized(2.2f, 5.1f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "dino1").toString()));
    public static final ModHolder<EntityType<Dino2Entity>> DINOSAUR2 =
            REGISTRAR.entity("dino2",
                    () -> EntityType.Builder.of(Dino2Entity::new, MobCategory.MONSTER)
                            .sized(3.3f, 5.2f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "dino2").toString()));
    public static final ModHolder<EntityType<DinoFlyEntity>> DINOSAUR3 =
            REGISTRAR.entity("dino3",
                    () -> EntityType.Builder.of(DinoFlyEntity::new, MobCategory.MONSTER)
                            .sized(1.8f, 1.5f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "dino3").toString()));
    public static final ModHolder<EntityType<Dino1Entity>> DINO_KID =
            REGISTRAR.entity("dinokid",
                    () -> EntityType.Builder.of(Dino1Entity::new, MobCategory.MONSTER)
                            .sized(1.0f, 1.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "dinokid").toString()));
    public static final ModHolder<EntityType<SabertoothEntity>> SABERTOOTH =
            REGISTRAR.entity("sabertooth",
                    () -> EntityType.Builder.of(SabertoothEntity::new, WILD_ENEMY)
                            .sized(1.8f, 1.2f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "sabertooth").toString()));
    public static final ModHolder<EntityType<SagaZFightersEntity.WildGiranEntity>> WILD_GIRAN =
            REGISTRAR.entity("giran",
                    () -> EntityType.Builder.of(SagaZFightersEntity.WildGiranEntity::new, WILD_ENEMY)
                            .sized(1.2f, 2.9f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "giran").toString()));
    public static final ModHolder<EntityType<NamekFrogEntity>> NAMEK_FROG =
            REGISTRAR.entity("namek_frog",
                    () -> EntityType.Builder.of(NamekFrogEntity::new, MobCategory.AMBIENT)
                            .sized(0.4f, 0.4f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "namek_frog").toString()));
    public static final ModHolder<EntityType<NamekFrogGinyuEntity>> NAMEK_FROG_GINYU =
            REGISTRAR.entity("namek_frog_ginyu",
                    () -> EntityType.Builder.of(NamekFrogGinyuEntity::new, MobCategory.AMBIENT)
                            .sized(0.4f, 0.4f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "namek_frog_ginyu").toString()));
    public static final ModHolder<EntityType<GiantFishEntity>> GIANT_FISH =
            REGISTRAR.entity("giant_fish",
                    () -> EntityType.Builder.of(GiantFishEntity::new, MobCategory.WATER_CREATURE)
                            .sized(1.9f, 1.8f)
                            .clientTrackingRange(10)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "giant_fish").toString()));
    public static final ModHolder<EntityType<GiantTurtleEntity>> GIANT_TURTLE =
            REGISTRAR.entity("giant_turtle",
                    () -> EntityType.Builder.of(GiantTurtleEntity::new, MobCategory.CREATURE)
                            .sized(0.9f, 0.9f)
                            .clientTrackingRange(10)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "giant_turtle").toString()));

    public static final ModHolder<EntityType<BanditEntity>> BANDIT =
            REGISTRAR.entity("bandit",
                    () -> EntityType.Builder.of(BanditEntity::new, WILD_ENEMY)
                            .sized(1.4f, 3.2f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "bandit").toString()));
    public static final ModHolder<EntityType<RobotEntity>> RED_RIBBON_ROBOT1 =
            REGISTRAR.entity("robot1",
                    () -> EntityType.Builder.of(RobotEntity::new, WILD_ENEMY)
                            .sized(1.7f, 4.5f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "robot1").toString()));
    public static final ModHolder<EntityType<RobotEntity>> RED_RIBBON_ROBOT2 =
            REGISTRAR.entity("robot2",
                    () -> EntityType.Builder.of(RobotEntity::new, WILD_ENEMY)
                            .sized(1.7f, 4.5f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "robot2").toString()));
    public static final ModHolder<EntityType<RobotEntity>> RED_RIBBON_ROBOT3 =
            REGISTRAR.entity("robot3",
                    () -> EntityType.Builder.of(RobotEntity::new, WILD_ENEMY)
                            .sized(1.7f, 4.5f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "robot3").toString()));
    public static final ModHolder<EntityType<RedRibbonSoldierEntity>> RED_RIBBON_SOLDIER =
            REGISTRAR.entity("red_ribbon_soldier",
                    () -> EntityType.Builder.of(RedRibbonSoldierEntity::new, WILD_ENEMY)
                            .sized(1.0f, 2.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "red_ribbon_soldier").toString()));
    public static final ModHolder<EntityType<NamekTraderEntity>> NAMEK_TRADER =
            REGISTRAR.entity("namek_trader",
                    () -> EntityType.Builder.of(NamekTraderEntity::new, MobCategory.CREATURE)
                            .sized(1.0f, 2.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "namek_trader").toString()));
    public static final ModHolder<EntityType<CCNamekianEntity>> CC_NAMEKIAN =
            REGISTRAR.entity("cc_namekian",
                    () -> EntityType.Builder.of(CCNamekianEntity::new, MobCategory.CREATURE)
                            .sized(1.0f, 2.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "cc_namekian").toString()));
    public static final ModHolder<EntityType<NamekWarriorEntity>> NAMEK_WARRIOR =
            REGISTRAR.entity("namek_warrior",
                    () -> EntityType.Builder.of(NamekWarriorEntity::new, MobCategory.CREATURE)
                            .sized(1.0f, 2.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "namek_warrior").toString()));
    public static final ModHolder<EntityType<DemonVillagersEntity.Resident>> DEMON_VILLAGER =
            REGISTRAR.entity("demon_villager",
                    () -> EntityType.Builder.<DemonVillagersEntity.Resident>of(DemonVillagersEntity.Resident::new, MobCategory.MISC)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "demon_villager").toString()));
    public static final ModHolder<EntityType<DemonVillagersEntity.TimePatroller>> TIME_PATROLLER =
            REGISTRAR.entity("time_patroller",
                    () -> EntityType.Builder.<DemonVillagersEntity.TimePatroller>of(DemonVillagersEntity.TimePatroller::new, MobCategory.MISC)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "time_patroller").toString()));
    public static final ModHolder<EntityType<SpacePodEntity>> SPACE_POD =
            REGISTRAR.entity("spacepod",
                    () -> EntityType.Builder.of(SpacePodEntity::new, MobCategory.CREATURE)
                            .sized(2.0f, 2.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "spacepod").toString()));
    public static final ModHolder<EntityType<FlyingNimbusEntity>> FLYING_NIMBUS =
            REGISTRAR.entity("flying_nimbus",
                    () -> EntityType.Builder.of(FlyingNimbusEntity::new, MobCategory.CREATURE)
                            .sized(2.0f, 1.3f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "flying_nimbus").toString()));
    public static final ModHolder<EntityType<BlackNimbusEntity>> BLACK_NIMBUS =
            REGISTRAR.entity("black_nimbus",
                    () -> EntityType.Builder.of(BlackNimbusEntity::new, MobCategory.CREATURE)
                            .sized(2.0f, 1.3f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "black_nimbus").toString()));
    public static final ModHolder<EntityType<CarEntity>> CAR =
            REGISTRAR.entity("car",
                    () -> EntityType.Builder.of(CarEntity::new, MobCategory.MISC)
                            .sized(2.4f, 1.3f)
                            .clientTrackingRange(10)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "car").toString()));
    public static final ModHolder<EntityType<CC576Entity>> CC576 =
            REGISTRAR.entity("cc576",
                    () -> EntityType.Builder.of(CC576Entity::new, MobCategory.MISC)
                            .sized(4.5f, 4.0f)
                            .clientTrackingRange(10)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "cc576").toString()));
    public static final ModHolder<EntityType<FriezaCapsuleEntity>> FRIEZA_CAPSULE =
            REGISTRAR.entity("frieza_capsule",
                    () -> EntityType.Builder.of(FriezaCapsuleEntity::new, MobCategory.MISC)
                            .sized(1.5f, 1.6f)
                            .clientTrackingRange(10)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "frieza_capsule").toString()));
    public static final ModHolder<EntityType<RobotEntity>> ROBOT_XENOVERSE =
            REGISTRAR.entity("robotxv",
                    () -> EntityType.Builder.of(RobotEntity::new, MobCategory.CREATURE)
                            .sized(1.5f, 1.5f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "robotxv").toString()));
    public static final ModHolder<EntityType<PunchMachineEntity>> PUNCH_MACHINE =
            REGISTRAR.entity("punch_machine",
                    () -> EntityType.Builder.of(PunchMachineEntity::new, MobCategory.CREATURE)
                            .sized(1.5f, 1.5f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "punch_machine").toString()));
    public static final ModHolder<EntityType<MajinSkillEntity>> MAJIN_SKILL =
            REGISTRAR.entity("majin_skill",
                    () -> EntityType.Builder.of(MajinSkillEntity::new, MobCategory.CREATURE)
                            .sized(0.5f, 0.5f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "majin_skill").toString()));
    public static final ModHolder<EntityType<CellJrEntity>> BIO_CELL_JR =
            REGISTRAR.entity("bio_cell_jr",
                    () -> EntityType.Builder.of(CellJrEntity::new, MobCategory.MONSTER)
                            .sized(0.8f, 1.6f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "bio_cell_jr").toString()));

    // SAGAS ENTITY

    /* SAGA CLASICO */

    public static final ModHolder<EntityType<SagaGokuEntity.SagaKidGokuEntity>> SAGA_KID_GOKU =
            REGISTRAR.entity("saga_kid_goku",
                    () -> EntityType.Builder.of(SagaGokuEntity.SagaKidGokuEntity::new, MobCategory.MONSTER)
                            .sized(0.5f, 1.1f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_kid_goku").toString()));
    public static final ModHolder<EntityType<SagaZFightersEntity.OolongEntity>> SAGA_OOLONG =
            REGISTRAR.entity("saga_oolong",
                    () -> EntityType.Builder.of(SagaZFightersEntity.OolongEntity::new, MobCategory.MONSTER)
                            .sized(0.5f, 1.1f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_oolong").toString()));
    public static final ModHolder<EntityType<SagaZFightersEntity.OolongTransformedEntity>> SAGA_OOLONG_TRANSFORMED =
            REGISTRAR.entity("saga_oolong_transformed",
                    () -> EntityType.Builder.of(SagaZFightersEntity.OolongTransformedEntity::new, MobCategory.MONSTER)
                            .sized(1.2f, 2.5f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_oolong_transformed").toString()));
    public static final ModHolder<EntityType<SagaZFightersEntity.SagaTeenYamchaEntity>> SAGA_TEEN_YAMCHA =
            REGISTRAR.entity("saga_teen_yamcha",
                    () -> EntityType.Builder.of(SagaZFightersEntity.SagaTeenYamchaEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_teen_yamcha").toString()));
    public static final ModHolder<EntityType<SagaZFightersEntity.KidKrillinEntity>> SAGA_KID_KRILLIN =
            REGISTRAR.entity("saga_kid_krillin",
                    () -> EntityType.Builder.of(SagaZFightersEntity.KidKrillinEntity::new, MobCategory.MONSTER)
                            .sized(0.5f, 1.1f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_kid_krillin").toString()));
    public static final ModHolder<EntityType<SagaZFightersEntity.GiranEntity>> SAGA_GIRAN =
            REGISTRAR.entity("saga_giran",
                    () -> EntityType.Builder.of(SagaZFightersEntity.GiranEntity::new, MobCategory.MONSTER)
                            .sized(1.0f, 2.4f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_giran").toString()));
    public static final ModHolder<EntityType<SagaZFightersEntity.NamEntity>> SAGA_NAM =
            REGISTRAR.entity("saga_nam",
                    () -> EntityType.Builder.of(SagaZFightersEntity.NamEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 2.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_nam").toString()));
    public static final ModHolder<EntityType<SagaZFightersEntity.JackieChunEntity>> SAGA_JACKIE_CHUN =
            REGISTRAR.entity("saga_jackie_chun",
                    () -> EntityType.Builder.of(SagaZFightersEntity.JackieChunEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_jackie_chun").toString()));
    public static final ModHolder<EntityType<SagaZFightersEntity.JackieChunFPEntity>> SAGA_JACKIE_CHUN_FP =
            REGISTRAR.entity("saga_jackie_chun_fp",
                    () -> EntityType.Builder.of(SagaZFightersEntity.JackieChunFPEntity::new, MobCategory.MONSTER)
                            .sized(1.0f, 2.7f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_jackie_chun_fp").toString()));
    public static final ModHolder<EntityType<SagaRedRibbonEntities.ColonelSilverEntity>> SAGA_COLONEL_SILVER =
            REGISTRAR.entity("saga_colonel_silver",
                    () -> EntityType.Builder.of(SagaRedRibbonEntities.ColonelSilverEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.9f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_colonel_silver").toString()));
    public static final ModHolder<EntityType<SagaRedRibbonEntities.GeneralBlueEntity>> SAGA_GENERAL_BLUE =
            REGISTRAR.entity("saga_general_blue",
                    () -> EntityType.Builder.of(SagaRedRibbonEntities.GeneralBlueEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.9f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_general_blue").toString()));
    public static final ModHolder<EntityType<SagaRedRibbonEntities.SergeantMetallicEntity>> SAGA_SERGEANT_METALLIC =
            REGISTRAR.entity("saga_sergeant_metallic",
                    () -> EntityType.Builder.of(SagaRedRibbonEntities.SergeantMetallicEntity::new, MobCategory.MONSTER)
                            .sized(1.0f, 2.7f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_sergeant_metallic").toString()));
    public static final ModHolder<EntityType<SagaRedRibbonEntities.SergeantMetallicEntity>> SAGA_A8 =
            REGISTRAR.entity("saga_a8",
                    () -> EntityType.Builder.of(SagaRedRibbonEntities.SergeantMetallicEntity::new, MobCategory.MONSTER)
                            .sized(1.0f, 2.7f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_a8").toString()));
    public static final ModHolder<EntityType<SagaPilafEntities.PilafRobotEntity>> SAGA_PILAF_ROBOT =
            REGISTRAR.entity("saga_pilaf_robot",
                    () -> EntityType.Builder.of(SagaPilafEntities.PilafRobotEntity::new, MobCategory.MONSTER)
                            .sized(1.0f, 1.45f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_pilaf_robot").toString()));
    public static final ModHolder<EntityType<SagaPilafEntities.ShuRobotEntity>> SAGA_SHU_ROBOT =
            REGISTRAR.entity("saga_shu_robot",
                    () -> EntityType.Builder.of(SagaPilafEntities.ShuRobotEntity::new, MobCategory.MONSTER)
                            .sized(1.0f, 2.4f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_shu_robot").toString()));
    public static final ModHolder<EntityType<SagaPilafEntities.MaiRobotEntity>> SAGA_MAI_ROBOT =
            REGISTRAR.entity("saga_mai_robot",
                    () -> EntityType.Builder.of(SagaPilafEntities.MaiRobotEntity::new, MobCategory.MONSTER)
                            .sized(1.6f, 4.1f)
                            .clientTrackingRange(10)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_mai_robot").toString()));
    public static final ModHolder<EntityType<SagaPilafEntities.FusedPilafRobotEntity>> SAGA_PILAF_ROBOT_FUSED =
            REGISTRAR.entity("saga_pilaf_robot_fused",
                    () -> EntityType.Builder.of(SagaPilafEntities.FusedPilafRobotEntity::new, MobCategory.MONSTER)
                            .sized(1.8f, 5.2f)
                            .clientTrackingRange(10)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_pilaf_robot_fused").toString()));
    public static final ModHolder<EntityType<SagaPiccoloEntity.PiccoloDaimaoOldEntity>> SAGA_PICCOLO_DAIMAO_OLD =
            REGISTRAR.entity("saga_piccolo_daimao_old",
                    () -> EntityType.Builder.of(SagaPiccoloEntity.PiccoloDaimaoOldEntity::new, MobCategory.MONSTER)
                            .sized(0.9f, 2.3f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_piccolo_daimao_old").toString()));
    public static final ModHolder<EntityType<SagaPiccoloEntity.PiccoloDaimaoYoungEntity>> SAGA_PICCOLO_DAIMAO_YOUNG =
            REGISTRAR.entity("saga_piccolo_daimao_young",
                    () -> EntityType.Builder.of(SagaPiccoloEntity.PiccoloDaimaoYoungEntity::new, MobCategory.MONSTER)
                            .sized(1.0f, 2.6f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_piccolo_daimao_young").toString()));
    public static final ModHolder<EntityType<SagaPiccoloEntity.DrumEntity>> SAGA_DRUM =
            REGISTRAR.entity("saga_drum",
                    () -> EntityType.Builder.of(SagaPiccoloEntity.DrumEntity::new, MobCategory.MONSTER)
                            .sized(1.4f, 4.1f)
                            .clientTrackingRange(10)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_drum").toString()));
    public static final ModHolder<EntityType<SagaPiccoloEntity.MajuniaEntity>> SAGA_MAJUNIA =
            REGISTRAR.entity("saga_majunia",
                    () -> EntityType.Builder.of(SagaPiccoloEntity.MajuniaEntity::new, MobCategory.MONSTER)
                            .sized(0.8f, 2.2f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_majunia").toString()));
    public static final ModHolder<EntityType<SagaPiccoloEntity.MajuniaGiantEntity>> SAGA_MAJUNIA_GIANT =
            REGISTRAR.entity("saga_majunia_giant",
                    () -> EntityType.Builder.of(SagaPiccoloEntity.MajuniaGiantEntity::new, MobCategory.MONSTER)
                            .sized(4.0f, 11.0f)
                            .clientTrackingRange(32)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_majunia_giant").toString()));
    public static final ModHolder<EntityType<SagaPiccoloEntity.TambourineEntity>> SAGA_TAMBOURINE =
            REGISTRAR.entity("saga_tambourine",
                    () -> EntityType.Builder.of(SagaPiccoloEntity.TambourineEntity::new, MobCategory.MONSTER)
                            .sized(0.8f, 2.2f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_tambourine").toString()));
    public static final ModHolder<EntityType<SagaGokuEntity.SagaGokuT23Entity>> SAGA_GOKU_T23 =
            REGISTRAR.entity("saga_goku_t23",
                    () -> EntityType.Builder.of(SagaGokuEntity.SagaGokuT23Entity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_goku_t23").toString()));
    public static final ModHolder<EntityType<SagaZFightersEntity.YamchaT23Entity>> SAGA_YAMCHA_T23 =
            REGISTRAR.entity("saga_yamcha_t23",
                    () -> EntityType.Builder.of(SagaZFightersEntity.YamchaT23Entity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_yamcha_t23").toString()));
    public static final ModHolder<EntityType<SagaZFightersEntity.TienT23Entity>> SAGA_TIEN_T23 =
            REGISTRAR.entity("saga_tien_t23",
                    () -> EntityType.Builder.of(SagaZFightersEntity.TienT23Entity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_tien_t23").toString()));
    public static final ModHolder<EntityType<SagaZFightersEntity.ChiChiEntity>> SAGA_CHICHI =
            REGISTRAR.entity("saga_chichi",
                    () -> EntityType.Builder.of(SagaZFightersEntity.ChiChiEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_chichi").toString()));
    public static final ModHolder<EntityType<SagaZFightersEntity.YajirobeEntity>> SAGA_YAJIROBE =
            REGISTRAR.entity("saga_yajirobe",
                    () -> EntityType.Builder.of(SagaZFightersEntity.YajirobeEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_yajirobe").toString()));
    public static final ModHolder<EntityType<SagaZFightersEntity.YoungTienEntity>> SAGA_YOUNG_TIEN =
            REGISTRAR.entity("saga_young_tien",
                    () -> EntityType.Builder.of(SagaZFightersEntity.YoungTienEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_young_tien").toString()));
    public static final ModHolder<EntityType<SagaZFightersEntity.YoungYamchaEntity>> SAGA_YOUNG_YAMCHA =
            REGISTRAR.entity("saga_young_yamcha",
                    () -> EntityType.Builder.of(SagaZFightersEntity.YoungYamchaEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_young_yamcha").toString()));
    public static final ModHolder<EntityType<SagaZFightersEntity.MaskedWarriorEntity>> SAGA_MASKED_WARRIOR =
            REGISTRAR.entity("saga_masked_warrior",
                    () -> EntityType.Builder.of(SagaZFightersEntity.MaskedWarriorEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.9f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_masked_warrior").toString()));
    public static final ModHolder<EntityType<SagaZFightersEntity.DraculaEntity>> SAGA_DRACULA =
            REGISTRAR.entity("saga_dracula",
                    () -> EntityType.Builder.of(SagaZFightersEntity.DraculaEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.9f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_dracula").toString()));
    public static final ModHolder<EntityType<SagaZFightersEntity.AkkumanEntity>> SAGA_AKKUMAN =
            REGISTRAR.entity("saga_akkuman",
                    () -> EntityType.Builder.of(SagaZFightersEntity.AkkumanEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.9f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_akkuman").toString()));
    public static final ModHolder<EntityType<SagaZFightersEntity.InvisibleManEntity>> SAGA_INVISIBLE_MAN =
            REGISTRAR.entity("saga_invisible_man",
                    () -> EntityType.Builder.of(SagaZFightersEntity.InvisibleManEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.9f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_invisible_man").toString()));
    public static final ModHolder<EntityType<SagaRedRibbonEntities.SergeantMetallicEntity>> SAGA_MUMMY =
            REGISTRAR.entity("saga_mummy",
                    () -> EntityType.Builder.of(SagaRedRibbonEntities.SergeantMetallicEntity::new, MobCategory.MONSTER)
                            .sized(1.0f, 2.7f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_mummy").toString()));
    public static final ModHolder<EntityType<SagaRedRibbonEntities.GeneralBlackRobotEntity>> SAGA_GENERAL_BLACK_ROBOT =
            REGISTRAR.entity("saga_general_black_robot",
                    () -> EntityType.Builder.of(SagaRedRibbonEntities.GeneralBlackRobotEntity::new, MobCategory.MONSTER)
                            .sized(1.2f, 2.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_general_black_robot").toString()));
    public static final ModHolder<EntityType<SagaRedRibbonEntities.GeneralRedEntity>> SAGA_GENERAL_RED =
            REGISTRAR.entity("saga_general_red",
                    () -> EntityType.Builder.of(SagaRedRibbonEntities.GeneralRedEntity::new, MobCategory.MONSTER)
                            .sized(0.5f, 1.1f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_general_red").toString()));
    public static final ModHolder<EntityType<SagaRedRibbonEntities.TaoPaiPaiCyborgEntity>> SAGA_TAO_PAI_PAI_CYBORG =
            REGISTRAR.entity("saga_tao_pai_pai_cyborg",
                    () -> EntityType.Builder.of(SagaRedRibbonEntities.TaoPaiPaiCyborgEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.9f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_tao_pai_pai_cyborg").toString()));
    public static final ModHolder<EntityType<SagaRedRibbonEntities.TaoPaiPaiEntity>> SAGA_TAO_PAI_PAI =
            REGISTRAR.entity("saga_tao_pai_pai",
                    () -> EntityType.Builder.of(SagaRedRibbonEntities.TaoPaiPaiEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.9f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_tao_pai_pai").toString()));
    public static final ModHolder<EntityType<SagaRedRibbonEntities.NinjaMurasakiEntity>> SAGA_NINJA_MURASAKI =
            REGISTRAR.entity("saga_ninja_murasaki",
                    () -> EntityType.Builder.of(SagaRedRibbonEntities.NinjaMurasakiEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 2.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_ninja_murasaki").toString()));
    /* SAGA SAIYAN */
    public static final ModHolder<EntityType<SagaGokuEntity.SagaGokuEarlyEntity>> SAGA_GOKU_EARLY =
            REGISTRAR.entity("saga_goku_early",
                    () -> EntityType.Builder.of(SagaGokuEntity.SagaGokuEarlyEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_goku_early").toString()));
    public static final ModHolder<EntityType<SagaGokuEntity.SagaGokuEarlyEntity>> SAGA_GOKU_EARLY_NOWEIGHTS =
            REGISTRAR.entity("saga_goku_early_noweights",
                    () -> EntityType.Builder.of(SagaGokuEntity.SagaGokuEarlyEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_goku_early_noweights").toString()));
    public static final ModHolder<EntityType<SagaPiccoloEntity.SagaPiccoloEarlyEntity>> SAGA_PICCOLO_EARLY =
            REGISTRAR.entity("saga_piccolo",
                    () -> EntityType.Builder.of(SagaPiccoloEntity.SagaPiccoloEarlyEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_piccolo").toString()));
    public static final ModHolder<EntityType<SagaZFightersEntity.ChaozEntity>> SAGA_CHAOZ =
            REGISTRAR.entity("saga_chaoz",
                    () -> EntityType.Builder.of(SagaZFightersEntity.ChaozEntity::new, MobCategory.MONSTER)
                            .sized(0.5f, 1.3f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_chaoz").toString()));

    public static final ModHolder<EntityType<SagaSaibamanEntity>> SAGA_SAIBAMAN =
            REGISTRAR.entity("saga_saibaman1",
                    () -> EntityType.Builder.of(SagaSaibamanEntity::new, MobCategory.MONSTER)
                            .sized(0.8f, 1.6f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_saibaman1").toString()));
    public static final ModHolder<EntityType<SagaSaibamanEntity>> SAGA_SAIBAMAN2 =
            REGISTRAR.entity("saga_saibaman2",
                    () -> EntityType.Builder.of(SagaSaibamanEntity::new, MobCategory.MONSTER)
                            .sized(0.8f, 1.6f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_saibaman2").toString()));
    public static final ModHolder<EntityType<SagaSaibamanEntity>> SAGA_SAIBAMAN3 =
            REGISTRAR.entity("saga_saibaman3",
                    () -> EntityType.Builder.of(SagaSaibamanEntity::new, MobCategory.MONSTER)
                            .sized(0.8f, 1.6f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_saibaman3").toString()));
    public static final ModHolder<EntityType<SagaSaibamanEntity>> SAGA_SAIBAMAN4 =
            REGISTRAR.entity("saga_saibaman4",
                    () -> EntityType.Builder.of(SagaSaibamanEntity::new, MobCategory.MONSTER)
                            .sized(0.8f, 1.6f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_saibaman4").toString()));
    public static final ModHolder<EntityType<SagaSaibamanEntity>> SAGA_SAIBAMAN5 =
            REGISTRAR.entity("saga_saibaman5",
                    () -> EntityType.Builder.of(SagaSaibamanEntity::new, MobCategory.MONSTER)
                            .sized(0.8f, 1.6f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_saibaman5").toString()));
    public static final ModHolder<EntityType<SagaSaibamanEntity>> SAGA_SAIBAMAN6 =
            REGISTRAR.entity("saga_saibaman6",
                    () -> EntityType.Builder.of(SagaSaibamanEntity::new, MobCategory.MONSTER)
                            .sized(0.8f, 1.6f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_saibaman6").toString()));
    public static final ModHolder<EntityType<SagaSaibamanEntity.BiomanEntity>> SAGA_BIOMAN =
            REGISTRAR.entity("saga_bioman",
                    () -> EntityType.Builder.of(SagaSaibamanEntity.BiomanEntity::new, MobCategory.MONSTER)
                            .sized(0.8f, 1.6f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_bioman").toString()));
    public static final ModHolder<EntityType<SagaRaditzEntity>> SAGA_RADITZ =
            REGISTRAR.entity("saga_raditz",
                    () -> EntityType.Builder.of(SagaRaditzEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_raditz").toString()));
    public static final ModHolder<EntityType<SagaNappaEntity>> SAGA_NAPPA =
            REGISTRAR.entity("saga_nappa",
                    () -> EntityType.Builder.of(SagaNappaEntity::new, MobCategory.MONSTER)
                            .sized(1.3f, 2.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_nappa").toString()));
    public static final ModHolder<EntityType<SagaVegetaEntity.SagaVegetaExplorerEntity>> SAGA_VEGETA =
            REGISTRAR.entity("saga_vegeta",
                    () -> EntityType.Builder.of(SagaVegetaEntity.SagaVegetaExplorerEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_vegeta").toString()));
    public static final ModHolder<EntityType<SagaOzaruEntity>> SAGA_OZARU_VEGETA =
            REGISTRAR.entity("saga_ozaruvegeta",
                    () -> EntityType.Builder.of(SagaOzaruEntity::new, MobCategory.MONSTER)
                            .sized(6.5f, 10.0f)
                            .clientTrackingRange(32)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_ozaruvegeta").toString()));
    public static final ModHolder<EntityType<SagaOzaruEntity>> SAGA_OZARU =
            REGISTRAR.entity("saga_ozaru",
                    () -> EntityType.Builder.of(SagaOzaruEntity::new, MobCategory.MONSTER)
                            .sized(6.5f, 10.0f)
                            .clientTrackingRange(32)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_ozaru").toString()));
    public static final ModHolder<EntityType<SagaSaiyanInvadersEntity.Soldier>> SAGA_SAIYAN_SOLDIER =
            REGISTRAR.entity("saga_saiyan_soldier",
                    () -> EntityType.Builder.of(SagaSaiyanInvadersEntity.Soldier::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_saiyan_soldier").toString()));
    public static final ModHolder<EntityType<SagaSaiyanInvadersEntity.Elite>> SAGA_SAIYAN_ELITE =
            REGISTRAR.entity("saga_saiyan_elite",
                    () -> EntityType.Builder.of(SagaSaiyanInvadersEntity.Elite::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_saiyan_elite").toString()));
    public static final ModHolder<EntityType<SagaSaiyanInvadersEntity.Oozaru>> SAGA_SAIYAN_OOZARU =
            REGISTRAR.entity("saga_saiyan_oozaru",
                    () -> EntityType.Builder.of(SagaSaiyanInvadersEntity.Oozaru::new, MobCategory.MONSTER)
                            .sized(2.6f, 4.0f)
                            .clientTrackingRange(32)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_saiyan_oozaru").toString()));

    /*
    FRIEZA SAGA ENTITIES
    */

    public static final ModHolder<EntityType<SagaFriezaSoldier01Entity>> SAGA_FRIEZA_SOLDIER =
            REGISTRAR.entity("saga_friezasoldier01",
                    () -> EntityType.Builder.of(SagaFriezaSoldier01Entity::new, WILD_ENEMY)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_friezasoldier01").toString()));
    public static final ModHolder<EntityType<SagaFriezaSoldier02Entity>> SAGA_FRIEZA_SOLDIER2 =
            REGISTRAR.entity("saga_friezasoldier02",
                    () -> EntityType.Builder.of(SagaFriezaSoldier02Entity::new, WILD_ENEMY)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_friezasoldier02").toString()));
    public static final ModHolder<EntityType<SagaFriezaSoldier02Entity>> SAGA_FRIEZA_SOLDIER3 =
            REGISTRAR.entity("saga_friezasoldier03",
                    () -> EntityType.Builder.of(SagaFriezaSoldier02Entity::new, WILD_ENEMY)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_friezasoldier03").toString()));
    public static final ModHolder<EntityType<SagaFriezaSoldier01Entity>> SAGA_MORO_SOLDIER =
            REGISTRAR.entity("saga_morosoldier",
                    () -> EntityType.Builder.of(SagaFriezaSoldier01Entity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_morosoldier").toString()));
    public static final ModHolder<EntityType<SagaCuiEntity>> SAGA_CUI =
            REGISTRAR.entity("saga_cui",
                    () -> EntityType.Builder.of(SagaCuiEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_cui").toString()));
    public static final ModHolder<EntityType<SagaDodoriaEntity>> SAGA_DODORIA =
            REGISTRAR.entity("saga_dodoria",
                    () -> EntityType.Builder.of(SagaDodoriaEntity::new, MobCategory.MONSTER)
                            .sized(1.0f, 2.2f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_dodoria").toString()));
    public static final ModHolder<EntityType<SagaVegetaEntity.SagaVegetaNamekEntity>> SAGA_VEGETA_NAMEK =
            REGISTRAR.entity("saga_vegeta_namek",
                    () -> EntityType.Builder.of(SagaVegetaEntity.SagaVegetaNamekEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_vegeta_namek").toString()));
    public static final ModHolder<EntityType<SagaZarbonEntity>> SAGA_ZARBON =
            REGISTRAR.entity("saga_zarbon",
                    () -> EntityType.Builder.of(SagaZarbonEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_zarbon").toString()));
    public static final ModHolder<EntityType<SagaZarbonEntity.SagaZarbonT1Entity>> SAGA_ZARBON_TRANSF =
            REGISTRAR.entity("saga_zarbont1",
                    () -> EntityType.Builder.of(SagaZarbonEntity.SagaZarbonT1Entity::new, MobCategory.MONSTER)
                            .sized(1.3f, 2.1f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_zarbont1").toString()));
    public static final ModHolder<EntityType<SagaGinyuForcesEntity.SagaGuldoEntity>> SAGA_GULDO =
            REGISTRAR.entity("saga_guldo",
                    () -> EntityType.Builder.of(SagaGinyuForcesEntity.SagaGuldoEntity::new, MobCategory.MONSTER)
                            .sized(0.8f, 1.6f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_guldo").toString()));
    public static final ModHolder<EntityType<SagaGinyuForcesEntity.SagaRecoomeEntity>> SAGA_RECOOME =
            REGISTRAR.entity("saga_recoome",
                    () -> EntityType.Builder.of(SagaGinyuForcesEntity.SagaRecoomeEntity::new, MobCategory.MONSTER)
                            .sized(0.8f, 2.1f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_recoome").toString()));
    public static final ModHolder<EntityType<SagaGinyuForcesEntity.SagaBurterEntity>> SAGA_BURTER =
            REGISTRAR.entity("saga_burter",
                    () -> EntityType.Builder.of(SagaGinyuForcesEntity.SagaBurterEntity::new, MobCategory.MONSTER)
                            .sized(1.2f, 2.3f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_burter").toString()));
    public static final ModHolder<EntityType<SagaGinyuForcesEntity.SagaJeiceEntity>> SAGA_JEICE =
            REGISTRAR.entity("saga_jeice",
                    () -> EntityType.Builder.of(SagaGinyuForcesEntity.SagaJeiceEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_jeice").toString()));
    public static final ModHolder<EntityType<SagaGinyuForcesEntity.SagaGinyuEntity>> SAGA_GINYU =
            REGISTRAR.entity("saga_ginyu",
                    () -> EntityType.Builder.of(SagaGinyuForcesEntity.SagaGinyuEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_ginyu").toString()));
    public static final ModHolder<EntityType<SagaGinyuForcesEntity.SagaGinyuGokuEntity>> SAGA_GINYU_GOKU =
            REGISTRAR.entity("saga_ginyu_goku",
                    () -> EntityType.Builder.of(SagaGinyuForcesEntity.SagaGinyuGokuEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_ginyu_goku").toString()));
    public static final ModHolder<EntityType<SagaPiccoloEntity.SagaNailEntity>> SAGA_NAIL =
            REGISTRAR.entity("saga_nail",
                    () -> EntityType.Builder.of(SagaPiccoloEntity.SagaNailEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_nail").toString()));

    public static final ModHolder<EntityType<SagaFriezaEntity.SagaFriezaFirstForm>> SAGA_FREEZER_FIRST =
            REGISTRAR.entity("saga_frieza_first",
                    () -> EntityType.Builder.of(SagaFriezaEntity.SagaFriezaFirstForm::new, MobCategory.MONSTER)
                            .sized(0.5f, 1.6f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_frieza_first").toString()));
    public static final ModHolder<EntityType<SagaFriezaEntity.SagaFriezaSecondForm>> SAGA_FREEZER_SECOND =
            REGISTRAR.entity("saga_frieza_second",
                    () -> EntityType.Builder.of(SagaFriezaEntity.SagaFriezaSecondForm::new, MobCategory.MONSTER)
                            .sized(0.8f, 2.4f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_frieza_second").toString()));
    public static final ModHolder<EntityType<SagaFriezaEntity.SagaFriezaThirdForm>> SAGA_FREEZER_THIRD =
            REGISTRAR.entity("saga_frieza_third",
                    () -> EntityType.Builder.of(SagaFriezaEntity.SagaFriezaThirdForm::new, MobCategory.MONSTER)
                            .sized(1.0f, 2.5f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_frieza_base").toString()));
    public static final ModHolder<EntityType<SagaFriezaEntity.SagaFriezaFinalForm>> SAGA_FREEZER_BASE =
            REGISTRAR.entity("saga_frieza_base",
                    () -> EntityType.Builder.of(SagaFriezaEntity.SagaFriezaFinalForm::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_frieza_base").toString()));
    public static final ModHolder<EntityType<SagaFriezaEntity.SagaFriezaFPForm>> SAGA_FREEZER_FP =
            REGISTRAR.entity("saga_frieza_fp",
                    () -> EntityType.Builder.of(SagaFriezaEntity.SagaFriezaFPForm::new, MobCategory.MONSTER)
                            .sized(0.8f, 2.1f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_frieza_fp").toString()));
    public static final ModHolder<EntityType<SagaGohanEntity.SagaKidGohanEntity>> SAGA_KID_GOHAN =
            REGISTRAR.entity("saga_kid_gohan",
                    () -> EntityType.Builder.of(SagaGohanEntity.SagaKidGohanEntity::new, MobCategory.MONSTER)
                            .sized(0.5f, 1.3f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_kid_gohan").toString()));
    public static final ModHolder<EntityType<SagaZFightersEntity.SagaKrillinEntity>> SAGA_KRILLIN =
            REGISTRAR.entity("saga_krillin",
                    () -> EntityType.Builder.of(SagaZFightersEntity.SagaKrillinEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.6f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_krillin").toString()));
    public static final ModHolder<EntityType<SagaZFightersEntity.SagaTienShinhanEntity>> SAGA_TIEN_EARLY =
            REGISTRAR.entity("saga_tien_early",
                    () -> EntityType.Builder.of(SagaZFightersEntity.SagaTienShinhanEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_tien_early").toString()));

    public static final ModHolder<EntityType<SagaZFightersEntity.SagaYamchaEntity>> SAGA_YAMCHA =
            REGISTRAR.entity("saga_yamcha",
                    () -> EntityType.Builder.of(SagaZFightersEntity.SagaYamchaEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_yamcha").toString()));
    public static final ModHolder<EntityType<SagaGokuEntity.SagaGokuMidBaseEntity>> SAGA_GOKU_MID_BASE =
            REGISTRAR.entity("saga_goku_mid_base",
                    () -> EntityType.Builder.of(SagaGokuEntity.SagaGokuMidBaseEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_goku_mid_base").toString()));
    public static final ModHolder<EntityType<SagaGokuEntity.SagaGokuMidSSJEntity>> SAGA_GOKU_MID_SSJ =
            REGISTRAR.entity("saga_goku_mid_ssj",
                    () -> EntityType.Builder.of(SagaGokuEntity.SagaGokuMidSSJEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_goku_mid_ssj").toString()));

    /*
    ANDROID SAGA ENTITIES
    */
    public static final ModHolder<EntityType<SagaFriezaEntity.SagaMechaFrieza>> SAGA_MECHA_FRIEZA =
            REGISTRAR.entity("saga_mecha_frieza",
                    () -> EntityType.Builder.of(SagaFriezaEntity.SagaMechaFrieza::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_mecha_frieza").toString()));
    public static final ModHolder<EntityType<SagaFriezaEntity.SagaKingCold>> SAGA_KING_COLD =
            REGISTRAR.entity("saga_king_cold",
                    () -> EntityType.Builder.of(SagaFriezaEntity.SagaKingCold::new, MobCategory.MONSTER)
                            .sized(0.9f, 2.4f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_king_cold").toString()));
    public static final ModHolder<EntityType<SagaAndroidsEntity.SagaDrGeroEntity>> SAGA_DRGERO =
            REGISTRAR.entity("saga_drgero",
                    () -> EntityType.Builder.of(SagaAndroidsEntity.SagaDrGeroEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_drgero").toString()));
    public static final ModHolder<EntityType<SagaAndroidsEntity.SagaA19Entity>> SAGA_A19 =
            REGISTRAR.entity("saga_a19",
                    () -> EntityType.Builder.of(SagaAndroidsEntity.SagaA19Entity::new, MobCategory.MONSTER)
                            .sized(0.9f, 2.1f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_a19").toString()));
    public static final ModHolder<EntityType<SagaAndroidsEntity.SagaA18Entity>> SAGA_A18 =
            REGISTRAR.entity("saga_a18",
                    () -> EntityType.Builder.of(SagaAndroidsEntity.SagaA18Entity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_a18").toString()));
    public static final ModHolder<EntityType<SagaAndroidsEntity.SagaA17Entity>> SAGA_A17 =
            REGISTRAR.entity("saga_a17",
                    () -> EntityType.Builder.of(SagaAndroidsEntity.SagaA17Entity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_a17").toString()));
    public static final ModHolder<EntityType<SagaAndroidsEntity.SagaA16Entity>> SAGA_A16 =
            REGISTRAR.entity("saga_a16",
                    () -> EntityType.Builder.of(SagaAndroidsEntity.SagaA16Entity::new, MobCategory.MONSTER)
                            .sized(0.9f, 2.2f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_a16").toString()));
    public static final ModHolder<EntityType<SagaCellEntity.SagaImperfectCellEntity>> SAGA_CELL_IMPERFECT =
            REGISTRAR.entity("saga_cell_imperfect",
                    () -> EntityType.Builder.of(SagaCellEntity.SagaImperfectCellEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_cell_imperfect").toString()));
    public static final ModHolder<EntityType<SagaPiccoloEntity.SagaPiccoloKamiEntity>> SAGA_PICCOLO_KAMI =
            REGISTRAR.entity("saga_piccolo_kami",
                    () -> EntityType.Builder.of(SagaPiccoloEntity.SagaPiccoloKamiEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_piccolo_kami").toString()));
    public static final ModHolder<EntityType<SagaCellEntity.SagaSemiPerfectCellEntity>> SAGA_CELL_SEMIPERFECT =
            REGISTRAR.entity("saga_cell_semiperfect",
                    () -> EntityType.Builder.of(SagaCellEntity.SagaSemiPerfectCellEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_cell_semiperfect").toString()));
    public static final ModHolder<EntityType<SagaVegetaEntity.SagaVegetaMidBaseEntity>> SAGA_VEGETA_MID =
            REGISTRAR.entity("saga_vegeta_mid_base",
                    () -> EntityType.Builder.of(SagaVegetaEntity.SagaVegetaMidBaseEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_vegeta_mid_base").toString()));
    public static final ModHolder<EntityType<SagaVegetaEntity.SagaVegetaMidSSJEntity>> SAGA_VEGETA_MID_SSJ =
            REGISTRAR.entity("saga_vegeta_mid_ssj",
                    () -> EntityType.Builder.of(SagaVegetaEntity.SagaVegetaMidSSJEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_vegeta_mid_ssj").toString()));
    public static final ModHolder<EntityType<SagaVegetaEntity.SagaVegetaMidSSG2Entity>> SAGA_VEGETA_MID_SSG2 =
            REGISTRAR.entity("saga_vegeta_mid_ssg2",
                    () -> EntityType.Builder.of(SagaVegetaEntity.SagaVegetaMidSSG2Entity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_vegeta_mid_ssg2").toString()));
    public static final ModHolder<EntityType<SagaTrunksEntity.SagaFutureTrunksKidBaseEntity>> SAGA_FUTURE_TRUNKS_KID_BASE =
            REGISTRAR.entity("saga_ftrunks_kid_base",
                    () -> EntityType.Builder.of(SagaTrunksEntity.SagaFutureTrunksKidBaseEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.6f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_ftrunks_kid_base").toString()));
    public static final ModHolder<EntityType<SagaTrunksEntity.SagaFutureTrunksKidSSJEntity>> SAGA_FUTURE_TRUNKS_KID_SSJ =
            REGISTRAR.entity("saga_ftrunks_kid_ssj",
                    () -> EntityType.Builder.of(SagaTrunksEntity.SagaFutureTrunksKidSSJEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.6f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_ftrunks_kid_ssj").toString()));
    public static final ModHolder<EntityType<SagaTrunksEntity.SagaFutureTrunksBaseEntity>> SAGA_FUTURE_TRUNKS_BASE =
            REGISTRAR.entity("saga_ftrunks_base",
                    () -> EntityType.Builder.of(SagaTrunksEntity.SagaFutureTrunksBaseEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_ftrunks_base").toString()));
    public static final ModHolder<EntityType<SagaTrunksEntity.SagaFutureTrunksSSJEntity>> SAGA_FUTURE_TRUNKS_SSJ =
            REGISTRAR.entity("saga_ftrunks_ssj",
                    () -> EntityType.Builder.of(SagaTrunksEntity.SagaFutureTrunksSSJEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_ftrunks_ssj").toString()));
    public static final ModHolder<EntityType<SagaTrunksEntity.SagaFutureTrunksSSG3Entity>> SAGA_FUTURE_TRUNKS_SSG3 =
            REGISTRAR.entity("saga_ftrunks_ssg3",
                    () -> EntityType.Builder.of(SagaTrunksEntity.SagaFutureTrunksSSG3Entity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_ftrunks_ssg3").toString()));
    public static final ModHolder<EntityType<SagaCellEntity.SagaPerfectCellEntity>> SAGA_CELL_PERFECT =
            REGISTRAR.entity("saga_cell_perfect",
                    () -> EntityType.Builder.of(SagaCellEntity.SagaPerfectCellEntity::new, MobCategory.MONSTER)
                            .sized(0.8f, 2.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_cell_perfect").toString()));
    public static final ModHolder<EntityType<SagaGohanEntity.SagaGohanMidBaseEntity>> SAGA_GOHAN_MID_BASE =
            REGISTRAR.entity("saga_gohan_mid_base",
                    () -> EntityType.Builder.of(SagaGohanEntity.SagaGohanMidBaseEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.6f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_gohan_mid_base").toString()));
    public static final ModHolder<EntityType<SagaGohanEntity.SagaGohanMidSSJEntity>> SAGA_GOHAN_MID_SSJ =
            REGISTRAR.entity("saga_gohan_mid_ssj",
                    () -> EntityType.Builder.of(SagaGohanEntity.SagaGohanMidSSJEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.6f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_gohan_mid_ssj").toString()));
    public static final ModHolder<EntityType<SagaGohanEntity.SagaGohanMidSSJ2Entity>> SAGA_GOHAN_MID_SSJ2 =
            REGISTRAR.entity("saga_gohan_mid_ssj2",
                    () -> EntityType.Builder.of(SagaGohanEntity.SagaGohanMidSSJ2Entity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.6f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_gohan_mid_ssj2").toString()));
    public static final ModHolder<EntityType<SagaGohanEntity.SagaFutureGohanBaseEntity>> SAGA_FUTURE_GOHAN_BASE =
                REGISTRAR.entity("saga_fgohan_base",
                    () -> EntityType.Builder.of(SagaGohanEntity.SagaFutureGohanBaseEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_fgohan_base").toString()));
    public static final ModHolder<EntityType<SagaGohanEntity.SagaFutureGohanSSJEntity>> SAGA_FUTURE_GOHAN_SSJ =
            REGISTRAR.entity("saga_fgohan_ssj",
                    () -> EntityType.Builder.of(SagaGohanEntity.SagaFutureGohanSSJEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_fgohan_ssj").toString()));
    public static final ModHolder<EntityType<SagaCellEntity.SagaSuperPerfectCellEntity>> SAGA_CELL_SUPERPERFECT =
            REGISTRAR.entity("saga_cell_superperfect",
                    () -> EntityType.Builder.of(SagaCellEntity.SagaSuperPerfectCellEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_cell_superperfect").toString()));
    public static final ModHolder<EntityType<SagaCellEntity.SagaCellJREntity>> SAGA_CELL_JR =
            REGISTRAR.entity("saga_cell_jr",
                    () -> EntityType.Builder.of(SagaCellEntity.SagaCellJREntity::new, MobCategory.MONSTER)
                            .sized(0.8f, 1.6f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_cell_jr").toString()));
    public static final ModHolder<EntityType<SagaZFightersEntity.SagaMrSatanEntity>> SAGA_MR_SATAN =
            REGISTRAR.entity("saga_mr_satan",
                    () -> EntityType.Builder.of(SagaZFightersEntity.SagaMrSatanEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_mr_satan").toString()));

    /*
     BUU SAGA ENTITIES
     */
    public static final ModHolder<EntityType<SagaGokuEntity.SagaGokuEndBaseEntity>> SAGA_GOKU_END_BASE =
            REGISTRAR.entity("saga_goku_end_base",
                    () -> EntityType.Builder.of(SagaGokuEntity.SagaGokuEndBaseEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_goku_end_base").toString()));
    public static final ModHolder<EntityType<SagaGokuEntity.SagaGokuEndSSJEntity>> SAGA_GOKU_END_SSJ =
            REGISTRAR.entity("saga_goku_end_ssj",
                    () -> EntityType.Builder.of(SagaGokuEntity.SagaGokuEndSSJEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_goku_end_ssj").toString()));
    public static final ModHolder<EntityType<SagaGokuEntity.SagaGokuEndSSJ2Entity>> SAGA_GOKU_END_SSJ2 =
            REGISTRAR.entity("saga_goku_end_ssj2",
                    () -> EntityType.Builder.of(SagaGokuEntity.SagaGokuEndSSJ2Entity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_goku_end_ssj2").toString()));
    public static final ModHolder<EntityType<SagaGokuEntity.SagaGokuEndSSJ3Entity>> SAGA_GOKU_END_SSJ3 =
            REGISTRAR.entity("saga_goku_end_ssj3",
                    () -> EntityType.Builder.of(SagaGokuEntity.SagaGokuEndSSJ3Entity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_goku_end_ssj3").toString()));
    public static final ModHolder<EntityType<SagaVegetaEntity.SagaVegetaEndBaseEntity>> SAGA_VEGETA_END_BASE =
            REGISTRAR.entity("saga_vegeta_end_base",
                    () -> EntityType.Builder.of(SagaVegetaEntity.SagaVegetaEndBaseEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_vegeta_end_base").toString()));
    public static final ModHolder<EntityType<SagaVegetaEntity.SagaVegetaEndSSJEntity>> SAGA_VEGETA_END_SSJ =
            REGISTRAR.entity("saga_vegeta_end_ssj",
                    () -> EntityType.Builder.of(SagaVegetaEntity.SagaVegetaEndSSJEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_vegeta_end_ssj").toString()));
    public static final ModHolder<EntityType<SagaVegetaEntity.SagaVegetaEndSSJ2Entity>> SAGA_VEGETA_END_SSJ2 =
            REGISTRAR.entity("saga_vegeta_end_ssj2",
                    () -> EntityType.Builder.of(SagaVegetaEntity.SagaVegetaEndSSJ2Entity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_vegeta_end_ssj2").toString()));
    public static final ModHolder<EntityType<SagaVegetaEntity.SagaMajinVegetaEntity>> SAGA_VEGETA_MAJIN =
            REGISTRAR.entity("saga_vegeta_majin",
                    () -> EntityType.Builder.of(SagaVegetaEntity.SagaMajinVegetaEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_vegeta_majin").toString()));
    public static final ModHolder<EntityType<SagaGohanEntity.SagaGohanEndBaseEntity>> SAGA_GOHAN_END_BASE =
            REGISTRAR.entity("saga_gohan_end_base",
                    () -> EntityType.Builder.of(SagaGohanEntity.SagaGohanEndBaseEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_gohan_end_base").toString()));
    public static final ModHolder<EntityType<SagaGohanEntity.SagaGohanEndSSJEntity>> SAGA_GOHAN_END_SSJ =
            REGISTRAR.entity("saga_gohan_end_ssj",
                    () -> EntityType.Builder.of(SagaGohanEntity.SagaGohanEndSSJEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_gohan_end_ssj").toString()));
    public static final ModHolder<EntityType<SagaGohanEntity.SagaGohanEndSSJ2Entity>> SAGA_GOHAN_END_SSJ2 =
            REGISTRAR.entity("saga_gohan_end_ssj2",
                    () -> EntityType.Builder.of(SagaGohanEntity.SagaGohanEndSSJ2Entity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_gohan_end_ssj2").toString()));
    public static final ModHolder<EntityType<SagaGohanEntity.SagaGohanEndUltimateEntity>> SAGA_GOHAN_END_ULTIMATE =
            REGISTRAR.entity("saga_gohan_end_ultimate",
                    () -> EntityType.Builder.of(SagaGohanEntity.SagaGohanEndUltimateEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_gohan_end_ultimate").toString()));
    public static final ModHolder<EntityType<SagaGotenEntity.SagaGotenKidEntity>> SAGA_GOTEN =
            REGISTRAR.entity("saga_goten",
                    () -> EntityType.Builder.of(SagaGotenEntity.SagaGotenKidEntity::new, MobCategory.MONSTER)
                            .sized(0.5f, 1.3f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_goten").toString()));
    public static final ModHolder<EntityType<SagaGotenEntity.SagaGotenKidSSJEntity>> SAGA_GOTEN_SSJ =
            REGISTRAR.entity("saga_goten_ssj",
                    () -> EntityType.Builder.of(SagaGotenEntity.SagaGotenKidSSJEntity::new, MobCategory.MONSTER)
                            .sized(0.5f, 1.3f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_goten_ssj").toString()));
    public static final ModHolder<EntityType<SagaTrunksEntity.SagaKidTrunksBaseEntity>> SAGA_KID_TRUNKS =
            REGISTRAR.entity("saga_kid_trunks",
                    () -> EntityType.Builder.of(SagaTrunksEntity.SagaKidTrunksBaseEntity::new, MobCategory.MONSTER)
                            .sized(0.5f, 1.3f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_kid_trunks").toString()));
    public static final ModHolder<EntityType<SagaTrunksEntity.SagaKidTrunksSSJEntity>> SAGA_KID_TRUNKS_SSJ =
            REGISTRAR.entity("saga_kid_trunks_ssj",
                    () -> EntityType.Builder.of(SagaTrunksEntity.SagaKidTrunksSSJEntity::new, MobCategory.MONSTER)
                            .sized(0.5f, 1.3f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_kid_trunks_ssj").toString()));
    public static final ModHolder<EntityType<SagaGotenEntity.SagaGotenksBaseEntity>> SAGA_GOTENKS =
            REGISTRAR.entity("saga_gotenks",
                    () -> EntityType.Builder.of(SagaGotenEntity.SagaGotenksBaseEntity::new, MobCategory.MONSTER)
                            .sized(0.5f, 1.4f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_gotenks").toString()));
    public static final ModHolder<EntityType<SagaGotenEntity.SagaGotenksSSJEntity>> SAGA_GOTENKS_SSJ =
            REGISTRAR.entity("saga_gotenks_ssj",
                    () -> EntityType.Builder.of(SagaGotenEntity.SagaGotenksSSJEntity::new, MobCategory.MONSTER)
                            .sized(0.5f, 1.4f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_gotenks_ssj").toString()));
    public static final ModHolder<EntityType<SagaGotenEntity.SagaGotenksSSJ3Entity>> SAGA_GOTENKS_SSJ3 =
            REGISTRAR.entity("saga_gotenks_ssj3",
                    () -> EntityType.Builder.of(SagaGotenEntity.SagaGotenksSSJ3Entity::new, MobCategory.MONSTER)
                            .sized(0.5f, 1.4f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_gotenks_ssj3").toString()));
    public static final ModHolder<EntityType<SagaZFightersEntity.SagaShinEntity>> SAGA_SHIN =
            REGISTRAR.entity("saga_shin",
                    () -> EntityType.Builder.of(SagaZFightersEntity.SagaShinEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_shin").toString()));
    public static final ModHolder<EntityType<SagaZFightersEntity.SagaVidelEntity>> SAGA_VIDEL =
            REGISTRAR.entity("saga_videl",
                    () -> EntityType.Builder.of(SagaZFightersEntity.SagaVidelEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_videl").toString()));
    public static final ModHolder<EntityType<SagaZFightersEntity.BasicNPCEntity>> SAGA_BULMA =
            REGISTRAR.entity("saga_bulma",
                    () -> EntityType.Builder.of(SagaZFightersEntity.BasicNPCEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_bulma").toString()));
    public static final ModHolder<EntityType<SagaZFightersEntity.SagaKibitoEntity>> SAGA_KIBITO =
            REGISTRAR.entity("saga_kibito",
                    () -> EntityType.Builder.of(SagaZFightersEntity.SagaKibitoEntity::new, MobCategory.MONSTER)
                            .sized(0.9f, 2.2f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_kibito").toString()));
    public static final ModHolder<EntityType<SagaBabidiSoldiersEntity.SagaSpopovitchEntity>> SAGA_SPOPOVITCH =
            REGISTRAR.entity("saga_spopovitch",
                    () -> EntityType.Builder.of(SagaBabidiSoldiersEntity.SagaSpopovitchEntity::new, MobCategory.MONSTER)
                            .sized(0.9f, 2.2f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_spopovitch").toString()));
    public static final ModHolder<EntityType<SagaBabidiSoldiersEntity.SagaPuiPuiEntity>> SAGA_PUIPUI=
            REGISTRAR.entity("saga_puipui",
                    () -> EntityType.Builder.of(SagaBabidiSoldiersEntity.SagaPuiPuiEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_puipui").toString()));
    public static final ModHolder<EntityType<SagaBabidiSoldiersEntity.SagaYakonEntity>> SAGA_YAKON=
            REGISTRAR.entity("saga_yakon",
                    () -> EntityType.Builder.of(SagaBabidiSoldiersEntity.SagaYakonEntity::new, MobCategory.MONSTER)
                            .sized(1.1f, 2.5f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_yakon").toString()));
    public static final ModHolder<EntityType<SagaBabidiSoldiersEntity.DaburaEntity>> SAGA_DABURA=
            REGISTRAR.entity("saga_dabura",
                    () -> EntityType.Builder.of(SagaBabidiSoldiersEntity.DaburaEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_dabura").toString()));
    public static final ModHolder<EntityType<SagaBabidiSoldiersEntity.BabidiEntity>> SAGA_BABIDI=
            REGISTRAR.entity("saga_babidi",
                    () -> EntityType.Builder.of(SagaBabidiSoldiersEntity.BabidiEntity::new, MobCategory.MONSTER)
                            .sized(0.4f, 1.5f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_babidi").toString()));
    public static final ModHolder<EntityType<SagaBuuEntity.BuuFatEntity>> SAGA_BUU_FAT=
            REGISTRAR.entity("saga_buufat",
                    () -> EntityType.Builder.of(SagaBuuEntity.BuuFatEntity::new, MobCategory.MONSTER)
                            .sized(0.8f, 1.9f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_buufat").toString()));
    public static final ModHolder<EntityType<SagaBuuEntity.EvilBuuEntity>> SAGA_EVILBUU=
            REGISTRAR.entity("saga_evilbuu",
                    () -> EntityType.Builder.of(SagaBuuEntity.EvilBuuEntity::new, MobCategory.MONSTER)
                            .sized(0.5f, 2.1f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_evilbuu").toString()));
    public static final ModHolder<EntityType<SagaBuuEntity.MiniBuuEntity>> MINI_BUU =
            REGISTRAR.entity("mini_buu",
                    () -> EntityType.Builder.of(SagaBuuEntity.MiniBuuEntity::new, WILD_ENEMY)
                            .sized(0.4f, 0.9f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "mini_buu").toString()));
    public static final ModHolder<EntityType<SagaBuuEntity.SuperBuuEntity>> SAGA_SUPERBUU=
            REGISTRAR.entity("saga_superbuu",
                    () -> EntityType.Builder.of(SagaBuuEntity.SuperBuuEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 2.1f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_superbuu").toString()));
    public static final ModHolder<EntityType<SagaBuuEntity.SuperBuuPiccoloEntity>> SAGA_SUPERBUU_PICCOLO=
            REGISTRAR.entity("saga_superbuu_piccolo",
                    () -> EntityType.Builder.of(SagaBuuEntity.SuperBuuPiccoloEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 2.1f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_superbuu_piccolo").toString()));
    public static final ModHolder<EntityType<SagaBuuEntity.SuperBuuGotenksEntity>> SAGA_SUPERBUU_GOTENKS=
            REGISTRAR.entity("saga_superbuu_gotenks",
                    () -> EntityType.Builder.of(SagaBuuEntity.SuperBuuGotenksEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 2.1f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_superbuu_gotenks").toString()));
    public static final ModHolder<EntityType<SagaBuuEntity.SuperBuuGohanEntity>> SAGA_SUPERBUU_GOHAN=
            REGISTRAR.entity("saga_superbuu_gohan",
                    () -> EntityType.Builder.of(SagaBuuEntity.SuperBuuGohanEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 2.1f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_superbuu_gohan").toString()));
    public static final ModHolder<EntityType<SagaBuuEntity.KidBuuEntity>> SAGA_KIDBUU=
            REGISTRAR.entity("saga_kidbuu",
                    () -> EntityType.Builder.of(SagaBuuEntity.KidBuuEntity::new, MobCategory.MONSTER)
                            .sized(0.4f, 1.4f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_kidbuu").toString()));
    public static final ModHolder<EntityType<SagaVegetaEntity.SagaVegettoBaseEntity>> SAGA_VEGETTO_BASE =
            REGISTRAR.entity("saga_vegetto_base",
                    () -> EntityType.Builder.of(SagaVegetaEntity.SagaVegettoBaseEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_vegetto_base").toString()));
    public static final ModHolder<EntityType<SagaVegetaEntity.SagaVegettoSSJEntity>> SAGA_VEGETTO_SSJ =
            REGISTRAR.entity("saga_vegetto_ssj",
                    () -> EntityType.Builder.of(SagaVegetaEntity.SagaVegettoSSJEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_vegetto_ssj").toString()));

    // Garlick Jr.
    public static final ModHolder<EntityType<SagaMoviesEntity.GarlickJrEntity>> SAGA_GARLICK_JR =
            REGISTRAR.entity("saga_garlick_jr",
                    () -> EntityType.Builder.of(SagaMoviesEntity.GarlickJrEntity::new, MobCategory.MONSTER)
                            .sized(0.5f, 1.3f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_garlick_jr").toString()));
    public static final ModHolder<EntityType<SagaMoviesEntity.GarlickJrTransformedEntity>> SAGA_GARLICK_JR_TRANSFORMED =
            REGISTRAR.entity("saga_garlick_jr_transformed",
                    () -> EntityType.Builder.of(SagaMoviesEntity.GarlickJrTransformedEntity::new, MobCategory.MONSTER)
                            .sized(0.9f, 2.3f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_garlick_jr_transformed").toString()));

    // Dr. Wheelo
    public static final ModHolder<EntityType<SagaMoviesEntity.DrWheeloEntity>> SAGA_DR_WHEELO =
            REGISTRAR.entity("saga_dr_wheelo",
                    () -> EntityType.Builder.of(SagaMoviesEntity.DrWheeloEntity::new, MobCategory.MONSTER)
                            .sized(3.0f, 4.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_dr_wheelo").toString()));

    // Turles
    public static final ModHolder<EntityType<SagaMoviesEntity.TurlesEntity>> SAGA_TURLES =
            REGISTRAR.entity("saga_turles",
                    () -> EntityType.Builder.of(SagaMoviesEntity.TurlesEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 2.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_turles").toString()));

    // Lord Slug
    public static final ModHolder<EntityType<SagaMoviesEntity.SlugSoldierEntity>> SAGA_SLUG_SOLDIER =
            REGISTRAR.entity("saga_slug_soldier",
                    () -> EntityType.Builder.of(SagaMoviesEntity.SlugSoldierEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 2.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_slug_soldier").toString()));
    public static final ModHolder<EntityType<SagaMoviesEntity.SlugEntity>> SAGA_SLUG =
            REGISTRAR.entity("saga_slug",
                    () -> EntityType.Builder.of(SagaMoviesEntity.SlugEntity::new, MobCategory.MONSTER)
                            .sized(0.7f, 2.2f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_slug").toString()));
    public static final ModHolder<EntityType<SagaMoviesEntity.SlugGiantEntity>> SAGA_SLUG_GIANT =
            REGISTRAR.entity("saga_slug_giant",
                    () -> EntityType.Builder.of(SagaMoviesEntity.SlugGiantEntity::new, MobCategory.MONSTER)
                            .sized(4.5f, 12.0f)
                            .clientTrackingRange(32)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_slug_giant").toString()));

    // Cooler
    public static final ModHolder<EntityType<SagaMoviesEntity.CoolerSoldierEntity>> SAGA_SALZA =
            REGISTRAR.entity("saga_salza",
                    () -> EntityType.Builder.of(SagaMoviesEntity.CoolerSoldierEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 2.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_salza").toString()));

    public static final ModHolder<EntityType<SagaMoviesEntity.CoolerSoldierEntity>> SAGA_DORE =
            REGISTRAR.entity("saga_dore",
                    () -> EntityType.Builder.of(SagaMoviesEntity.CoolerSoldierEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 2.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_dore").toString()));

    public static final ModHolder<EntityType<SagaMoviesEntity.CoolerSoldierEntity>> SAGA_NEIZ =
            REGISTRAR.entity("saga_neiz",
                    () -> EntityType.Builder.of(SagaMoviesEntity.CoolerSoldierEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 2.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_neiz").toString()));

    public static final ModHolder<EntityType<SagaMoviesEntity.CoolerEntity>> SAGA_COOLER =
            REGISTRAR.entity("saga_cooler",
                    () -> EntityType.Builder.of(SagaMoviesEntity.CoolerEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 2.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_cooler").toString()));
    public static final ModHolder<EntityType<SagaMoviesEntity.Cooler5TAEntity>> SAGA_COOLER_5TA =
            REGISTRAR.entity("saga_cooler_5ta",
                    () -> EntityType.Builder.of(SagaMoviesEntity.Cooler5TAEntity::new, MobCategory.MONSTER)
                            .sized(0.8f, 2.3f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_cooler_5ta").toString()));

    // Meta-Cooler
    public static final ModHolder<EntityType<SagaMoviesEntity.GeteRobotEntity>> SAGA_GETE_ROBOT =
            REGISTRAR.entity("saga_gete_robot",
                    () -> EntityType.Builder.of(SagaMoviesEntity.GeteRobotEntity::new, MobCategory.MONSTER)
                            .sized(0.9f, 2.4f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_gete_robot").toString()));
    public static final ModHolder<EntityType<SagaMoviesEntity.MetalCoolerEntity>> SAGA_METAL_COOLER =
            REGISTRAR.entity("saga_metal_cooler",
                    () -> EntityType.Builder.of(SagaMoviesEntity.MetalCoolerEntity::new, MobCategory.MONSTER)
                            .sized(0.8f, 2.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_metal_cooler").toString()));
    public static final ModHolder<EntityType<SagaMoviesEntity.MetalCoolerCoreEntity>> SAGA_METAL_COOLER_CORE =
            REGISTRAR.entity("saga_metal_cooler_core",
                    () -> EntityType.Builder.of(SagaMoviesEntity.MetalCoolerCoreEntity::new, MobCategory.MONSTER)
                            .sized(4.5f, 12.0f)
                            .clientTrackingRange(32)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_metal_cooler_core").toString()));

    // Super Android 13
    public static final ModHolder<EntityType<SagaMoviesEntity.A14Entity>> SAGA_A14 =
            REGISTRAR.entity("saga_a14",
                    () -> EntityType.Builder.of(SagaMoviesEntity.A14Entity::new, MobCategory.MONSTER)
                            .sized(0.6f, 2.2f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_a14").toString()));
    public static final ModHolder<EntityType<SagaMoviesEntity.A15Entity>> SAGA_A15 =
            REGISTRAR.entity("saga_a15",
                    () -> EntityType.Builder.of(SagaMoviesEntity.A15Entity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.5f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_a15").toString()));
    public static final ModHolder<EntityType<SagaMoviesEntity.A13Entity>> SAGA_A13 =
            REGISTRAR.entity("saga_a13",
                    () -> EntityType.Builder.of(SagaMoviesEntity.A13Entity::new, MobCategory.MONSTER)
                            .sized(0.6f, 2.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_a13").toString()));
    public static final ModHolder<EntityType<SagaMoviesEntity.SuperA13Entity>> SAGA_SUPER_A13 =
            REGISTRAR.entity("saga_super_a13",
                    () -> EntityType.Builder.of(SagaMoviesEntity.SuperA13Entity::new, MobCategory.MONSTER)
                            .sized(1.0f, 2.6f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_super_a13").toString()));

    // Broly (Z)
    public static final ModHolder<EntityType<SagaMoviesEntity.ParagusEntity>> SAGA_PARAGUS =
            REGISTRAR.entity("saga_paragus",
                    () -> EntityType.Builder.of(SagaMoviesEntity.ParagusEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 2.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_paragus").toString()));
    public static final ModHolder<EntityType<SagaMoviesEntity.BrolyBaseEntity>> SAGA_BROLY_BASE =
            REGISTRAR.entity("saga_broly_base",
                    () -> EntityType.Builder.of(SagaMoviesEntity.BrolyBaseEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 2.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_broly_base").toString()));
    public static final ModHolder<EntityType<SagaMoviesEntity.BrolySSJRestringidoEntity>> SAGA_BROLY_SSJ_RESTRICTED =
            REGISTRAR.entity("saga_broly_ssj_restricted",
                    () -> EntityType.Builder.of(SagaMoviesEntity.BrolySSJRestringidoEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 2.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_broly_ssj_restricted").toString()));
    public static final ModHolder<EntityType<SagaMoviesEntity.BrolySSJEntity>> SAGA_BROLY_SSJ =
            REGISTRAR.entity("saga_broly_ssj",
                    () -> EntityType.Builder.of(SagaMoviesEntity.BrolySSJEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 2.1f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_broly_ssj").toString()));
    public static final ModHolder<EntityType<SagaMoviesEntity.BrolySSJLegendarioEntity>> SAGA_BROLY_LSSJ =
            REGISTRAR.entity("saga_broly_lssj",
                    () -> EntityType.Builder.of(SagaMoviesEntity.BrolySSJLegendarioEntity::new, MobCategory.MONSTER)
                            .sized(1.0f, 2.7f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_broly_lssj").toString()));

    // Bojack
    public static final ModHolder<EntityType<SagaMoviesEntity.ZangyaEntity>> SAGA_ZANGYA =
            REGISTRAR.entity("saga_zangya",
                    () -> EntityType.Builder.of(SagaMoviesEntity.ZangyaEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_zangya").toString()));
    public static final ModHolder<EntityType<SagaMoviesEntity.GokuaEntity>> SAGA_GOKUA =
            REGISTRAR.entity("saga_gokua",
                    () -> EntityType.Builder.of(SagaMoviesEntity.GokuaEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 2.2f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_gokua").toString()));
    public static final ModHolder<EntityType<SagaMoviesEntity.BidoEntity>> SAGA_BIDO =
            REGISTRAR.entity("saga_bido",
                    () -> EntityType.Builder.of(SagaMoviesEntity.BidoEntity::new, MobCategory.MONSTER)
                            .sized(0.8f, 2.3f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_bido").toString()));
    public static final ModHolder<EntityType<SagaMoviesEntity.BujinEntity>> SAGA_BUJIN =
            REGISTRAR.entity("saga_bujin",
                    () -> EntityType.Builder.of(SagaMoviesEntity.BujinEntity::new, MobCategory.MONSTER)
                            .sized(0.5f, 1.6f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_bujin").toString()));
    public static final ModHolder<EntityType<SagaMoviesEntity.BojackEntity>> SAGA_BOJACK =
            REGISTRAR.entity("saga_bojack",
                    () -> EntityType.Builder.of(SagaMoviesEntity.BojackEntity::new, MobCategory.MONSTER)
                            .sized(0.7f, 2.2f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_bojack").toString()));
    public static final ModHolder<EntityType<SagaMoviesEntity.BojackFullPowerEntity>> SAGA_BOJACK_FP =
            REGISTRAR.entity("saga_bojack_fp",
                    () -> EntityType.Builder.of(SagaMoviesEntity.BojackFullPowerEntity::new, MobCategory.MONSTER)
                            .sized(0.9f, 2.3f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_bojack_fp").toString()));

    // Bio-Broly
    public static final ModHolder<EntityType<SagaMoviesEntity.BioBrolyEntity>> SAGA_BIO_BROLY =
            REGISTRAR.entity("saga_bio_broly",
                    () -> EntityType.Builder.of(SagaMoviesEntity.BioBrolyEntity::new, MobCategory.MONSTER)
                            .sized(0.8f, 2.5f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_bio_broly").toString()));
    public static final ModHolder<EntityType<SagaMoviesEntity.BioBrolyGiganteEntity>> SAGA_BIO_BROLY_GIANT =
            REGISTRAR.entity("saga_bio_broly_giant",
                    () -> EntityType.Builder.of(SagaMoviesEntity.BioBrolyGiganteEntity::new, MobCategory.MONSTER)
                            .sized(4.5f, 12.0f)
                            .clientTrackingRange(32)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_bio_broly_giant").toString()));

    // Janemba & Paikuhan
    public static final ModHolder<EntityType<SagaMoviesEntity.PaikuhanEntity>> SAGA_PAIKUHAN =
            REGISTRAR.entity("saga_paikuhan",
                    () -> EntityType.Builder.of(SagaMoviesEntity.PaikuhanEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 2.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_paikuhan").toString()));
    public static final ModHolder<EntityType<SagaMoviesEntity.JanembaGordoEntity>> SAGA_JANEMBA_FAT =
            REGISTRAR.entity("saga_janemba_fat",
                    () -> EntityType.Builder.of(SagaMoviesEntity.JanembaGordoEntity::new, MobCategory.MONSTER)
                            .sized(7.5f, 12.0f)
                            .clientTrackingRange(32)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_janemba_fat").toString()));
    public static final ModHolder<EntityType<SagaMoviesEntity.SuperJanembaEntity>> SAGA_SUPER_JANEMBA =
            REGISTRAR.entity("saga_super_janemba",
                    () -> EntityType.Builder.of(SagaMoviesEntity.SuperJanembaEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 2.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_super_janemba").toString()));
    public static final ModHolder<EntityType<SagaMoviesEntity.GogetaSSJEntity>> SAGA_GOGETA_SSJ =
            REGISTRAR.entity("saga_gogeta_ssj",
                    () -> EntityType.Builder.of(SagaMoviesEntity.GogetaSSJEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_gogeta_ssj").toString()));

    // World bosses
    public static final ModHolder<EntityType<AllWorldBossesEntity.JanembaFat>> WORLDBOSS_JANEMBA_FAT =
            REGISTRAR.entity("worldboss_janemba_fat",
                    () -> EntityType.Builder.of(AllWorldBossesEntity.JanembaFat::new, MobCategory.MONSTER)
                            .sized(7.5f, 12.0f)
                            .clientTrackingRange(32)
                            .fireImmune()
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "worldboss_janemba_fat").toString()));
    public static final ModHolder<EntityType<AllWorldBossesEntity.SuperJanemba>> WORLDBOSS_SUPER_JANEMBA =
            REGISTRAR.entity("worldboss_super_janemba",
                    () -> EntityType.Builder.of(AllWorldBossesEntity.SuperJanemba::new, MobCategory.MONSTER)
                            .sized(0.6f, 2.0f)
                            .clientTrackingRange(16)
                            .fireImmune()
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "worldboss_super_janemba").toString()));
    public static final ModHolder<EntityType<AllWorldBossesEntity.MiniJanemba>> WORLDBOSS_MINI_JANEMBA =
            REGISTRAR.entity("worldboss_mini_janemba",
                    () -> EntityType.Builder.of(AllWorldBossesEntity.MiniJanemba::new, MobCategory.MONSTER)
                            .sized(0.7f, 1.5f)
                            .clientTrackingRange(10)
                            .fireImmune()
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "worldboss_mini_janemba").toString()));
    public static final ModHolder<EntityType<AllWorldBossesEntity.Turles>> WORLDBOSS_TURLES =
            REGISTRAR.entity("worldboss_turles",
                    () -> EntityType.Builder.of(AllWorldBossesEntity.Turles::new, MobCategory.MONSTER)
                            .sized(0.6f, 2.0f)
                            .clientTrackingRange(16)
                            .fireImmune()
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "worldboss_turles").toString()));
    public static final ModHolder<EntityType<AllWorldBossesEntity.MetalCoolerCore>> WORLDBOSS_METAL_COOLER_CORE =
            REGISTRAR.entity("worldboss_metal_cooler_core",
                    () -> EntityType.Builder.of(AllWorldBossesEntity.MetalCoolerCore::new, MobCategory.MONSTER)
                            .sized(4.5f, 12.0f)
                            .clientTrackingRange(32)
                            .fireImmune()
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "worldboss_metal_cooler_core").toString()));
    public static final ModHolder<EntityType<AllWorldBossesEntity.MetalCooler>> WORLDBOSS_METAL_COOLER =
            REGISTRAR.entity("worldboss_metal_cooler",
                    () -> EntityType.Builder.of(AllWorldBossesEntity.MetalCooler::new, MobCategory.MONSTER)
                            .sized(0.8f, 2.0f)
                            .clientTrackingRange(16)
                            .fireImmune()
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "worldboss_metal_cooler").toString()));
    public static final ModHolder<EntityType<AllWorldBossesEntity.MetalCoolerCopy>> WORLDBOSS_METAL_COOLER_COPY =
            REGISTRAR.entity("worldboss_metal_cooler_copy",
                    () -> EntityType.Builder.of(AllWorldBossesEntity.MetalCoolerCopy::new, MobCategory.MONSTER)
                            .sized(0.7f, 1.8f)
                            .clientTrackingRange(16)
                            .fireImmune()
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "worldboss_metal_cooler_copy").toString()));
    public static final ModHolder<EntityType<GeteStarEntities.Bind>> GETE_CABLE =
            REGISTRAR.entity("gete_cable",
                    () -> EntityType.Builder.<GeteStarEntities.Bind>of(GeteStarEntities.Bind::new, MobCategory.MISC)
                            .sized(1.0f, 0.5f)
                            .clientTrackingRange(16)
                            .fireImmune()
                            .noSave()
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "gete_cable").toString()));
    public static final ModHolder<EntityType<GeteStarEntities.Scrap>> GETE_SCRAP =
            REGISTRAR.entity("gete_scrap",
                    () -> EntityType.Builder.<GeteStarEntities.Scrap>of(GeteStarEntities.Scrap::new, MobCategory.MISC)
                            .sized(0.9f, 0.5f)
                            .clientTrackingRange(10)
                            .fireImmune()
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "gete_scrap").toString()));
    public static final ModHolder<EntityType<AllWorldBossesEntity.Tamagami3>> WORLDBOSS_TAMAGAMI_3 =
            REGISTRAR.entity("worldboss_tamagami_3",
                    () -> EntityType.Builder.<AllWorldBossesEntity.Tamagami3>of((type, level) -> new AllWorldBossesEntity.Tamagami3(type, level, false), MobCategory.MONSTER)
                            .sized(1.1f, 3.1f)
                            .clientTrackingRange(16)
                            .fireImmune()
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "worldboss_tamagami_3").toString()));
    public static final ModHolder<EntityType<AllWorldBossesEntity.Tamagami3>> WORLDBOSS_TAMAGAMI_3_POWERED =
            REGISTRAR.entity("worldboss_tamagami_3_powered",
                    () -> EntityType.Builder.<AllWorldBossesEntity.Tamagami3>of((type, level) -> new AllWorldBossesEntity.Tamagami3(type, level, true), MobCategory.MONSTER)
                            .sized(1.1f, 3.1f)
                            .clientTrackingRange(16)
                            .fireImmune()
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "worldboss_tamagami_3_powered").toString()));
    public static final ModHolder<EntityType<AllWorldBossesEntity.Tamagami2>> WORLDBOSS_TAMAGAMI_2 =
            REGISTRAR.entity("worldboss_tamagami_2",
                    () -> EntityType.Builder.<AllWorldBossesEntity.Tamagami2>of((type, level) -> new AllWorldBossesEntity.Tamagami2(type, level, false), MobCategory.MONSTER)
                            .sized(1.0f, 3.5f)
                            .clientTrackingRange(16)
                            .fireImmune()
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "worldboss_tamagami_2").toString()));
    public static final ModHolder<EntityType<AllWorldBossesEntity.Tamagami2>> WORLDBOSS_TAMAGAMI_2_POWERED =
            REGISTRAR.entity("worldboss_tamagami_2_powered",
                    () -> EntityType.Builder.<AllWorldBossesEntity.Tamagami2>of((type, level) -> new AllWorldBossesEntity.Tamagami2(type, level, true), MobCategory.MONSTER)
                            .sized(1.0f, 3.5f)
                            .clientTrackingRange(16)
                            .fireImmune()
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "worldboss_tamagami_2_powered").toString()));
    public static final ModHolder<EntityType<AllWorldBossesEntity.Tamagami1>> WORLDBOSS_TAMAGAMI_1 =
            REGISTRAR.entity("worldboss_tamagami_1",
                    () -> EntityType.Builder.<AllWorldBossesEntity.Tamagami1>of((type, level) -> new AllWorldBossesEntity.Tamagami1(type, level, false), MobCategory.MONSTER)
                            .sized(1.0f, 3.5f)
                            .clientTrackingRange(16)
                            .fireImmune()
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "worldboss_tamagami_1").toString()));
    public static final ModHolder<EntityType<AllWorldBossesEntity.Tamagami1>> WORLDBOSS_TAMAGAMI_1_POWERED =
            REGISTRAR.entity("worldboss_tamagami_1_powered",
                    () -> EntityType.Builder.<AllWorldBossesEntity.Tamagami1>of((type, level) -> new AllWorldBossesEntity.Tamagami1(type, level, true), MobCategory.MONSTER)
                            .sized(1.0f, 3.5f)
                            .clientTrackingRange(16)
                            .fireImmune()
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "worldboss_tamagami_1_powered").toString()));
    public static final ModHolder<EntityType<AllWorldBossesEntity.Gomah>> WORLDBOSS_GOMAH =
            REGISTRAR.entity("worldboss_gomah",
                    () -> EntityType.Builder.of(AllWorldBossesEntity.Gomah::new, MobCategory.MONSTER)
                            .sized(1.7f, 4.0f)
                            .clientTrackingRange(32)
                            .fireImmune()
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "worldboss_gomah").toString()));
    public static final ModHolder<EntityType<AllWorldBossesEntity.TamagamiHammer>> THROWN_TAMAGAMI_HAMMER =
            REGISTRAR.entity("thrown_tamagami_hammer",
                    () -> EntityType.Builder.<AllWorldBossesEntity.TamagamiHammer>of(AllWorldBossesEntity.TamagamiHammer::new, MobCategory.MISC)
                            .sized(1.0f, 1.0f)
                            .clientTrackingRange(8)
                            .updateInterval(1)
                            .fireImmune()
                            .noSave()
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "thrown_tamagami_hammer").toString()));
    public static final ModHolder<EntityType<AllWorldBossesEntity.TamagamiPillar>> TAMAGAMI_PILLAR =
            REGISTRAR.entity("tamagami_pillar",
                    () -> EntityType.Builder.<AllWorldBossesEntity.TamagamiPillar>of(AllWorldBossesEntity.TamagamiPillar::new, MobCategory.MISC)
                            .sized(1.0f, 1.0f)
                            .clientTrackingRange(10)
                            .updateInterval(20)
                            .fireImmune()
                            .noSave()
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "tamagami_pillar").toString()));

    // Hirudegarn
    public static final ModHolder<EntityType<SagaMoviesEntity.HirudegarnEntity>> SAGA_HIRUDEGARN =
            REGISTRAR.entity("saga_hirudegarn",
                    () -> EntityType.Builder.of(SagaMoviesEntity.HirudegarnEntity::new, MobCategory.MONSTER)
                            .sized(7.5f, 12.0f)
                            .clientTrackingRange(32)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_hirudegarn").toString()));
    public static final ModHolder<EntityType<SagaMoviesEntity.HirudegarnEntity>> SAGA_HIRUDEGARN_INCOMPLETE_1 =
            REGISTRAR.entity("saga_hirudegarn_incomplete1",
                    () -> EntityType.Builder.of(SagaMoviesEntity.HirudegarnEntity::new, MobCategory.MONSTER)
                            .sized(7.5f, 12.0f)
                            .clientTrackingRange(32)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_hirudegarn_incomplete1").toString()));
    public static final ModHolder<EntityType<SagaMoviesEntity.HirudegarnEntity>> SAGA_HIRUDEGARN_INCOMPLETE_2 =
            REGISTRAR.entity("saga_hirudegarn_incomplete2",
                    () -> EntityType.Builder.of(SagaMoviesEntity.HirudegarnEntity::new, MobCategory.MONSTER)
                            .sized(7.5f, 12.0f)
                            .clientTrackingRange(32)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_hirudegarn_incomplete2").toString()));
    public static final ModHolder<EntityType<SagaMoviesEntity.SuperHirudegarnEntity>> SAGA_SUPER_HIRUDEGARN =
            REGISTRAR.entity("saga_super_hirudegarn",
                    () -> EntityType.Builder.of(SagaMoviesEntity.SuperHirudegarnEntity::new, MobCategory.MONSTER)
                            .sized(7.5f, 12.0f)
                            .clientTrackingRange(32)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_super_hirudegarn").toString()));

    /* SAGA GT */

    // Uub
    public static final ModHolder<EntityType<SagaGTEntity.UubEntity>> SAGA_UUB =
            REGISTRAR.entity("saga_uub",
                    () -> EntityType.Builder.of(SagaGTEntity.UubEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_uub").toString()));
    public static final ModHolder<EntityType<SagaGTEntity.MajuubEntity>> SAGA_MAJUUB =
            REGISTRAR.entity("saga_majuub",
                    () -> EntityType.Builder.of(SagaGTEntity.MajuubEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_majuub").toString()));

    // Goku GT
    public static final ModHolder<EntityType<SagaGTEntity.GokuGTBaseEntity>> SAGA_GOKU_GT =
            REGISTRAR.entity("saga_goku_gt",
                    () -> EntityType.Builder.of(SagaGTEntity.GokuGTBaseEntity::new, MobCategory.MONSTER)
                            .sized(0.5f, 1.3f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_goku_gt").toString()));
    public static final ModHolder<EntityType<SagaGTEntity.GokuGTSSJEntity>> SAGA_GOKU_GT_SSJ =
            REGISTRAR.entity("saga_goku_gt_ssj",
                    () -> EntityType.Builder.of(SagaGTEntity.GokuGTSSJEntity::new, MobCategory.MONSTER)
                            .sized(0.5f, 1.3f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_goku_gt_ssj").toString()));
    public static final ModHolder<EntityType<SagaGTEntity.GokuGTSSJ3Entity>> SAGA_GOKU_GT_SSJ3 =
            REGISTRAR.entity("saga_goku_gt_ssj3",
                    () -> EntityType.Builder.of(SagaGTEntity.GokuGTSSJ3Entity::new, MobCategory.MONSTER)
                            .sized(0.5f, 1.3f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_goku_gt_ssj3").toString()));
    public static final ModHolder<EntityType<SagaGTEntity.GokuGTSSJ4Entity>> SAGA_GOKU_GT_SSJ4 =
            REGISTRAR.entity("saga_goku_gt_ssj4",
                    () -> EntityType.Builder.of(SagaGTEntity.GokuGTSSJ4Entity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_goku_gt_ssj4").toString()));

    // Vegeta GT
    public static final ModHolder<EntityType<SagaGTEntity.VegetaGTBaseEntity>> SAGA_VEGETA_GT =
            REGISTRAR.entity("saga_vegeta_gt",
                    () -> EntityType.Builder.of(SagaGTEntity.VegetaGTBaseEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_vegeta_gt").toString()));
    public static final ModHolder<EntityType<SagaGTEntity.VegetaGTSSJEntity>> SAGA_VEGETA_GT_SSJ =
            REGISTRAR.entity("saga_vegeta_gt_ssj",
                    () -> EntityType.Builder.of(SagaGTEntity.VegetaGTSSJEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_vegeta_gt_ssj").toString()));
    public static final ModHolder<EntityType<SagaGTEntity.VegetaGTSSJ2Entity>> SAGA_VEGETA_GT_SSJ2 =
            REGISTRAR.entity("saga_vegeta_gt_ssj2",
                    () -> EntityType.Builder.of(SagaGTEntity.VegetaGTSSJ2Entity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_vegeta_gt_ssj2").toString()));
    public static final ModHolder<EntityType<SagaGTEntity.VegetaGTSSJ4Entity>> SAGA_VEGETA_GT_SSJ4 =
            REGISTRAR.entity("saga_vegeta_gt_ssj4",
                    () -> EntityType.Builder.of(SagaGTEntity.VegetaGTSSJ4Entity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_vegeta_gt_ssj4").toString()));

    // Gohan / Goten / Trunks GT
    public static final ModHolder<EntityType<SagaGTEntity.GohanGTBaseEntity>> SAGA_GOHAN_GT =
            REGISTRAR.entity("saga_gohan_gt",
                    () -> EntityType.Builder.of(SagaGTEntity.GohanGTBaseEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_gohan_gt").toString()));
    public static final ModHolder<EntityType<SagaGTEntity.GohanGTSSJEntity>> SAGA_GOHAN_GT_SSJ =
            REGISTRAR.entity("saga_gohan_gt_ssj",
                    () -> EntityType.Builder.of(SagaGTEntity.GohanGTSSJEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_gohan_gt_ssj").toString()));
    public static final ModHolder<EntityType<SagaGTEntity.GohanGTBabyEntity>> SAGA_GOHAN_GT_BABY =
            REGISTRAR.entity("saga_gohan_gt_baby",
                    () -> EntityType.Builder.of(SagaGTEntity.GohanGTBabyEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_gohan_gt_baby").toString()));
    public static final ModHolder<EntityType<SagaGTEntity.GotenGTBaseEntity>> SAGA_GOTEN_GT =
            REGISTRAR.entity("saga_goten_gt",
                    () -> EntityType.Builder.of(SagaGTEntity.GotenGTBaseEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_goten_gt").toString()));
    public static final ModHolder<EntityType<SagaGTEntity.GotenGTSSJEntity>> SAGA_GOTEN_GT_SSJ =
            REGISTRAR.entity("saga_goten_gt_ssj",
                    () -> EntityType.Builder.of(SagaGTEntity.GotenGTSSJEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_goten_gt_ssj").toString()));
    public static final ModHolder<EntityType<SagaGTEntity.GotenGTBabyEntity>> SAGA_GOTEN_GT_BABY =
            REGISTRAR.entity("saga_goten_gt_baby",
                    () -> EntityType.Builder.of(SagaGTEntity.GotenGTBabyEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_goten_gt_baby").toString()));
    public static final ModHolder<EntityType<SagaGTEntity.TrunksGTBaseEntity>> SAGA_TRUNKS_GT =
            REGISTRAR.entity("saga_trunks_gt",
                    () -> EntityType.Builder.of(SagaGTEntity.TrunksGTBaseEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_trunks_gt").toString()));
    public static final ModHolder<EntityType<SagaGTEntity.TrunksGTSSJEntity>> SAGA_TRUNKS_GT_SSJ =
            REGISTRAR.entity("saga_trunks_gt_ssj",
                    () -> EntityType.Builder.of(SagaGTEntity.TrunksGTSSJEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_trunks_gt_ssj").toString()));
    public static final ModHolder<EntityType<SagaGTEntity.TrunksGTBabyEntity>> SAGA_TRUNKS_GT_BABY =
            REGISTRAR.entity("saga_trunks_gt_baby",
                    () -> EntityType.Builder.of(SagaGTEntity.TrunksGTBabyEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_trunks_gt_baby").toString()));

    // Pan, Gogeta, Android 18
    public static final ModHolder<EntityType<SagaGTEntity.PanEntity>> SAGA_PAN =
            REGISTRAR.entity("saga_pan",
                    () -> EntityType.Builder.of(SagaGTEntity.PanEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.7f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_pan").toString()));
    public static final ModHolder<EntityType<SagaGTEntity.GogetaSSJ4Entity>> SAGA_GOGETA_SSJ4 =
            REGISTRAR.entity("saga_gogeta_ssj4",
                    () -> EntityType.Builder.of(SagaGTEntity.GogetaSSJ4Entity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_gogeta_ssj4").toString()));
    public static final ModHolder<EntityType<SagaGTEntity.A18GTEntity>> SAGA_A18_GT =
            REGISTRAR.entity("saga_a18_gt",
                    () -> EntityType.Builder.of(SagaGTEntity.A18GTEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_a18_gt").toString()));

    /* SAGA DAIMA */

    // Goku Daima
    public static final ModHolder<EntityType<SagaDaimaEntity.GokuDaimaBaseEntity>> SAGA_GOKU_DAIMA =
            REGISTRAR.entity("saga_goku_daima",
                    () -> EntityType.Builder.of(SagaDaimaEntity.GokuDaimaBaseEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_goku_daima").toString()));
    public static final ModHolder<EntityType<SagaDaimaEntity.GokuDaimaSSJEntity>> SAGA_GOKU_DAIMA_SSJ =
            REGISTRAR.entity("saga_goku_daima_ssj",
                    () -> EntityType.Builder.of(SagaDaimaEntity.GokuDaimaSSJEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_goku_daima_ssj").toString()));
    public static final ModHolder<EntityType<SagaDaimaEntity.GokuDaimaSSJ2Entity>> SAGA_GOKU_DAIMA_SSJ2 =
            REGISTRAR.entity("saga_goku_daima_ssj2",
                    () -> EntityType.Builder.of(SagaDaimaEntity.GokuDaimaSSJ2Entity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_goku_daima_ssj2").toString()));
    public static final ModHolder<EntityType<SagaDaimaEntity.GokuDaimaSSJ3Entity>> SAGA_GOKU_DAIMA_SSJ3 =
            REGISTRAR.entity("saga_goku_daima_ssj3",
                    () -> EntityType.Builder.of(SagaDaimaEntity.GokuDaimaSSJ3Entity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_goku_daima_ssj3").toString()));
    public static final ModHolder<EntityType<SagaDaimaEntity.GokuDaimaSSJ4Entity>> SAGA_GOKU_DAIMA_SSJ4 =
            REGISTRAR.entity("saga_goku_daima_ssj4",
                    () -> EntityType.Builder.of(SagaDaimaEntity.GokuDaimaSSJ4Entity::new, MobCategory.MONSTER)
                            .sized(0.7f, 2.15f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_goku_daima_ssj4").toString()));

    // Goku Mini
    public static final ModHolder<EntityType<SagaDaimaEntity.GokuMiniBaseEntity>> SAGA_GOKU_MINI =
            REGISTRAR.entity("saga_goku_mini",
                    () -> EntityType.Builder.of(SagaDaimaEntity.GokuMiniBaseEntity::new, MobCategory.MONSTER)
                            .sized(0.5f, 1.3f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_goku_mini").toString()));
    public static final ModHolder<EntityType<SagaDaimaEntity.GokuMiniSSJEntity>> SAGA_GOKU_MINI_SSJ =
            REGISTRAR.entity("saga_goku_mini_ssj",
                    () -> EntityType.Builder.of(SagaDaimaEntity.GokuMiniSSJEntity::new, MobCategory.MONSTER)
                            .sized(0.5f, 1.3f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_goku_mini_ssj").toString()));
    public static final ModHolder<EntityType<SagaDaimaEntity.GokuMiniSSJ2Entity>> SAGA_GOKU_MINI_SSJ2 =
            REGISTRAR.entity("saga_goku_mini_ssj2",
                    () -> EntityType.Builder.of(SagaDaimaEntity.GokuMiniSSJ2Entity::new, MobCategory.MONSTER)
                            .sized(0.5f, 1.3f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_goku_mini_ssj2").toString()));
    public static final ModHolder<EntityType<SagaDaimaEntity.GokuMiniSSJ3Entity>> SAGA_GOKU_MINI_SSJ3 =
            REGISTRAR.entity("saga_goku_mini_ssj3",
                    () -> EntityType.Builder.of(SagaDaimaEntity.GokuMiniSSJ3Entity::new, MobCategory.MONSTER)
                            .sized(0.5f, 1.3f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_goku_mini_ssj3").toString()));
    public static final ModHolder<EntityType<SagaDaimaEntity.GokuMiniSSJ4Entity>> SAGA_GOKU_MINI_SSJ4 =
            REGISTRAR.entity("saga_goku_mini_ssj4",
                    () -> EntityType.Builder.of(SagaDaimaEntity.GokuMiniSSJ4Entity::new, MobCategory.MONSTER)
                            .sized(0.5f, 1.3f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_goku_mini_ssj4").toString()));

    // Vegeta Daima
    public static final ModHolder<EntityType<SagaDaimaEntity.VegetaDaimaBaseEntity>> SAGA_VEGETA_DAIMA =
            REGISTRAR.entity("saga_vegeta_daima",
                    () -> EntityType.Builder.of(SagaDaimaEntity.VegetaDaimaBaseEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_vegeta_daima").toString()));
    public static final ModHolder<EntityType<SagaDaimaEntity.VegetaDaimaSSJEntity>> SAGA_VEGETA_DAIMA_SSJ =
            REGISTRAR.entity("saga_vegeta_daima_ssj",
                    () -> EntityType.Builder.of(SagaDaimaEntity.VegetaDaimaSSJEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_vegeta_daima_ssj").toString()));
    public static final ModHolder<EntityType<SagaDaimaEntity.VegetaDaimaSSJ2Entity>> SAGA_VEGETA_DAIMA_SSJ2 =
            REGISTRAR.entity("saga_vegeta_daima_ssj2",
                    () -> EntityType.Builder.of(SagaDaimaEntity.VegetaDaimaSSJ2Entity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_vegeta_daima_ssj2").toString()));
    public static final ModHolder<EntityType<SagaDaimaEntity.VegetaDaimaSSJ3Entity>> SAGA_VEGETA_DAIMA_SSJ3 =
            REGISTRAR.entity("saga_vegeta_daima_ssj3",
                    () -> EntityType.Builder.of(SagaDaimaEntity.VegetaDaimaSSJ3Entity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_vegeta_daima_ssj3").toString()));

    // Vegeta Mini
    public static final ModHolder<EntityType<SagaDaimaEntity.VegetaMiniBaseEntity>> SAGA_VEGETA_MINI =
            REGISTRAR.entity("saga_vegeta_mini",
                    () -> EntityType.Builder.of(SagaDaimaEntity.VegetaMiniBaseEntity::new, MobCategory.MONSTER)
                            .sized(0.5f, 1.3f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_vegeta_mini").toString()));
    public static final ModHolder<EntityType<SagaDaimaEntity.VegetaMiniSSJEntity>> SAGA_VEGETA_MINI_SSJ =
            REGISTRAR.entity("saga_vegeta_mini_ssj",
                    () -> EntityType.Builder.of(SagaDaimaEntity.VegetaMiniSSJEntity::new, MobCategory.MONSTER)
                            .sized(0.5f, 1.3f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_vegeta_mini_ssj").toString()));
    public static final ModHolder<EntityType<SagaDaimaEntity.VegetaMiniSSJ2Entity>> SAGA_VEGETA_MINI_SSJ2 =
            REGISTRAR.entity("saga_vegeta_mini_ssj2",
                    () -> EntityType.Builder.of(SagaDaimaEntity.VegetaMiniSSJ2Entity::new, MobCategory.MONSTER)
                            .sized(0.5f, 1.3f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_vegeta_mini_ssj2").toString()));
    public static final ModHolder<EntityType<SagaDaimaEntity.VegetaMiniSSJ3Entity>> SAGA_VEGETA_MINI_SSJ3 =
            REGISTRAR.entity("saga_vegeta_mini_ssj3",
                    () -> EntityType.Builder.of(SagaDaimaEntity.VegetaMiniSSJ3Entity::new, MobCategory.MONSTER)
                            .sized(0.5f, 1.3f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_vegeta_mini_ssj3").toString()));

    // Glorio
    public static final ModHolder<EntityType<SagaDaimaEntity.GlorioEntity>> SAGA_GLORIO =
            REGISTRAR.entity("saga_glorio",
                    () -> EntityType.Builder.of(SagaDaimaEntity.GlorioEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_glorio").toString()));

    // Gomah
    public static final ModHolder<EntityType<SagaDaimaEntity.GomahMiniEntity>> SAGA_GOMAH_MINI =
            REGISTRAR.entity("saga_gomah_mini",
                    () -> EntityType.Builder.of(SagaDaimaEntity.GomahMiniEntity::new, MobCategory.MONSTER)
                            .sized(0.5f, 1.3f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_gomah_mini").toString()));
    public static final ModHolder<EntityType<SagaDaimaEntity.GomahThirdEyeEntity>> SAGA_GOMAH_THIRD_EYE =
            REGISTRAR.entity("saga_gomah_third_eye",
                    () -> EntityType.Builder.of(SagaDaimaEntity.GomahThirdEyeEntity::new, MobCategory.MONSTER)
                            .sized(4.1f, 11.0f)
                            .clientTrackingRange(32)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_gomah_third_eye").toString()));
    public static final ModHolder<EntityType<SagaDaimaEntity.GomahSoldierEntity>> SAGA_GOMAH_SOLDIER_1 =
            REGISTRAR.entity("saga_gomah_soldier_1",
                    () -> EntityType.Builder.of(SagaDaimaEntity.GomahSoldierEntity::new, MobCategory.MONSTER)
                            .sized(0.7f, 2.1f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_gomah_soldier_1").toString()));
    public static final ModHolder<EntityType<SagaDaimaEntity.GomahSoldierEntity>> SAGA_GOMAH_SOLDIER_2 =
            REGISTRAR.entity("saga_gomah_soldier_2",
                    () -> EntityType.Builder.of(SagaDaimaEntity.GomahSoldierEntity::new, MobCategory.MONSTER)
                            .sized(0.7f, 2.1f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_gomah_soldier_2").toString()));

    // Majin Duu / Kuu
    public static final ModHolder<EntityType<SagaDaimaEntity.MajinDuuEntity>> SAGA_MAJIN_DUU =
            REGISTRAR.entity("saga_majin_duu",
                    () -> EntityType.Builder.of(SagaDaimaEntity.MajinDuuEntity::new, MobCategory.MONSTER)
                            .sized(0.7f, 1.5f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_majin_duu").toString()));
    public static final ModHolder<EntityType<SagaDaimaEntity.MajinKuuEntity>> SAGA_MAJIN_KUU =
            REGISTRAR.entity("saga_majin_kuu",
                    () -> EntityType.Builder.of(SagaDaimaEntity.MajinKuuEntity::new, MobCategory.MONSTER)
                            .sized(0.8f, 2.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_majin_kuu").toString()));

    // Tamagami
    public static final ModHolder<EntityType<SagaDaimaEntity.Tamagami1Entity>> SAGA_TAMAGAMI_1 =
            REGISTRAR.entity("saga_tamagami_1",
                    () -> EntityType.Builder.of(SagaDaimaEntity.Tamagami1Entity::new, MobCategory.MONSTER)
                            .sized(1.0f, 3.5f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_tamagami_1").toString()));
    public static final ModHolder<EntityType<SagaDaimaEntity.Tamagami1PoweredEntity>> SAGA_TAMAGAMI_1_POWERED =
            REGISTRAR.entity("saga_tamagami_1_powered",
                    () -> EntityType.Builder.of(SagaDaimaEntity.Tamagami1PoweredEntity::new, MobCategory.MONSTER)
                            .sized(1.0f, 3.5f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_tamagami_1_powered").toString()));
    public static final ModHolder<EntityType<SagaDaimaEntity.Tamagami2Entity>> SAGA_TAMAGAMI_2 =
            REGISTRAR.entity("saga_tamagami_2",
                    () -> EntityType.Builder.of(SagaDaimaEntity.Tamagami2Entity::new, MobCategory.MONSTER)
                            .sized(1.0f, 3.5f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_tamagami_2").toString()));
    public static final ModHolder<EntityType<SagaDaimaEntity.Tamagami2PoweredEntity>> SAGA_TAMAGAMI_2_POWERED =
            REGISTRAR.entity("saga_tamagami_2_powered",
                    () -> EntityType.Builder.of(SagaDaimaEntity.Tamagami2PoweredEntity::new, MobCategory.MONSTER)
                            .sized(1.0f, 3.5f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_tamagami_2_powered").toString()));
    public static final ModHolder<EntityType<SagaDaimaEntity.Tamagami3Entity>> SAGA_TAMAGAMI_3 =
            REGISTRAR.entity("saga_tamagami_3",
                    () -> EntityType.Builder.of(SagaDaimaEntity.Tamagami3Entity::new, MobCategory.MONSTER)
                            .sized(1.1f, 3.1f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_tamagami_3").toString()));
    public static final ModHolder<EntityType<SagaDaimaEntity.Tamagami3PoweredEntity>> SAGA_TAMAGAMI_3_POWERED =
            REGISTRAR.entity("saga_tamagami_3_powered",
                    () -> EntityType.Builder.of(SagaDaimaEntity.Tamagami3PoweredEntity::new, MobCategory.MONSTER)
                            .sized(1.1f, 3.1f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_tamagami_3_powered").toString()));

    // Black Star Dragon Balls
    public static final ModHolder<EntityType<SagaGTVillainsEntity.LedgicEntity>> SAGA_LEDGIC =
            REGISTRAR.entity("saga_ledgic",
                    () -> EntityType.Builder.of(SagaGTVillainsEntity.LedgicEntity::new, MobCategory.MONSTER)
                            .sized(0.7f, 2.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_ledgic").toString()));
    public static final ModHolder<EntityType<SagaGTVillainsEntity.ParaParaEntity>> SAGA_BON_PARA =
            REGISTRAR.entity("saga_bon_para",
                    () -> EntityType.Builder.of(SagaGTVillainsEntity.ParaParaEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_bon_para").toString()));
    public static final ModHolder<EntityType<SagaGTVillainsEntity.ParaParaEntity>> SAGA_DON_PARA =
            REGISTRAR.entity("saga_don_para",
                    () -> EntityType.Builder.of(SagaGTVillainsEntity.ParaParaEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_don_para").toString()));
    public static final ModHolder<EntityType<SagaGTVillainsEntity.ParaParaEntity>> SAGA_SON_PARA =
            REGISTRAR.entity("saga_son_para",
                    () -> EntityType.Builder.of(SagaGTVillainsEntity.ParaParaEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_son_para").toString()));
    public static final ModHolder<EntityType<SagaGTVillainsEntity.LuudEntity>> SAGA_LUUD =
            REGISTRAR.entity("saga_luud",
                    () -> EntityType.Builder.of(SagaGTVillainsEntity.LuudEntity::new, MobCategory.MONSTER)
                            .sized(5.0f, 10.0f)
                            .clientTrackingRange(32)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_luud").toString()));
    public static final ModHolder<EntityType<SagaGTVillainsEntity.RilldoEntity>> SAGA_RILLDO =
            REGISTRAR.entity("saga_rilldo",
                    () -> EntityType.Builder.of(SagaGTVillainsEntity.RilldoEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_rilldo").toString()));
    public static final ModHolder<EntityType<SagaGTVillainsEntity.MetalRilldoEntity>> SAGA_METAL_RILLDO =
            REGISTRAR.entity("saga_metal_rilldo",
                    () -> EntityType.Builder.of(SagaGTVillainsEntity.MetalRilldoEntity::new, MobCategory.MONSTER)
                            .sized(0.7f, 2.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_metal_rilldo").toString()));
    public static final ModHolder<EntityType<SagaGTVillainsEntity.HyperRilldoEntity>> SAGA_HYPER_RILLDO =
            REGISTRAR.entity("saga_hyper_rilldo",
                    () -> EntityType.Builder.of(SagaGTVillainsEntity.HyperRilldoEntity::new, MobCategory.MONSTER)
                            .sized(1.2f, 3.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_hyper_rilldo").toString()));

    // Baby
    public static final ModHolder<EntityType<SagaGTVillainsEntity.BabyVegetaEntity>> SAGA_BABY_VEGETA =
            REGISTRAR.entity("saga_baby_vegeta",
                    () -> EntityType.Builder.of(SagaGTVillainsEntity.BabyVegetaEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_baby_vegeta").toString()));
    public static final ModHolder<EntityType<SagaGTVillainsEntity.SuperBabyVegetaEntity>> SAGA_SUPER_BABY_VEGETA =
            REGISTRAR.entity("saga_super_baby_vegeta",
                    () -> EntityType.Builder.of(SagaGTVillainsEntity.SuperBabyVegetaEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_super_baby_vegeta").toString()));
    public static final ModHolder<EntityType<SagaGTVillainsEntity.SuperBabyVegeta2Entity>> SAGA_SUPER_BABY_VEGETA2 =
            REGISTRAR.entity("saga_super_baby_vegeta2",
                    () -> EntityType.Builder.of(SagaGTVillainsEntity.SuperBabyVegeta2Entity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_super_baby_vegeta2").toString()));
    public static final ModHolder<EntityType<SagaGTVillainsEntity.BabyGoldenOzaruEntity>> SAGA_BABY_GOLDEN_OZARU =
            REGISTRAR.entity("saga_baby_golden_ozaru",
                    () -> EntityType.Builder.of(SagaGTVillainsEntity.BabyGoldenOzaruEntity::new, MobCategory.MONSTER)
                            .sized(6.5f, 10.0f)
                            .clientTrackingRange(32)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_baby_golden_ozaru").toString()));
    public static final ModHolder<EntityType<SagaGTVillainsEntity.BabyEntity>> SAGA_BABY =
            REGISTRAR.entity("saga_baby",
                    () -> EntityType.Builder.of(SagaGTVillainsEntity.BabyEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_baby").toString()));

    // Super 17
    public static final ModHolder<EntityType<SagaGTVillainsEntity.Super17Entity>> SAGA_SUPER_17 =
            REGISTRAR.entity("saga_super_17",
                    () -> EntityType.Builder.of(SagaGTVillainsEntity.Super17Entity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.9f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_super_17").toString()));

    // Shadow Dragons
    public static final ModHolder<EntityType<SagaGTVillainsEntity.LiangXingLongEntity>> SAGA_LIANG_XING_LONG =
            REGISTRAR.entity("saga_liang_xing_long",
                    () -> EntityType.Builder.of(SagaGTVillainsEntity.LiangXingLongEntity::new, MobCategory.MONSTER)
                            .sized(1.6f, 4.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_liang_xing_long").toString()));
    public static final ModHolder<EntityType<SagaGTVillainsEntity.WuXingLongEntity>> SAGA_WU_XING_LONG =
            REGISTRAR.entity("saga_wu_xing_long",
                    () -> EntityType.Builder.of(SagaGTVillainsEntity.WuXingLongEntity::new, MobCategory.MONSTER)
                            .sized(0.8f, 2.4f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_wu_xing_long").toString()));
    public static final ModHolder<EntityType<SagaGTVillainsEntity.WuXingLongTransformedEntity>> SAGA_WU_XING_LONG_TRANSFORMED =
            REGISTRAR.entity("saga_wu_xing_long_transformed",
                    () -> EntityType.Builder.of(SagaGTVillainsEntity.WuXingLongTransformedEntity::new, MobCategory.MONSTER)
                            .sized(4.4f, 6.0f)
                            .clientTrackingRange(10)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_wu_xing_long_transformed").toString()));
    public static final ModHolder<EntityType<SagaGTVillainsEntity.LiuXingLongEntity>> SAGA_LIU_XING_LONG =
            REGISTRAR.entity("saga_liu_xing_long",
                    () -> EntityType.Builder.of(SagaGTVillainsEntity.LiuXingLongEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_liu_xing_long").toString()));
    public static final ModHolder<EntityType<SagaGTVillainsEntity.LiuXingLongTransformedEntity>> SAGA_LIU_XING_LONG_TRANSFORMED =
            REGISTRAR.entity("saga_liu_xing_long_transformed",
                    () -> EntityType.Builder.of(SagaGTVillainsEntity.LiuXingLongTransformedEntity::new, MobCategory.MONSTER)
                            .sized(1.2f, 3.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_liu_xing_long_transformed").toString()));
    public static final ModHolder<EntityType<SagaGTVillainsEntity.QiXingLongEntity>> SAGA_QI_XING_LONG =
            REGISTRAR.entity("saga_qi_xing_long",
                    () -> EntityType.Builder.of(SagaGTVillainsEntity.QiXingLongEntity::new, MobCategory.MONSTER)
                            .sized(5.0f, 6.0f)
                            .clientTrackingRange(10)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_qi_xing_long").toString()));
    public static final ModHolder<EntityType<SagaGTVillainsEntity.QiXingLongTransformedEntity>> SAGA_QI_XING_LONG_TRANSFORMED =
            REGISTRAR.entity("saga_qi_xing_long_transformed",
                    () -> EntityType.Builder.of(SagaGTVillainsEntity.QiXingLongTransformedEntity::new, MobCategory.MONSTER)
                            .sized(6.5f, 8.0f)
                            .clientTrackingRange(32)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_qi_xing_long_transformed").toString()));
    public static final ModHolder<EntityType<SagaGTVillainsEntity.NeoShenronEntity>> SAGA_NEO_SHENRON =
            REGISTRAR.entity("saga_neo_shenron",
                    () -> EntityType.Builder.of(SagaGTVillainsEntity.NeoShenronEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.9f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_neo_shenron").toString()));
    public static final ModHolder<EntityType<SagaGTVillainsEntity.NeoShenronTransformedEntity>> SAGA_NEO_SHENRON_TRANSFORMED =
            REGISTRAR.entity("saga_neo_shenron_transformed",
                    () -> EntityType.Builder.of(SagaGTVillainsEntity.NeoShenronTransformedEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.9f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_neo_shenron_transformed").toString()));
    public static final ModHolder<EntityType<SagaGTVillainsEntity.EisShenronEntity>> SAGA_EIS_SHENRON =
            REGISTRAR.entity("saga_eis_shenron",
                    () -> EntityType.Builder.of(SagaGTVillainsEntity.EisShenronEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.9f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_eis_shenron").toString()));
    public static final ModHolder<EntityType<SagaGTVillainsEntity.SynShenronEntity>> SAGA_SYN_SHENRON =
            REGISTRAR.entity("saga_syn_shenron",
                    () -> EntityType.Builder.of(SagaGTVillainsEntity.SynShenronEntity::new, MobCategory.MONSTER)
                            .sized(0.9f, 2.4f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_syn_shenron").toString()));
    public static final ModHolder<EntityType<SagaGTVillainsEntity.OmegaShenronEntity>> SAGA_OMEGA_SHENRON =
            REGISTRAR.entity("saga_omega_shenron",
                    () -> EntityType.Builder.of(SagaGTVillainsEntity.OmegaShenronEntity::new, MobCategory.MONSTER)
                            .sized(2.8f, 6.2f)
                            .clientTrackingRange(10)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_omega_shenron").toString()));

    public static final ModHolder<EntityType<ShadowDummyEntity>> SHADOW_DUMMY =
            REGISTRAR.entity("shadow_dummy",
                    () -> EntityType.Builder.of(ShadowDummyEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "shadow_dummy").toString()));

    public static final ModHolder<EntityType<SagaOgreEntity>> SAGA_OGRE_RED =
            REGISTRAR.entity("saga_ogre_red",
                    () -> EntityType.Builder.of(SagaOgreEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.95f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_ogre_red").toString()));
    public static final ModHolder<EntityType<SagaOgreEntity>> SAGA_OGRE_BLUE =
            REGISTRAR.entity("saga_ogre_blue",
                    () -> EntityType.Builder.of(SagaOgreEntity::new, MobCategory.MONSTER)
                            .sized(0.6f, 1.95f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "saga_ogre_blue").toString()));
    public static final ModHolder<EntityType<MiniJanembaStampedeEntity>> MINI_JANEMBA_STAMPEDE =
            REGISTRAR.entity("mini_janemba_stampede",
                    () -> EntityType.Builder.of(MiniJanembaStampedeEntity::new, MobCategory.MONSTER)
                            .sized(0.45f, 0.95f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "mini_janemba_stampede").toString()));

    public static final ModHolder<EntityType<KiBlastEntity>> KI_BLAST = REGISTRAR.entity("ki_blast",
            () -> EntityType.Builder.<KiBlastEntity>of(KiBlastEntity::new, MobCategory.MISC)
                    .sized(0.8F, 0.8F)
                    .clientTrackingRange(128)
                    .updateInterval(1)
                    .fireImmune()
                    .build("ki_blast"));
    public static final ModHolder<EntityType<SPBlueHurricaneEntity>> SP_BLUE_HURRICANE = REGISTRAR.entity("sp_blue_hurricane",
            () -> EntityType.Builder.<SPBlueHurricaneEntity>of(SPBlueHurricaneEntity::new, MobCategory.MISC)
                    .sized(0.8F, 0.8F)
                    .clientTrackingRange(4)
                    .updateInterval(10)
                    .fireImmune()
                    .build("sp_blue_hurricane"));
    public static final ModHolder<EntityType<KiLaserEntity>> KI_LASER = REGISTRAR.entity("ki_laser",
            () -> EntityType.Builder.<KiLaserEntity>of(KiLaserEntity::new, MobCategory.MISC)
                    .sized(0.5F, 0.5F)
                    .clientTrackingRange(128)
                    .updateInterval(1)
                    .fireImmune()
                    .build("ki_laser")
    );
    public static final ModHolder<EntityType<KiWaveEntity>> KI_WAVE = REGISTRAR.entity("ki_wave",
            () -> EntityType.Builder.<KiWaveEntity>of(KiWaveEntity::new, MobCategory.MISC)
                    .sized(2.5F, 2.5F)
                    .clientTrackingRange(64)
                    .updateInterval(1)
                    .fireImmune()
                    .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "ki_wave").toString())
    );
    public static final ModHolder<EntityType<KiDiskEntity>> KI_DISC = REGISTRAR.entity("ki_disc",
            () -> EntityType.Builder.<KiDiskEntity>of(KiDiskEntity::new, MobCategory.MISC)
                    .sized(1.0F, 0.1F)
                    .clientTrackingRange(64)
                    .updateInterval(1)
                    .fireImmune()
                    .build("ki_disc")
    );
    public static final ModHolder<EntityType<KillDriverEntity>> KILL_DRIVER = REGISTRAR.entity("kill_driver",
            () -> EntityType.Builder.<KillDriverEntity>of(KillDriverEntity::new, MobCategory.MISC)
                    .sized(0.5F, 0.5F)
                    .clientTrackingRange(64)
                    .updateInterval(1)
                    .fireImmune()
                    .noSave()
                    .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "kill_driver").toString())
    );
    public static final ModHolder<EntityType<HellzoneGrenadeEntity>> HELLZONE_GRENADE = REGISTRAR.entity("hellzone_grenade",
            () -> EntityType.Builder.<HellzoneGrenadeEntity>of(HellzoneGrenadeEntity::new, MobCategory.MISC)
                    .sized(0.5F, 0.5F)
                    .clientTrackingRange(64)
                    .updateInterval(1)
                    .fireImmune()
                    .noSave()
                    .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "hellzone_grenade").toString())
    );
    public static final ModHolder<EntityType<HellzoneGrenadeEntity.Orb>> HELLZONE_GRENADE_ORB = REGISTRAR.entity("hellzone_grenade_orb",
            () -> EntityType.Builder.<HellzoneGrenadeEntity.Orb>of(HellzoneGrenadeEntity.Orb::new, MobCategory.MISC)
                    .sized(0.5F, 0.5F)
                    .clientTrackingRange(128)
                    .updateInterval(1)
                    .fireImmune()
                    .noSave()
                    .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "hellzone_grenade_orb").toString())
    );
    public static final ModHolder<EntityType<KiBarrierEntity>> KI_BARRIER = REGISTRAR.entity("ki_barrier",
            () -> EntityType.Builder.<KiBarrierEntity>of(KiBarrierEntity::new, MobCategory.MISC)
                    .sized(0.8F, 0.8F)
                    .clientTrackingRange(64)
                    .updateInterval(10)
                    .fireImmune()
                    .build("ki_barrier")
    );
    public static final ModHolder<EntityType<KiExplosionEntity>> KI_EXPLOSION = REGISTRAR.entity("ki_explosion",
            () -> EntityType.Builder.<KiExplosionEntity>of(KiExplosionEntity::new, MobCategory.MISC)
                    .sized(0.8F, 0.8F)
                    .clientTrackingRange(64)
                    .updateInterval(10)
                    .fireImmune()
                    .build("ki_explosion"));

    public static final ModHolder<EntityType<KiAreaEntity>> KI_AREA = REGISTRAR.entity("ki_area",
            () -> EntityType.Builder.<KiAreaEntity>of(KiAreaEntity::new, MobCategory.MISC)
                    .sized(0.5F, 0.5F)
                    .clientTrackingRange(10)
                    .updateInterval(3)
                    .noSave()
                    .build("ki_area"));

    public static final ModHolder<EntityType<KiExplosionVisualEntity>> KI_EXPLOSION_VISUAL =
            REGISTRAR.entity("ki_explosion_visual",
                    () -> EntityType.Builder.<KiExplosionVisualEntity>of(KiExplosionVisualEntity::new, MobCategory.MISC)
                            .sized(1.0F, 1.0F)
                            .clientTrackingRange(10)
                            .updateInterval(1)
                            .fireImmune()
                            .noSave()
                            .build("ki_explosion_visual")
            );

    public static final ModHolder<EntityType<SPDragonFistEntity>> SP_DRAGON_FIST = REGISTRAR.entity("sp_dragon_fist",
            () -> EntityType.Builder.<SPDragonFistEntity>of(SPDragonFistEntity::new, MobCategory.MISC)
                    .sized(2.0F, 2.0F)
                    .clientTrackingRange(10)
                    .updateInterval(1)
                    .build("sp_dragon_fist")
    );

    public static final ModHolder<EntityType<OzaruFistEntity>> SP_OZARU_FIST = REGISTRAR.entity("sp_ozaru_fist",
            () -> EntityType.Builder.<OzaruFistEntity>of(OzaruFistEntity::new, MobCategory.MISC)
                    .sized(2.0F, 2.0F)
                    .clientTrackingRange(10)
                    .updateInterval(1)
                    .build("sp_ozaru_fist")
    );

    public static final ModHolder<EntityType<SPMajinCandyEntity>> SP_MAJIN_CANDY = REGISTRAR.entity("sp_majin_candy",
            () -> EntityType.Builder.<SPMajinCandyEntity>of(SPMajinCandyEntity::new, MobCategory.MISC)
                    .sized(0.5F, 0.5F)
                    .clientTrackingRange(10)
                    .updateInterval(1)
                    .build("sp_majin_candy"));

    public static final ModHolder<EntityType<GumBindEntity>> GUM_BIND = REGISTRAR.entity("gum_bind",
            () -> EntityType.Builder.<GumBindEntity>of(GumBindEntity::new, MobCategory.MISC)
                    .sized(0.8F, 1.9F)
                    .clientTrackingRange(10)
                    .updateInterval(1)
                    .fireImmune()
                    .noSave()
                    .build("gum_bind"));

    public static final ModHolder<EntityType<GumBindEntity.Ball>> GUM_BALL = REGISTRAR.entity("gum_ball",
            () -> EntityType.Builder.<GumBindEntity.Ball>of(GumBindEntity.Ball::new, MobCategory.MISC)
                    .sized(0.4F, 0.4F)
                    .clientTrackingRange(8)
                    .updateInterval(1)
                    .fireImmune()
                    .noSave()
                    .build("gum_ball"));

    // Single generic entity type for ALL data-driven quest NPCs
    public static final ModHolder<EntityType<QuestNPCEntity>> QUEST_NPC =
            REGISTRAR.entity("quest_npc",
                    () -> EntityType.Builder.of(QuestNPCEntity::new, MobCategory.CREATURE)
                            .sized(0.8f, 2.0f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "quest_npc").toString()));

    /*
    EVIL CLONES
    */

    public static final ModHolder<EntityType<EvilCloneEntity.Goku>> EVIL_CLONE_GOKU =
            REGISTRAR.entity("evil_clone_goku",
                    () -> EntityType.Builder.of(EvilCloneEntity.Goku::new, WILD_ENEMY)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "evil_clone_goku").toString()));
    public static final ModHolder<EntityType<EvilCloneEntity.Vegeta>> EVIL_CLONE_VEGETA =
            REGISTRAR.entity("evil_clone_vegeta",
                    () -> EntityType.Builder.of(EvilCloneEntity.Vegeta::new, WILD_ENEMY)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "evil_clone_vegeta").toString()));
    public static final ModHolder<EntityType<EvilCloneEntity.Piccolo>> EVIL_CLONE_PICCOLO =
            REGISTRAR.entity("evil_clone_piccolo",
                    () -> EntityType.Builder.of(EvilCloneEntity.Piccolo::new, WILD_ENEMY)
                            .sized(0.6f, 1.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "evil_clone_piccolo").toString()));
    public static final ModHolder<EntityType<EvilCloneEntity.Nappa>> EVIL_CLONE_NAPPA =
            REGISTRAR.entity("evil_clone_nappa",
                    () -> EntityType.Builder.of(EvilCloneEntity.Nappa::new, WILD_ENEMY)
                            .sized(1.3f, 2.8f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "evil_clone_nappa").toString()));
    public static final ModHolder<EntityType<EvilCloneEntity.Krillin>> EVIL_CLONE_KRILLIN =
            REGISTRAR.entity("evil_clone_krillin",
                    () -> EntityType.Builder.of(EvilCloneEntity.Krillin::new, WILD_ENEMY)
                            .sized(0.6f, 1.6f)
                            .build(ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "evil_clone_krillin").toString()));

    public static void register() {
    }
    @SubscribeEvent
    public static void registerSpawnPlacements(SpawnPlacementRegisterEvent event) {
        for (ModHolder<? extends EntityType<? extends Mob>> sE : getSagaEntities()) {
            registerSagaSpawn(event, sE.get());
        }

        List<ModHolder<? extends EntityType<? extends Mob>>> dinoEntities = List.of(
                DINOSAUR1, DINOSAUR2, DINOSAUR3, DINO_KID);

        for (ModHolder<? extends EntityType<? extends Mob>> dE : dinoEntities) {
            registerDinoSpawn(event, dE.get());
        }

        for (ModHolder<? extends EntityType<? extends Mob>> wE : getWildEnemies()) {
            registerWildSpawn(event, wE.get());
        }

        for (ModHolder<? extends EntityType<? extends Mob>> clone : getEvilClones()) {
            event.register(clone.get(), SpawnPlacements.Type.ON_GROUND,
                    Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                    EvilCloneEntity::canSpawnAtNight,
                    SpawnPlacementRegisterEvent.Operation.REPLACE);
        }

        event.register(WILD_GIRAN.get(), SpawnPlacements.Type.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                SagaZFightersEntity.WildGiranEntity::canSpawnNaturally,
                SpawnPlacementRegisterEvent.Operation.REPLACE);

        event.register(GIANT_FISH.get(), SpawnPlacements.Type.IN_WATER,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                GiantFishEntity::canSpawnHere,
                SpawnPlacementRegisterEvent.Operation.REPLACE);

        event.register(GIANT_TURTLE.get(), SpawnPlacements.Type.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                GiantTurtleEntity::canSpawnHere,
                SpawnPlacementRegisterEvent.Operation.REPLACE);

        for (ModHolder<EntityType<SagaOgreEntity>> ogre : List.of(SAGA_OGRE_RED, SAGA_OGRE_BLUE)) {
            event.register(ogre.get(), SpawnPlacements.Type.ON_GROUND,
                    Heightmap.Types.MOTION_BLOCKING,
                    SagaOgreEntity::canSpawnInHell,
                    SpawnPlacementRegisterEvent.Operation.REPLACE);
        }
    }

    private static <T extends Mob> void registerSagaSpawn(SpawnPlacementRegisterEvent event, EntityType<T> entityType) {
        event.register(entityType, SpawnPlacements.Type.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING,
                (e, w, r, p, rand) -> DBSagasEntity.canSpawnHere((EntityType<? extends DBSagasEntity>) e, w, r, p, rand),
                SpawnPlacementRegisterEvent.Operation.REPLACE);
    }

    private static <T extends Mob> void registerDinoSpawn(SpawnPlacementRegisterEvent event, EntityType<T> entityType) {
        event.register(entityType, SpawnPlacements.Type.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING,
                (e, w, r, p, rand) -> DinoGlobalEntity.canSpawnHere((EntityType<? extends DinoGlobalEntity>) e, w, r, p, rand),
                SpawnPlacementRegisterEvent.Operation.REPLACE);
    }

    private static <T extends Mob> void registerWildSpawn(SpawnPlacementRegisterEvent event, EntityType<T> entityType) {
        event.register(entityType, SpawnPlacements.Type.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                WildSpawnRules::canSpawn,
                SpawnPlacementRegisterEvent.Operation.REPLACE);
    }
}
