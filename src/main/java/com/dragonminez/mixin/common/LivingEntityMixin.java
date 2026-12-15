package com.dragonminez.mixin.common;

import com.dragonminez.common.combat.logic.knockback.ConfigurableKnockback;
import com.dragonminez.common.util.IHealthFixable;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * The combat-agnostic half of the {@link LivingEntity} mixin surface (issue
 * HexaHexes/dragonminez#111): the health-restore point bookkeeping, the
 * death/heal hooks into {@code VanillaEventHooks}, and the configurable
 * knockback multiplier. Everything that references the stats/combat trees
 * (the knockdown visibility, the battle power, the off-hand attribute swap)
 * lives in {@code LivingEntityCombatMixin}, which the server tree owns - that
 * split is what lets this half compile on the interim fabric node.
 */
@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin implements IHealthFixable, ConfigurableKnockback {
	@Unique
	private float customKnockbackMultiplier = 1.0F;
	@Shadow public abstract float getMaxHealth();
	@Shadow public abstract float getHealth();
	@Shadow public abstract void setHealth(float newHealth);

	@Unique
	private Float dragonminez$actualHealth = null;

	@Inject(method = "readAdditionalSaveData(Lnet/minecraft/nbt/CompoundTag;)V", at = @At("HEAD"))
	private void dragonminez$readAdditionalSaveData(CompoundTag tag, CallbackInfo callback) {
		if (tag.contains("Health", Tag.TAG_ANY_NUMERIC)) {
			float savedHealth = tag.getFloat("Health");
			if (savedHealth > this.getMaxHealth() && savedHealth > 0.0F) {
				this.dragonminez$actualHealth = savedHealth;
			}
		}
	}

	@Inject(method = "tick()V", at = @At("TAIL"))
	private void dragonminez$restoreStoredHealth(CallbackInfo callback) {
		if (this.dragonminez$actualHealth != null) {
			if (this.dragonminez$actualHealth > 0.0F && this.dragonminez$actualHealth > this.getHealth()) {
				this.setHealth(this.dragonminez$actualHealth);
			}
			this.dragonminez$actualHealth = null;
		}
	}

	@Override
	public void dragonminez$setHealthRestorePoint(float restorePoint) {
		this.dragonminez$actualHealth = restorePoint;
	}

	@Override
	public void setKnockbackMultiplier(float value) {
		this.customKnockbackMultiplier = value;
	}

	@ModifyVariable(method = "knockback", at = @At("HEAD"), ordinal = 0, argsOnly = true)
	public double dragonminez$takeKnockback_HEAD_changeStrength(double knockbackStrength) {
		return knockbackStrength * customKnockbackMultiplier;
	}

	@Inject(method = "die(Lnet/minecraft/world/damagesource/DamageSource;)V", at = @At("HEAD"), cancellable = true)
	public void dragonminez$onDie(net.minecraft.world.damagesource.DamageSource source, CallbackInfo ci) {
		if (com.dragonminez.common.events.VanillaEventHooks.fireDeath((LivingEntity) (Object) this, source)) {
			ci.cancel();
		}
	}

	@Inject(method = "heal(F)V", at = @At("HEAD"), cancellable = true)
	public void dragonminez$onHeal(float amount, CallbackInfo ci) {
		if (com.dragonminez.common.events.VanillaEventHooks.fireHeal((LivingEntity) (Object) this)) {
			ci.cancel();
		}
	}
}
