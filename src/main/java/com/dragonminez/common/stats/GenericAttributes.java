package com.dragonminez.common.stats;

import com.dragonminez.common.config.ConfigManager;
import com.dragonminez.common.init.EntityAttributes;
import com.dragonminez.common.init.MainAttributes;
import com.dragonminez.mixin.common.RangedAttributeMixin;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;

import com.dragonminez.common.init.registry.RLCompat;

/**
 * Raises the vanilla attribute maxima so the mod's stat ranges fit (issue
 * HexaHexes/dragonminez#111). The registration itself is loader-neutral vanilla:
 * the attributes are read from {@code BuiltInRegistries} and widened through the
 * {@link RangedAttributeMixin} accessor. Each node calls
 * {@link #raiseAttributeMaxima()} at its load-complete point: the forge node from
 * the {@code FMLLoadCompleteEvent} glue, the fabric nodes from the entrypoint's
 * init chain.
 *
 * <p>The vanilla attribute ids are the 1.20.1 spellings; the 1.21.1 nodes keep
 * their gate entries until their attribute-id wave lands (the ids dropped the
 * {@code generic.} prefix in 1.21).
 */
public class GenericAttributes {

    public static void raiseAttributeMaxima() {
        Attribute armorAttribute = attribute("minecraft:generic.armor");
        Attribute armorToughnessAttribute = attribute("minecraft:generic.armor_toughness");
        Attribute maxHealth = attribute("minecraft:generic.max_health");
        Attribute attackDamage = attribute("minecraft:generic.attack_damage");

        if (armorAttribute instanceof RangedAttribute rangedAttribute) {
            ((RangedAttributeMixin) rangedAttribute).setMaxValue(Float.MAX_VALUE);
        }

        if (armorToughnessAttribute instanceof RangedAttribute rangedAttribute) {
            ((RangedAttributeMixin) rangedAttribute).setMaxValue(Float.MAX_VALUE);
        }

        if (maxHealth instanceof RangedAttribute rangedAttribute) {
            ((RangedAttributeMixin) rangedAttribute).setMaxValue(Float.MAX_VALUE);
        }

        if (attackDamage instanceof RangedAttribute rangedAttribute) {
            ((RangedAttributeMixin) rangedAttribute).setMaxValue(Float.MAX_VALUE);
        }

        double mainStatMax = getConfiguredMainStatMax();
        setMaxIfRanged(MainAttributes.STRENGTH.get(), mainStatMax);
        setMaxIfRanged(MainAttributes.STRIKE_POWER.get(), mainStatMax);
        setMaxIfRanged(MainAttributes.RESISTANCE.get(), mainStatMax);
        setMaxIfRanged(MainAttributes.VITALITY.get(), mainStatMax);
        setMaxIfRanged(MainAttributes.KI_POWER.get(), mainStatMax);
        setMaxIfRanged(MainAttributes.ENERGY.get(), mainStatMax);

        setMaxIfRanged(MainAttributes.MAX_ENERGY.get(), Float.MAX_VALUE);
        setMaxIfRanged(MainAttributes.MAX_STAMINA.get(), Float.MAX_VALUE);
        setMaxIfRanged(MainAttributes.MAX_POISE.get(), Float.MAX_VALUE);
        setMaxIfRanged(MainAttributes.MELEE_DAMAGE.get(), Float.MAX_VALUE);
        setMaxIfRanged(MainAttributes.STRIKE_DAMAGE.get(), Float.MAX_VALUE);
        setMaxIfRanged(MainAttributes.KI_DAMAGE.get(), Float.MAX_VALUE);
        setMaxIfRanged(MainAttributes.DEFENSE.get(), Float.MAX_VALUE);

        setMaxIfRanged(EntityAttributes.KI_BLAST_DAMAGE.get(), Float.MAX_VALUE);
        setMaxIfRanged(EntityAttributes.FLY_SPEED.get(), Float.MAX_VALUE);
        setMaxIfRanged(EntityAttributes.KI_BLAST_SPEED.get(), Float.MAX_VALUE);
    }

    /** The loader-neutral attribute lookup (vanilla registry; each node calls it after its registries load). */
    private static Attribute attribute(String id) {
        return net.minecraft.core.registries.BuiltInRegistries.ATTRIBUTE
                .getOptional(RLCompat.create(id))
                .orElse(null);
    }

    private static double getConfiguredMainStatMax() {
        if (ConfigManager.getServerConfig() != null && ConfigManager.getServerConfig().getGameplay() != null) {
            return ConfigManager.getServerConfig().getGameplay().getMaxValue();
        }
        return 10000.0;
    }

    private static void setMaxIfRanged(Attribute attribute, double maxValue) {
        if (attribute instanceof RangedAttribute rangedAttribute) {
            ((RangedAttributeMixin) rangedAttribute).setMaxValue(maxValue);
        }
    }
}
