package com.dragonminez.common.combat.util;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import org.jetbrains.annotations.Nullable;

/**
 * Client duck interface merged into {@code Minecraft} by {@code
 * MinecraftMixin}.
 *
 * <p>The members a third-party mixin could also merge into {@code
 * Minecraft} - including the {@code default} methods, whose same-signature
 * duplicates would leave the class with no resolvable implementation at
 * runtime - are prefixed with {@code dragonminez$}. Mixin keeps only the
 * first writer of a same-signature method, and the JVM cannot pick between
 * two inherited defaults. Members with no plausible counterpart keep their
 * plain names.</p>
 */
public interface Minecraft_DMZ {
    int dragonminez$getComboCount();
    boolean dragonminez$hasTargetsInReach();
    boolean isTargetInReach(Entity entity);

    @Nullable
    default Entity dragonminez$getCursorTarget() {
        Minecraft client = (Minecraft) this;
        if (client.hitResult != null && client.hitResult.getType() == HitResult.Type.ENTITY) return ((EntityHitResult) client.hitResult).getEntity();
        return null;
    }

    int dragonminez$getUpswingTicks();
    boolean hasPendingAttack();
    float dragonminez$getSwingProgress();

    default boolean dragonminez$isWeaponSwingInProgress() {
        return dragonminez$getSwingProgress() < 1.0F;
    }

    void dragonminez$cancelUpswing();
}
