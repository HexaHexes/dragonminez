package com.dragonminez.api;

import com.dragonminez.common.combat.logic.player.PlayerAttackHelper;
import com.dragonminez.common.combat.logic.weapon.WeaponRegistry;
import com.dragonminez.common.combat.weapon.WeaponAttributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

/**
 * Supported entry points for companion mods built against DragonMineZ.
 *
 * <p>This package is the seam feature mods are meant to consume. Reaching into
 * {@code com.dragonminez.common.*} directly couples a mod to internals that move between
 * versions; everything reachable through this class is intended to stay source-compatible, and
 * new methods get added when a real feature needs them rather than by mirroring internals.
 *
 * <p>Both methods are safe to call on either logical side: the weapon-attribute registry is
 * synced to clients at login and the skills state they consult is part of the synced stats data,
 * so a client-side caller sees the same answer as the server.
 */
public final class DMZCombat {

	private DMZCombat() {}

	/**
	 * Whether the main hand currently occupies both hands.
	 *
	 * <p>True when the held item's {@code weapon_attributes} declare {@code two_handed: true}
	 * (read through DragonMineZ's registry, which resolves datapack parent chains and in-item NBT
	 * overrides), and also while an active ki weapon is two-handed even though the main hand is
	 * empty - the skill state takes both hands too.
	 *
	 * <p>This is the stance rule the rest of the mod renders and behaves by: while it holds,
	 * DragonMineZ hides the off-hand item in the hand, keeps it off the body slots, and
	 * Enhanced Equipment Display stands down from its own off-hand display.
	 *
	 * @param player the player to check; {@code null} is treated as {@code false}
	 * @return {@code true} when both hands are spoken for
	 */
	public static boolean isTwoHandedWielding(@Nullable Player player) {
		return player != null && PlayerAttackHelper.isTwoHandedWielding(player);
	}

	/**
	 * Whether a specific stack is two-handed according to its resolved {@code weapon_attributes}.
	 *
	 * <p>The datapack decides: {@code "two_handed": true} on the item's attributes, directly or
	 * through a {@code parent} chain. Items with no attributes are not two-handed - they default
	 * to whatever the datapack never said, which is one hand.
	 *
	 * @param stack the stack to check; {@code null} or empty is treated as {@code false}
	 * @return {@code true} when the stack needs both hands to be wielded
	 */
	public static boolean isTwoHanded(@Nullable ItemStack stack) {
		if (stack == null || stack.isEmpty()) return false;
		WeaponAttributes attributes = WeaponRegistry.getAttributes(stack);
		return attributes != null && attributes.isTwoHanded();
	}
}
