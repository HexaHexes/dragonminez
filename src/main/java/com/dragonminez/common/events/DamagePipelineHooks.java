package com.dragonminez.common.events;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;

/**
 * Loader-neutral hooks for the vanilla damage pipeline (issue
 * HexaHexes/dragonminez#111).
 *
 * <p>The damage pipeline in vanilla 1.20.1:
 * {@code hurt(source, amount)} → armor absorb → magic absorb → {@code actuallyHurt(source, amount)}.
 *
 * <p>Forge fires {@code LivingAttackEvent} (at hurt HEAD), {@code LivingHurtEvent}
 * (after armor), and {@code LivingDamageEvent} (at actuallyHurt). Fabric has no
 * cancelable/modifiable equivalents — the fabric node provides them via mixins
 * into the vanilla methods that call these hooks. The forge node uses its native
 * events and does NOT register these hooks (no double-handling).
 *
 * <p>Until hooks are registered, the pipeline is vanilla (no modification).
 */
public final class DamagePipelineHooks {

	private DamagePipelineHooks() {}

	/**
	 * Called at {@code hurt(DamageSource, float)} HEAD. Return false to veto the
	 * attack entirely (forge {@code LivingAttackEvent} equivalent).
	 */
	private static BiPredicate<LivingEntity, DamageSource> attackVeto = (entity, source) -> true;

	/**
	 * Called after armor absorb, before magic absorb. Returns the modified amount
	 * (forge {@code LivingHurtEvent} equivalent), or the input to pass through.
	 */
	private static BiFunction<LivingEntity, DamageSource, Float> hurtModify = (entity, source) -> -1.0F;

	/**
	 * Called at {@code actuallyHurt} HEAD. Returns the final damage
	 * (forge {@code LivingDamageEvent} equivalent), or the input to pass through.
	 */
	private static TriFunction<LivingEntity, DamageSource, Float, Float> damageModify = (entity, source, amount) -> -1.0F;

	public static void registerAttackVeto(BiPredicate<LivingEntity, DamageSource> handler) {
		attackVeto = handler;
	}

	public static void registerHurtModify(BiFunction<LivingEntity, DamageSource, Float> handler) {
		hurtModify = handler;
	}

	public static void registerDamageModify(TriFunction<LivingEntity, DamageSource, Float, Float> handler) {
		damageModify = handler;
	}

	/** Returns true if the attack should proceed (not vetoed). */
	public static boolean fireAttack(LivingEntity entity, DamageSource source) {
		return attackVeto.test(entity, source);
	}

	/** Returns the modified hurt amount, or the original if no hook modifies it. */
	public static float fireHurtModify(LivingEntity entity, DamageSource source, float amount) {
		float modified = hurtModify.apply(entity, source);
		return modified < 0 ? amount : modified;
	}

	/** Returns the modified final damage, or the original if no hook modifies it. */
	public static float fireDamageModify(LivingEntity entity, DamageSource source, float amount) {
		float modified = damageModify.apply(entity, source, amount);
		return modified < 0 ? amount : modified;
	}

	/**
	 * The damage-applied observer: notified with the final (post-modification)
	 * amount a living entity is about to take. Forge fires it from the
	 * {@code LivingDamageEvent} tail, fabric from the {@code actuallyHurt} mixin
	 * tail - the same pipeline point on both loaders. Bookkeeping observers
	 * (ki-share interruption counters) register here.
	 */
	private static BiConsumer<LivingEntity, Float> damageApplied = (entity, amount) -> {};

	public static void registerDamageApplied(BiConsumer<LivingEntity, Float> observer) {
		damageApplied = observer;
	}

	public static void fireDamageApplied(LivingEntity entity, float amount) {
		damageApplied.accept(entity, amount);
	}

	/** A three-argument function (for the damage-modify callback). */
	@FunctionalInterface
	public interface TriFunction<A, B, C, R> {
		R apply(A a, B b, C c);
	}
}
