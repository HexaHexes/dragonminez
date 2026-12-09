package com.dragonminez.common.init;

import com.dragonminez.Reference;
import com.dragonminez.common.init.effects.DMZEffect;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraft.world.effect.MobEffect;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraft.world.effect.MobEffectCategory;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraft.world.entity.ai.attributes.Attributes;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraftforge.eventbus.api.IEventBus;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraftforge.registries.DeferredRegister;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraftforge.registries.ForgeRegistries;
import com.dragonminez.common.init.registry.ModHolder;
import net.minecraftforge.registries.RegistryObject;

public class MainEffects {
    public static final DeferredRegister<MobEffect> EFFECTS = DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, Reference.MOD_ID);

	// Real Effects | Harmful
	public static final ModHolder<MobEffect> MAJIN = EFFECTS.register("majin", () -> new DMZEffect(false));
    public static final ModHolder<MobEffect> STAGGER = EFFECTS.register("stagger", () -> new DMZEffect(false)
			.addAttributeModifier(Attributes.MOVEMENT_SPEED, "19421075-15D9-4372-A2C7-57BC617E0906", -0.25F, AttributeModifier.Operation.MULTIPLY_TOTAL)
			.addAttributeModifier(Attributes.ATTACK_SPEED, "55FCED67-E92A-486E-9800-B47F202C4386", -0.25F, AttributeModifier.Operation.MULTIPLY_TOTAL));
	public static final ModHolder<MobEffect> STUN = EFFECTS.register("stun", () ->
			new DMZEffect(false).addAttributeModifier(Attributes.MOVEMENT_SPEED, "7107DE5E-7CE8-4030-940E-514C1F160890",
					-1.0D, AttributeModifier.Operation.MULTIPLY_TOTAL));
	public static final ModHolder<MobEffect> KI_SLOW = EFFECTS.register("ki_slow", () ->
			new DMZEffect(false).addAttributeModifier(Attributes.MOVEMENT_SPEED, "E21BB9D6-BF78-4D05-83DE-497DA4664A43",
					-0.9D, AttributeModifier.Operation.MULTIPLY_TOTAL));
	public static final ModHolder<MobEffect> KNOCKOUT = EFFECTS.register("knockout", () -> new DMZEffect(MobEffectCategory.HARMFUL, 0xD62020).uncurable());

	// Placeholders, info for the player | Neutral
	public static final ModHolder<MobEffect> DASH_CD = EFFECTS.register("dash_cd", DMZEffect::new);
	public static final ModHolder<MobEffect> DOUBLEDASH_CD = EFFECTS.register("doubledash_cd", DMZEffect::new);
	public static final ModHolder<MobEffect> TELEPORT_CD = EFFECTS.register("teleport_cd", DMZEffect::new);
	public static final ModHolder<MobEffect> FUSED = EFFECTS.register("fused", DMZEffect::new);
	public static final ModHolder<MobEffect> FUSION_CD = EFFECTS.register("fusion_cd", DMZEffect::new);
	public static final ModHolder<MobEffect> SAIYAN_PASSIVE = EFFECTS.register("saiyan_passive", DMZEffect::new);
	public static final ModHolder<MobEffect> BIOANDROID_PASSIVE = EFFECTS.register("bioandroid_passive", DMZEffect::new);
	public static final ModHolder<MobEffect> BIOANDROID_EXPLODE_CD = EFFECTS.register("bioandroid_explode_cd", DMZEffect::new);
	public static final ModHolder<MobEffect> MAJIN_REVIVE = EFFECTS.register("majin_revive", DMZEffect::new);
	public static final ModHolder<MobEffect> KI_BLAST_CD = EFFECTS.register("ki_blast_cd", DMZEffect::new);
	public static final ModHolder<MobEffect> POISE_CD = EFFECTS.register("poise_cd", DMZEffect::new);
	public static final ModHolder<MobEffect> GOD_RITUAL_CD = EFFECTS.register("god_ritual_cd", DMZEffect::new);
	public static final ModHolder<MobEffect> KI_TRANSFER_DRAIN = EFFECTS.register("ki_transfer_drain", () -> new DMZEffect(MobEffectCategory.HARMFUL, 0x5A6B85));
	public static final ModHolder<MobEffect> KI_TRANSFER_BOOST = EFFECTS.register("ki_transfer_boost", () -> new DMZEffect(MobEffectCategory.BENEFICIAL, 0x5CE1FF));
	public static final ModHolder<MobEffect> ADRENALINE = EFFECTS.register("adrenaline", () -> new DMZEffect(true));

	// Status Effects | Beneficial
	public static final ModHolder<MobEffect> KICHARGE = EFFECTS.register("kicharge", () -> new DMZEffect(true));
	public static final ModHolder<MobEffect> TRANSFORM = EFFECTS.register("transform", () -> new DMZEffect(true));
	public static final ModHolder<MobEffect> TRANSFORMED = EFFECTS.register("transformed", () -> new DMZEffect(true));
	public static final ModHolder<MobEffect> STACK_TRANSFORM = EFFECTS.register("stack_transform", () -> new DMZEffect(true));
	public static final ModHolder<MobEffect> STACK_TRANSFORMED = EFFECTS.register("stack_transformed", () -> new DMZEffect(true));
	public static final ModHolder<MobEffect> FLY = EFFECTS.register("fly", () -> new DMZEffect(true));

	// Bonus Effects | Beneficial
	public static final ModHolder<MobEffect> MIGHTFRUIT = EFFECTS.register("mightfruit", () -> new DMZEffect(true));
    public static final ModHolder<MobEffect> CANDY = EFFECTS.register("candy", () -> new DMZEffect(true));
	public static final ModHolder<MobEffect> KI_REGEN = EFFECTS.register("ki_regen", () -> new DMZEffect(MobEffectCategory.BENEFICIAL, 0x3C7DFF));
	public static final ModHolder<MobEffect> STAMINA_REGEN = EFFECTS.register("stamina_regen", () -> new DMZEffect(MobEffectCategory.BENEFICIAL, 0x45B35E));
	public static final ModHolder<MobEffect> TP_GAIN = EFFECTS.register("tp_gain", () -> new DMZEffect(MobEffectCategory.BENEFICIAL, 0xF29B38));
	public static final ModHolder<MobEffect> MASTERY_GAIN = EFFECTS.register("mastery_gain", () -> new DMZEffect(MobEffectCategory.BENEFICIAL, 0x9B59D0));
	public static final ModHolder<MobEffect> MUTANT = EFFECTS.register("mutant", () -> new DMZEffect(MobEffectCategory.BENEFICIAL, 0xB14CE0));
	public static final ModHolder<MobEffect> KAMI_BLESS = EFFECTS.register("kami_bless", () -> new DMZEffect(MobEffectCategory.BENEFICIAL, 0x7FE08A));
	public static final ModHolder<MobEffect> MEDI_SHELL = EFFECTS.register("medi_shell", () -> new DMZEffect(MobEffectCategory.BENEFICIAL, 0xE0559B));

	// Raids
	public static final ModHolder<MobEffect> RAID_WRATH = EFFECTS.register("raid_wrath", () -> new DMZEffect(MobEffectCategory.HARMFUL, 0x9B30D9));
	public static final ModHolder<MobEffect> WORLD_HERO = EFFECTS.register("world_hero", () -> new DMZEffect(MobEffectCategory.BENEFICIAL, 0xF2C438));

	// Farming plant buffs
	public static final ModHolder<MobEffect> OOZARU_ROOT = EFFECTS.register("oozaru_root", () -> new DMZEffect(MobEffectCategory.BENEFICIAL, 0xC0392B));
	public static final ModHolder<MobEffect> KATCHIN_SPROUT = EFFECTS.register("katchin_sprout", () -> new DMZEffect(MobEffectCategory.BENEFICIAL, 0x95A5A6));
	public static final ModHolder<MobEffect> METEOR_FLOWER = EFFECTS.register("meteor_flower", () -> new DMZEffect(MobEffectCategory.BENEFICIAL, 0xE67E22));
	public static final ModHolder<MobEffect> AURA_LILY = EFFECTS.register("aura_lily", () -> new DMZEffect(MobEffectCategory.BENEFICIAL, 0xF1C40F));
	public static final ModHolder<MobEffect> HERMIT_FERN = EFFECTS.register("hermit_fern", () -> new DMZEffect(MobEffectCategory.BENEFICIAL, 0x27AE60));
	public static final ModHolder<MobEffect> KAIOSHIN_FRUIT = EFFECTS.register("kaioshin_fruit", () -> new DMZEffect(MobEffectCategory.BENEFICIAL, 0x3C7DFF));

    public static void register(IEventBus eventBus) { EFFECTS.register(eventBus); }
}