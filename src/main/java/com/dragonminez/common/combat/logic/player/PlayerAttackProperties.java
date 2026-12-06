package com.dragonminez.common.combat.logic.player;

/**
 * Duck interface merged into {@code Player} by {@code PlayerMixin}.
 *
 * <p>Method names carry the {@code dragonminez$} prefix so the duck interface
 * can never share a signature with a third-party mixin's interface merged
 * into the same class: Mixin keeps only the first writer of a same-signature
 * method, so unprefixed names could silently route one mod's combo counter
 * through the other mod's field.</p>
 */
public interface PlayerAttackProperties {
    int dragonminez$getComboCount();
    void dragonminez$setComboCount(int comboCount);
}
