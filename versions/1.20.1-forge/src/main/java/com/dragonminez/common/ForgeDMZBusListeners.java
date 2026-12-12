package com.dragonminez.common;

import com.dragonminez.common.events.DMZBus;
import com.dragonminez.common.events.DMZEvent;
import com.dragonminez.common.passives.PassiveEventHandler;
import com.dragonminez.server.events.players.BabaReviveEvents;
import com.dragonminez.server.events.players.KiShareService;
import com.dragonminez.server.events.players.TPGainEvents;
import com.dragonminez.server.events.QuestEvents;
import com.dragonminez.server.world.worldboss.WorldBossCombatEvents;

/**
 * The forge node's {@link DMZBus} listener registration (issue
 * HexaHexes/dragonminez#111): subscribes the mod's own event handlers that were
 * previously registered through Forge's bus via {@code @SubscribeEvent}. Called
 * once during mod construction. The fabric node registers its equivalents from
 * its own glue as its subsystems port.
 */
public final class ForgeDMZBusListeners {

	private ForgeDMZBusListeners() {}

	/** Idempotent registration from the mod constructor. */
	public static synchronized void registerAll() {
		// passives
		DMZBus.subscribe(DMZEvent.HealthRegenEvent.class, PassiveEventHandler::onHealthRegen);
		DMZBus.subscribe(DMZEvent.StaminaRegenEvent.class, PassiveEventHandler::onStaminaRegen);
		DMZBus.subscribe(DMZEvent.CritChanceEvent.class, PassiveEventHandler::onCritChance);
		DMZBus.subscribe(DMZEvent.DamageModifyEvent.class, PassiveEventHandler::onDamageModify);
		DMZBus.subscribe(DMZEvent.DamageDealtEvent.class, PassiveEventHandler::onDamageDealt);
		DMZBus.subscribe(DMZEvent.KiAttackFireEvent.class, PassiveEventHandler::onKiAttackFire);
		DMZBus.subscribe(DMZEvent.StrikeAttackCastEvent.class, PassiveEventHandler::onStrikeCast);
		// baba revive / ki share / tp gain
		DMZBus.subscribe(DMZEvent.HealthRegenEvent.class, BabaReviveEvents::onHealthRegen);
		DMZBus.subscribe(DMZEvent.EnergyRegenEvent.class, BabaReviveEvents::onEnergyRegen);
		DMZBus.subscribe(DMZEvent.StaminaRegenEvent.class, BabaReviveEvents::onStaminaRegen);
		DMZBus.subscribe(DMZEvent.EnergyRegenEvent.class, KiShareService::onEnergyRegen);
		DMZBus.subscribe(DMZEvent.TPGainEvent.class, TPGainEvents::onTPGain);
		// quests
		DMZBus.subscribe(DMZEvent.DragonSummonedEvent.class, QuestEvents::onDragonSummoned);
		// worldboss
		DMZBus.subscribe(DMZEvent.PlayerDamageMitigatedEvent.class, WorldBossCombatEvents::onMitigated);
		DMZBus.subscribe(DMZEvent.BarrierAbsorbEvent.class, WorldBossCombatEvents::onBarrierAbsorb);
	}
}
