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
import com.dragonminez.common.init.registry.ModHolder;
import com.dragonminez.common.init.registry.ModHolder;
import com.dragonminez.common.init.registry.ModHolder;

public class MainEffects {
	// Real Effects | Harmful
	public static final ModHolder<MobEffect> MAJIN = REGISTRAR.mobEffect("majin", () -> new DMZEffect(false));
    public static final ModHolder<MobEffect> STAGGER = REGISTRAR.mobEffect("stagger", () -> new DMZEffect(false)
			.addAttributeModifier(Attributes.MOVEMENT_SPEED, "19421075-15D9-4372-A2C7-57BC617E0906", -0.25F, AttributeModifier.Operation.MULTIPLY_TOTAL)
			.addAttributeModifier(Attributes.ATTACK_SPEED, "55FCED67-E92A-486E-9800-B47F202C4386", -0.25F, AttributeModifier.Operation.MULTIPLY_TOTAL));
	public static final ModHolder<MobEffect> STUN = REGISTRAR.mobEffect("stun", () ->
			new DMZEffect(false).addAttributeModifier(Attributes.MOVEMENT_SPEED, "7107DE5E-7CE8-4030-940E-514C1F160890",
					-1.0D, AttributeModifier.Operation.MULTIPLY_TOTAL));
	public static final ModHolder<MobEffect> KI_SLOW = REGISTRAR.mobEffect("ki_slow", () ->
			new DMZEffect(false).addAttributeModifier(Attributes.MOVEMENT_SPEED, "E21BB9D6-BF78-4D05-83DE-497DA4664A43",
					-0.9D, AttributeModifier.Operation.MULTIPLY_TOTAL));
	public static final ModHolder<MobEffect> KNOCKOUT = REGISTRAR.mobEffect("knockout", () -> new DMZEffect(MobEffectCategory.HARMFUL, 0xD62020).uncurable());

	// Placeholders, info for the player | Neutral
	public static final ModHolder<MobEffect> DASH_CD = REGISTRAR.mobEffect("dash_cd", DMZEffect::new);
	public static final ModHolder<MobEffect> DOUBLEDASH_CD = REGISTRAR.mobEffect("doubledash_cd", DMZEffect::new);
	public static final ModHolder<MobEffect> TELEPORT_CD = REGISTRAR.mobEffect("teleport_cd", DMZEffect::new);
	public static final ModHolder<MobEffect> FUSED = REGISTRAR.mobEffect("fused", DMZEffect::new);
	public static final ModHolder<MobEffect> FUSION_CD = REGISTRAR.mobEffect("fusion_cd", DMZEffect::new);
	public static final ModHolder<MobEffect> SAIYAN_PASSIVE = REGISTRAR.mobEffect("saiyan_passive", DMZEffect::new);
	public static final ModHolder<MobEffect> BIOANDROID_PASSIVE = REGISTRAR.mobEffect("bioandroid_passive", DMZEffect::new);
	public static final ModHolder<MobEffect> BIOANDROID_EXPLODE_CD = REGISTRAR.mobEffect("bioandroid_explode_cd", DMZEffect::new);
	public static final ModHolder<MobEffect> MAJIN_REVIVE = REGISTRAR.mobEffect("majin_revive", DMZEffect::new);
	public static final ModHolder<MobEffect> KI_BLAST_CD = REGISTRAR.mobEffect("ki_blast_cd", DMZEffect::new);
	public static final ModHolder<MobEffect> POISE_CD = REGISTRAR.mobEffect("poise_cd", DMZEffect::new);
	public static final ModHolder<MobEffect> GOD_RITUAL_CD = REGISTRAR.mobEffect("god_ritual_cd", DMZEffect::new);
	public static final ModHolder<MobEffect> KI_TRANSFER_DRAIN = REGISTRAR.mobEffect("ki_transfer_drain", () -> new DMZEffect(MobEffectCategory.HARMFUL, 0x5A6B85));
	public static final ModHolder<MobEffect> KI_TRANSFER_BOOST = REGISTRAR.mobEffect("ki_transfer_boost", () -> new DMZEffect(MobEffectCategory.BENEFICIAL, 0x5CE1FF));
	public static final ModHolder<MobEffect> ADRENALINE = REGISTRAR.mobEffect("adrenaline", () -> new DMZEffect(true));

	// Status Effects | Beneficial
	public static final ModHolder<MobEffect> KICHARGE = REGISTRAR.mobEffect("kicharge", () -> new DMZEffect(true));
	public static final ModHolder<MobEffect> TRANSFORM = REGISTRAR.mobEffect("transform", () -> new DMZEffect(true));
	public static final ModHolder<MobEffect> TRANSFORMED = REGISTRAR.mobEffect("transformed", () -> new DMZEffect(true));
	public static final ModHolder<MobEffect> STACK_TRANSFORM = REGISTRAR.mobEffect("stack_transform", () -> new DMZEffect(true));
	public static final ModHolder<MobEffect> STACK_TRANSFORMED = REGISTRAR.mobEffect("stack_transformed", () -> new DMZEffect(true));
	public static final ModHolder<MobEffect> FLY = REGISTRAR.mobEffect("fly", () -> new DMZEffect(true));

	// Bonus Effects | Beneficial
	public static final ModHolder<MobEffect> MIGHTFRUIT = REGISTRAR.mobEffect("mightfruit", () -> new DMZEffect(true));
    public static final ModHolder<MobEffect> CANDY = REGISTRAR.mobEffect("candy", () -> new DMZEffect(true));
	public static final ModHolder<MobEffect> KI_REGEN = REGISTRAR.mobEffect("ki_regen", () -> new DMZEffect(MobEffectCategory.BENEFICIAL, 0x3C7DFF));
	public static final ModHolder<MobEffect> STAMINA_REGEN = REGISTRAR.mobEffect("stamina_regen", () -> new DMZEffect(MobEffectCategory.BENEFICIAL, 0x45B35E));
	public static final ModHolder<MobEffect> TP_GAIN = REGISTRAR.mobEffect("tp_gain", () -> new DMZEffect(MobEffectCategory.BENEFICIAL, 0xF29B38));
	public static final ModHolder<MobEffect> MASTERY_GAIN = REGISTRAR.mobEffect("mastery_gain", () -> new DMZEffect(MobEffectCategory.BENEFICIAL, 0x9B59D0));
	public static final ModHolder<MobEffect> MUTANT = REGISTRAR.mobEffect("mutant", () -> new DMZEffect(MobEffectCategory.BENEFICIAL, 0xB14CE0));
	public static final ModHolder<MobEffect> KAMI_BLESS = REGISTRAR.mobEffect("kami_bless", () -> new DMZEffect(MobEffectCategory.BENEFICIAL, 0x7FE08A));
	public static final ModHolder<MobEffect> MEDI_SHELL = REGISTRAR.mobEffect("medi_shell", () -> new DMZEffect(MobEffectCategory.BENEFICIAL, 0xE0559B));

	// Raids
	public static final ModHolder<MobEffect> RAID_WRATH = REGISTRAR.mobEffect("raid_wrath", () -> new DMZEffect(MobEffectCategory.HARMFUL, 0x9B30D9));
	public static final ModHolder<MobEffect> WORLD_HERO = REGISTRAR.mobEffect("world_hero", () -> new DMZEffect(MobEffectCategory.BENEFICIAL, 0xF2C438));

	// Farming plant buffs
	public static final ModHolder<MobEffect> OOZARU_ROOT = REGISTRAR.mobEffect("oozaru_root", () -> new DMZEffect(MobEffectCategory.BENEFICIAL, 0xC0392B));
	public static final ModHolder<MobEffect> KATCHIN_SPROUT = REGISTRAR.mobEffect("katchin_sprout", () -> new DMZEffect(MobEffectCategory.BENEFICIAL, 0x95A5A6));
	public static final ModHolder<MobEffect> METEOR_FLOWER = REGISTRAR.mobEffect("meteor_flower", () -> new DMZEffect(MobEffectCategory.BENEFICIAL, 0xE67E22));
	public static final ModHolder<MobEffect> AURA_LILY = REGISTRAR.mobEffect("aura_lily", () -> new DMZEffect(MobEffectCategory.BENEFICIAL, 0xF1C40F));
	public static final ModHolder<MobEffect> HERMIT_FERN = REGISTRAR.mobEffect("hermit_fern", () -> new DMZEffect(MobEffectCategory.BENEFICIAL, 0x27AE60));
	public static final ModHolder<MobEffect> KAIOSHIN_FRUIT = REGISTRAR.mobEffect("kaioshin_fruit", () -> new DMZEffect(MobEffectCategory.BENEFICIAL, 0x3C7DFF));
}