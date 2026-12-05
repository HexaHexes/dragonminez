package com.dragonminez.common.combat.weapon;

import com.dragonminez.api.DMZCombat;
import com.dragonminez.common.combat.logic.weapon.WeaponRegistry;
import net.minecraft.resources.ResourceLocation;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.io.StringReader;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Covers the two-handed attribute rules the back-slot cap, the EED two-handed tag and
 * {@link DMZCombat} all read through: the null-safe default and the datapack parent chain.
 */
class TwoHandedWeaponAttributesTest {

    private static WeaponAttributes attributes(Boolean twoHanded) {
        return new WeaponAttributes(2.5, null, null, twoHanded, "sword", new WeaponAttributes.Attack[0]);
    }

    private static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath("dragonminez", path);
    }

    @AfterEach
    void clearRegistry() {
        // Snapshots rather than live maps: the field now holds an immutable copy-on-write
        // view (see WeaponRegistry), so .clear() would throw UnsupportedOperationException.
        WeaponRegistry.registrations = java.util.Collections.emptyMap();
        WeaponRegistry.containers = java.util.Collections.emptyMap();
    }

    @Test
    void twoHandedDefaultsToFalseWhenTheDatapackSaysNothing() {
        assertFalse(attributes(null).isTwoHanded(),
                "an item without two_handed must read as one-handed, not as an error");
        assertTrue(attributes(Boolean.TRUE).isTwoHanded());
        assertFalse(attributes(Boolean.FALSE).isTwoHanded());
    }

    @Test
    void parentChainInheritsTwoHandedFromTheParentAttributes() {
        // mirrors the shipped datapack: yajirobe_katana.json is only a parent reference
        WeaponRegistry.resolveAndRegisterAttributes(id("katana"),
                new AttributesContainer(null, attributes(Boolean.TRUE)));
        WeaponRegistry.resolveAndRegisterAttributes(id("yajirobe_katana"),
                new AttributesContainer("dragonminez:katana", attributes(null)));

        WeaponAttributes resolved = WeaponRegistry.getAttributes(id("yajirobe_katana"));
        assertNotNull(resolved, "a registered child id must resolve");
        assertTrue(resolved.isTwoHanded(),
                "two_handed must follow the parent chain, which is what the back-slot cap reads");
    }

    @Test
    void unknownItemHasNoAttributes() {
        assertFalse(WeaponRegistry.getAttributes(id("definitely_not_registered")) != null);
    }

    @Test
    void datapackJsonRoundTripKeepsTwoHanded() {
        String json = "{\"parent\":\"dragonminez:katana\",\"attributes\":{\"two_handed\":true}}";
        AttributesContainer container = WeaponAttributesHelper.decode(new StringReader(json));

        assertNotNull(container);
        assertTrue(container.attributes().isTwoHanded());
        assertTrue("dragonminez:katana".equals(container.parent()));
    }

    @Test
    void dmzCombatApiIsSafeOnMissingInput() {
        assertFalse(DMZCombat.isTwoHanded(null));
        assertFalse(DMZCombat.isTwoHandedWielding(null));
    }
}
