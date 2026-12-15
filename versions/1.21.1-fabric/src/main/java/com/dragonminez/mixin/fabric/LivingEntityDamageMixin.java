package com.dragonminez.mixin.fabric;

import com.dragonminez.common.events.DamagePipelineHooks;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * The fabric node's damage-pipeline mixin (issue HexaHexes/dragonminez#111):
 * intercepts the vanilla damage methods and calls {@link DamagePipelineHooks},
 * providing the cancelable/modifiable damage events that fabric-api lacks.
 *
 * <p>This mixin is fabric-only (in the fabric node's glue tree). The forge node
 * uses its native LivingAttackEvent/LivingHurtEvent/LivingDamageEvent.
 */
@Mixin(LivingEntity.class)
public abstract class LivingEntityDamageMixin {

	/**
	 * Veto check at {@code hurt(DamageSource, float)} HEAD — the
	 * {@code LivingAttackEvent} equivalent.
	 */
	@Inject(method = "hurt(Lnet/minecraft/world/damagesource/DamageSource;F)V",
			at = @At("HEAD"), cancellable = true)
	public void dragonminez$onHurt(DamageSource source, float amount,
			CallbackInfoReturnable<Boolean> cir) {
		if (!DamagePipelineHooks.fireAttack((LivingEntity) (Object) this, source)) {
			cir.setReturnValue(false);
		}
	}

	/**
	 * Damage modification at {@code actuallyHurt} — the
	 * {@code LivingDamageEvent} equivalent (the final damage before application).
	 */
	@ModifyVariable(method = "actuallyHurt(Lnet/minecraft/world/damagesource/DamageSource;F)V",
			at = @At("HEAD"), argsOnly = true)
	public float dragonminez$modifyActuallyHurt(float amount, DamageSource source) {
		float modified = DamagePipelineHooks.fireDamageModify((LivingEntity) (Object) this, source, amount);
		// The damage-applied observer: the same pipeline tail the forge node's
		// LivingDamageEvent handler covers.
		DamagePipelineHooks.fireDamageApplied((LivingEntity) (Object) this, modified);
		return modified;
	}
}
