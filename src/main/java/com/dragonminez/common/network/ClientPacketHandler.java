package com.dragonminez.common.network;

import com.dragonminez.common.network.S2C.BeamClashStateS2C;
import com.dragonminez.common.network.S2C.DialogueResultS2C;
import com.dragonminez.common.network.S2C.OpenDialogueNodeS2C;
import com.dragonminez.common.network.S2C.OpenQuestNPCDialogueS2C;
import com.dragonminez.common.network.S2C.StoryToastS2C;
import com.dragonminez.common.network.S2C.TriggerAnimationS2C;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Loader-neutral facade for the client-side packet handlers (issue
 * HexaHexes/dragonminez#111). The S2C packet classes call these statics; the
 * implementation is registered by the node's client init and carries the actual
 * client logic (screens, HUDs, renderers). With no implementation registered -
 * dedicated server, or a fabric client before its client port - every call no-ops.
 */
public final class ClientPacketHandler {

	private static ClientPacketHandlerApi impl;

	private ClientPacketHandler() {}

	/** Registers the node's client implementation (called from the client init). */
	public static void register(ClientPacketHandlerApi api) {
		impl = api;
	}
	public static void handleOpenITMenu(List<com.dragonminez.common.network.ITTargetEntry> entries) {
		if (impl != null) impl.handleOpenITMenu(entries);
	}

	public static void handleMinigameStart(com.dragonminez.common.network.S2C.MinigameStartS2C message) {
		if (impl != null) impl.handleMinigameStart(message);
	}

	public static void handleOpenMinigame(String minigameId) {
		if (impl != null) impl.handleOpenMinigame(minigameId);
	}

	public static void handleMinigameResult(com.dragonminez.common.network.S2C.MinigameResultS2C message) {
		if (impl != null) impl.handleMinigameResult(message);
	}

	public static void handleReviveTargets(List<com.dragonminez.common.network.S2C.ReviveTargetsS2C.Entry> entries) {
		if (impl != null) impl.handleReviveTargets(entries);
	}

	public static void handleStatsSyncPacket(int playerId, CompoundTag nbt) {
		if (impl != null) impl.handleStatsSyncPacket(playerId, nbt);
	}

	public static void handleStatsDeltaPacket(int playerId, CompoundTag nbt) {
		if (impl != null) impl.handleStatsDeltaPacket(playerId, nbt);
	}

	public static void handleSkinPixelsSync(int playerId, CompoundTag tag) {
		if (impl != null) impl.handleSkinPixelsSync(playerId, tag);
	}

	public static void handleTechniqueChargeSync(int playerId, float percent, boolean charging) {
		if (impl != null) impl.handleTechniqueChargeSync(playerId, percent, charging);
	}

	public static void handleBeamClashState(BeamClashStateS2C msg) {
		if (impl != null) impl.handleBeamClashState(msg);
	}

	public static void handleOpenRecustomizePacket() {
		if (impl != null) impl.handleOpenRecustomizePacket();
	}

	public static void handleOpenWishScreen(int entityId, String screenId, int wishCount, net.minecraft.world.entity.player.Player player) {
		if (impl != null) impl.handleOpenWishScreen(entityId, screenId, wishCount, player);
	}

	public static void handleOpenQuestNpcDialoguePacket(OpenQuestNPCDialogueS2C msg) {
		if (impl != null) impl.handleOpenQuestNpcDialoguePacket(msg);
	}

	public static void handleDialogueNodePacket(OpenDialogueNodeS2C msg) {
		if (impl != null) impl.handleDialogueNodePacket(msg);
	}

	public static void handleDialogueResult(DialogueResultS2C msg) {
		if (impl != null) impl.handleDialogueResult(msg);
	}

	public static void handleStoryToastPacket(StoryToastS2C message) {
		if (impl != null) impl.handleStoryToastPacket(message);
	}

	public static void handlePartyInviteToastPacket(String inviterName) {
		if (impl != null) impl.handlePartyInviteToastPacket(inviterName);
	}

	public static void handleQuestActionFeedback(Component message) {
		if (impl != null) impl.handleQuestActionFeedback(message);
	}

	public static void handlePlayerAnimationsSyncPacket(UUID playerUUID, boolean isFlying) {
		if (impl != null) impl.handlePlayerAnimationsSyncPacket(playerUUID, isFlying);
	}

	public static void handleRadarSyncPacket(List<BlockPos> earthPositions, List<BlockPos> namekPositions, Map<String, List<BlockPos>> positionsBySet) {
		if (impl != null) impl.handleRadarSyncPacket(earthPositions, namekPositions, positionsBySet);
	}

	public static void handleDragonSky(ResourceLocation dimension, boolean active) {
		if (impl != null) impl.handleDragonSky(dimension, active);
	}

	public static void handleDebugFile(String playerName, String text) {
		if (impl != null) impl.handleDebugFile(playerName, text);
	}

	public static void handleConfigSyncCommitted() {
		if (impl != null) impl.handleConfigSyncCommitted();
	}

	public static void handleSilentDamage(float amount) {
		if (impl != null) impl.handleSilentDamage(amount);
	}

	public static void handleStrikeRush(int playerId, int ticks, int targetId, boolean connected) {
		if (impl != null) impl.handleStrikeRush(playerId, ticks, targetId, connected);
	}

	public static void handleStrikeCinematic(boolean active, int attackerId, int victimId) {
		if (impl != null) impl.handleStrikeCinematic(active, attackerId, victimId);
	}

	public static void handleStrikeClashHold(boolean active, double x, double y, double z, float yaw) {
		if (impl != null) impl.handleStrikeClashHold(active, x, y, z, yaw);
	}

	public static void handleTriggerAnimationPacket(UUID playerUUID, TriggerAnimationS2C.AnimationType animationType, int variant, int entityId, String stringPayload) {
		if (impl != null) impl.handleTriggerAnimationPacket(playerUUID, animationType, variant, entityId, stringPayload);
	}

	public static void handleKnockbackFlightPacket(double x, double y, double z) {
		if (impl != null) impl.handleKnockbackFlightPacket(x, y, z);
	}

	public static void handleMeleeAnimationPacket(int entityId, String animationName, boolean isOffhand, float speedMultiplier) {
		if (impl != null) impl.handleMeleeAnimationPacket(entityId, animationName, isOffhand, speedMultiplier);
	}

	public static void handleRaidMusic(String soundId) {
		if (impl != null) impl.handleRaidMusic(soundId);
	}

}
