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
 * The client-side packet-handling API (issue HexaHexes/dragonminez#111).
 *
 * <p>The S2C handler bodies live in the client tree (they drive screens, HUDs,
 * renderers and animation state), so the shared {@code ClientPacketHandler} facade
 * delegates to the implementation registered by the node's client init. On a
 * dedicated server - or on a fabric client before its client port registers an
 * implementation - no implementation is present and the facade no-ops.
 */
public interface ClientPacketHandlerApi {
	void handleOpenITMenu(List<com.dragonminez.common.network.ITTargetEntry> entries);
	void handleMinigameStart(com.dragonminez.common.network.S2C.MinigameStartS2C message);
	void handleOpenMinigame(String minigameId);
	void handleMinigameResult(com.dragonminez.common.network.S2C.MinigameResultS2C message);
	void handleReviveTargets(List<com.dragonminez.common.network.S2C.ReviveTargetsS2C.Entry> entries);
	void handleStatsSyncPacket(int playerId, CompoundTag nbt);
	void handleStatsDeltaPacket(int playerId, CompoundTag nbt);
	void handleSkinPixelsSync(int playerId, CompoundTag tag);
	void handleTechniqueChargeSync(int playerId, float percent, boolean charging);
	void handleBeamClashState(BeamClashStateS2C msg);
	void handleOpenRecustomizePacket();
	void handleOpenWishScreen(int entityId, String screenId, int wishCount, net.minecraft.world.entity.player.Player player);
	void handleOpenQuestNpcDialoguePacket(OpenQuestNPCDialogueS2C msg);
	void handleDialogueNodePacket(OpenDialogueNodeS2C msg);
	void handleDialogueResult(DialogueResultS2C msg);
	void handleStoryToastPacket(StoryToastS2C message);
	void handlePartyInviteToastPacket(String inviterName);
	void handleQuestActionFeedback(Component message);
	void handlePlayerAnimationsSyncPacket(UUID playerUUID, boolean isFlying);
	void handleRadarSyncPacket(List<BlockPos> earthPositions, List<BlockPos> namekPositions, Map<String, List<BlockPos>> positionsBySet);
	void handleDragonSky(ResourceLocation dimension, boolean active);
	void handleDebugFile(String playerName, String text);
	void handleConfigSyncCommitted();
	void handleSilentDamage(float amount);
	void handleStrikeRush(int playerId, int ticks, int targetId, boolean connected);
	void handleStrikeCinematic(boolean active, int attackerId, int victimId);
	void handleStrikeClashHold(boolean active, double x, double y, double z, float yaw);
	void handleTriggerAnimationPacket(UUID playerUUID, TriggerAnimationS2C.AnimationType animationType, int variant, int entityId, String stringPayload);
	void handleKnockbackFlightPacket(double x, double y, double z);
	void handleMeleeAnimationPacket(int entityId, String animationName, boolean isOffhand, float speedMultiplier);
	void handleRaidMusic(String soundId);
}
