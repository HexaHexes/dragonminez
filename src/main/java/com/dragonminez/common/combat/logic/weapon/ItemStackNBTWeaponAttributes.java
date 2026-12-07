package com.dragonminez.common.combat.logic.weapon;

import com.dragonminez.common.combat.weapon.WeaponAttributes;
import org.jetbrains.annotations.Nullable;

/**
 * Duck interface merged into {@code ItemStack} by {@code ItemStackMixin}.
 *
 * <p>The invalid-attribute flag accessors are prefixed with {@code
 * dragonminez$} so they can never share a signature with a third-party
 * mixin's accessors merged into {@code ItemStack}; unprefixed names would
 * share one flag between separate NBT parsers. The attribute getters keep
 * their plain names: their parameter/return types already differ, so the
 * descriptors cannot collide.</p>
 */
public interface ItemStackNBTWeaponAttributes {
    boolean dragonminez$hasInvalidAttributes();
    void dragonminez$setInvalidAttributes(boolean invalid);
    @Nullable
    WeaponAttributes getWeaponAttributes();
    void setWeaponAttributes(@Nullable WeaponAttributes weaponAttributes);
}
