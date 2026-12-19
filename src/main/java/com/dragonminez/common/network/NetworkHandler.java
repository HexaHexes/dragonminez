package com.dragonminez.common.network;

import com.dragonminez.Reference;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;

import com.dragonminez.common.network.C2S.*;
import com.dragonminez.common.network.S2C.*;

import java.util.ServiceLoader;

public class NetworkHandler {

	private static NetworkTransport transport;
	private static int packetId = 0;
	private static final int NETWORK_REVISION = 1;

	private static int id() {
		return packetId++;
	}

	public static String protocolVersion() {
		return Reference.VERSION + "+" + NETWORK_REVISION + "-" + NetworkFingerprint.get();
	}

	/**
	 * Populates the shared packet table and wires the node's transport onto it. The
	 * transport implementation is discovered through {@code ServiceLoader} - each node's
	 * own source tree ships exactly one (the forge node's wraps a SimpleChannel with the
	 * protocol handshake, the fabric node's registers play-networking receivers) - so the
	 * shared sources never import loader classes (issue HexaHexes/dragonminez#111).
	 */
	public static void register() {
		populate();

		NetworkTransport wired = ServiceLoader.load(NetworkTransport.class).findFirst()
				.orElseThrow(() -> new IllegalStateException(
						"No NetworkTransport on the classpath - the node's glue sources are missing"));
		wired.setup();
		transport = wired;
		NetworkTransports.set(wired);
	}

	private static NetworkTransport transport() {
		if (transport == null) {
			register();
		}
		return transport;
	}

	/** Populates the loader-agnostic packet table; every loader walks this. */
	private static void populate() {

		/*
		  CLIENT -> SERVER
		 */
		PacketTable.messageBuilder(CreateCharacterC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(CreateCharacterC2S::decode)
				.encoder(CreateCharacterC2S::encode)
				.consumerMainThread(CreateCharacterC2S::handle)
				.add();

		PacketTable.messageBuilder(UpdateStatC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(UpdateStatC2S::decode)
				.encoder(UpdateStatC2S::encode)
				.consumerMainThread(UpdateStatC2S::handle)
				.add();

		PacketTable.messageBuilder(IncreaseStatC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(IncreaseStatC2S::decode)
				.encoder(IncreaseStatC2S::encode)
				.consumerMainThread(IncreaseStatC2S::handle)
				.add();

		PacketTable.messageBuilder(UpdateSkillC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(UpdateSkillC2S::new)
				.encoder(UpdateSkillC2S::encode)
				.consumerMainThread(UpdateSkillC2S::handle)
				.add();

		PacketTable.messageBuilder(QuestActionC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(QuestActionC2S::new)
				.encoder(QuestActionC2S::encode)
				.consumerMainThread(QuestActionC2S::handle)
				.add();

		PacketTable.messageBuilder(ClaimQuestRewardC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(ClaimQuestRewardC2S::new)
				.encoder(ClaimQuestRewardC2S::encode)
				.consumerMainThread(ClaimQuestRewardC2S::handle)
				.add();

		PacketTable.messageBuilder(ClaimAllQuestRewardsC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(ClaimAllQuestRewardsC2S::new)
				.encoder(ClaimAllQuestRewardsC2S::encode)
				.consumerMainThread(ClaimAllQuestRewardsC2S::handle)
				.add();

		PacketTable.messageBuilder(UnlockSagaC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(UnlockSagaC2S::new)
				.encoder(UnlockSagaC2S::encode)
				.consumerMainThread(UnlockSagaC2S::handle)
				.add();

		PacketTable.messageBuilder(GrantWishC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(GrantWishC2S::decode)
				.encoder(GrantWishC2S::encode)
				.consumerMainThread(GrantWishC2S::handle)
				.add();

		PacketTable.messageBuilder(TravelToPlanetC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(TravelToPlanetC2S::decode)
				.encoder(TravelToPlanetC2S::encode)
				.consumerMainThread(TravelToPlanetC2S::handle)
				.add();

		PacketTable.messageBuilder(SwitchActionC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(SwitchActionC2S::new)
				.encoder(SwitchActionC2S::encode)
				.consumerMainThread(SwitchActionC2S::handle)
				.add();

		PacketTable.messageBuilder(ExecuteActionC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(ExecuteActionC2S::new)
				.encoder(ExecuteActionC2S::encode)
				.consumerMainThread(ExecuteActionC2S::handle)
				.add();

		PacketTable.messageBuilder(SetReleaseLimitC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(SetReleaseLimitC2S::new)
				.encoder(SetReleaseLimitC2S::encode)
				.consumerMainThread(SetReleaseLimitC2S::handle)
				.add();

		PacketTable.messageBuilder(SetFlightSpeedLimitC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(SetFlightSpeedLimitC2S::new)
				.encoder(SetFlightSpeedLimitC2S::encode)
				.consumerMainThread(SetFlightSpeedLimitC2S::handle)
				.add();

		PacketTable.messageBuilder(SelectFormC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(SelectFormC2S::new)
				.encoder(SelectFormC2S::encode)
				.consumerMainThread(SelectFormC2S::handle)
				.add();

		PacketTable.messageBuilder(SelectKiWeaponC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(SelectKiWeaponC2S::new)
				.encoder(SelectKiWeaponC2S::encode)
				.consumerMainThread(SelectKiWeaponC2S::handle)
				.add();

		PacketTable.messageBuilder(UpdateCustomHairC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(UpdateCustomHairC2S::decode)
				.encoder(UpdateCustomHairC2S::encode)
				.consumerMainThread(UpdateCustomHairC2S::handle)
				.add();

		PacketTable.messageBuilder(StatsSyncC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(StatsSyncC2S::decode)
				.encoder(StatsSyncC2S::encode)
				.consumerMainThread(StatsSyncC2S::handle)
				.add();

		PacketTable.messageBuilder(FlyToggleC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(FlyToggleC2S::decode)
				.encoder(FlyToggleC2S::encode)
				.consumerMainThread(FlyToggleC2S::handle)
				.add();

		PacketTable.messageBuilder(FlightModeC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(FlightModeC2S::decode)
				.encoder(FlightModeC2S::encode)
				.consumerMainThread(FlightModeC2S::handle)
				.add();

		PacketTable.messageBuilder(CombatFlyImpulseC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(CombatFlyImpulseC2S::decode)
				.encoder(CombatFlyImpulseC2S::encode)
				.consumerMainThread(CombatFlyImpulseC2S::handle)
				.add();

		PacketTable.messageBuilder(DashC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(DashC2S::new)
				.encoder(DashC2S::encode)
				.consumerMainThread(DashC2S::handle)
				.add();

		PacketTable.messageBuilder(KiBlastC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(KiBlastC2S::new)
				.encoder(KiBlastC2S::encode)
				.consumerMainThread(KiBlastC2S::handle)
				.add();

		PacketTable.messageBuilder(NPCActionC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(NPCActionC2S::new)
				.encoder(NPCActionC2S::toBytes)
				.consumerMainThread(NPCActionC2S::handle)
				.add();

		PacketTable.messageBuilder(TrainingRewardC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(TrainingRewardC2S::new)
				.encoder(TrainingRewardC2S::toBytes)
				.consumerMainThread(TrainingRewardC2S::handle)
				.add();

		PacketTable.messageBuilder(TrainingAnimationC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(TrainingAnimationC2S::new)
				.encoder(TrainingAnimationC2S::toBytes)
				.consumerMainThread(TrainingAnimationC2S::handle)
				.add();

		PacketTable.messageBuilder(SummonPlayerShadowDummyC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(SummonPlayerShadowDummyC2S::new)
				.encoder(SummonPlayerShadowDummyC2S::toBytes)
				.consumerMainThread(SummonPlayerShadowDummyC2S::handle)
				.add();

		PacketTable.messageBuilder(UpdateCharacterC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(UpdateCharacterC2S::decode)
				.encoder(UpdateCharacterC2S::encode)
				.consumerMainThread(UpdateCharacterC2S::handle)
				.add();

		PacketTable.messageBuilder(SetTrackedQuestC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(SetTrackedQuestC2S::new)
				.encoder(SetTrackedQuestC2S::encode)
				.consumerMainThread(SetTrackedQuestC2S::handle)
				.add();

		PacketTable.messageBuilder(SetStoryDifficultyC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(SetStoryDifficultyC2S::new)
				.encoder(SetStoryDifficultyC2S::encode)
				.consumerMainThread(SetStoryDifficultyC2S::handle)
				.add();

		PacketTable.messageBuilder(CreatePartyC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(CreatePartyC2S::new)
				.encoder(CreatePartyC2S::encode)
				.consumerMainThread(CreatePartyC2S::handle)
				.add();

		PacketTable.messageBuilder(InvitePartyMemberC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(InvitePartyMemberC2S::new)
				.encoder(InvitePartyMemberC2S::encode)
				.consumerMainThread(InvitePartyMemberC2S::handle)
				.add();

		PacketTable.messageBuilder(AcceptPartyInviteC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(AcceptPartyInviteC2S::new)
				.encoder(AcceptPartyInviteC2S::encode)
				.consumerMainThread(AcceptPartyInviteC2S::handle)
				.add();

		PacketTable.messageBuilder(RejectPartyInviteC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(RejectPartyInviteC2S::new)
				.encoder(RejectPartyInviteC2S::encode)
				.consumerMainThread(RejectPartyInviteC2S::handle)
				.add();

		PacketTable.messageBuilder(LeavePartyC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(LeavePartyC2S::new)
				.encoder(LeavePartyC2S::encode)
				.consumerMainThread(LeavePartyC2S::handle)
				.add();

		PacketTable.messageBuilder(SokidanControlC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(SokidanControlC2S::new)
				.encoder(SokidanControlC2S::toBytes)
				.consumerMainThread(SokidanControlC2S::handle)
				.add();

		PacketTable.messageBuilder(EquipTechniqueC2S.class,  id(), PacketTable.Direction.TO_SERVER)
				.decoder(EquipTechniqueC2S::new)
				.encoder(EquipTechniqueC2S::toBytes)
				.consumerMainThread(EquipTechniqueC2S::handle)
				.add();

		PacketTable.messageBuilder(CreateTechniqueC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(CreateTechniqueC2S::new)
				.encoder(CreateTechniqueC2S::toBytes)
				.consumerMainThread(CreateTechniqueC2S::handle)
				.add();

		PacketTable.messageBuilder(UpgradeTechniqueC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(UpgradeTechniqueC2S::new)
				.encoder(UpgradeTechniqueC2S::toBytes)
				.consumerMainThread(UpgradeTechniqueC2S::handle)
				.add();

		PacketTable.messageBuilder(ImportTechniqueC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(ImportTechniqueC2S::new)
				.encoder(ImportTechniqueC2S::toBytes)
				.consumerMainThread(ImportTechniqueC2S::handle)
				.add();

		PacketTable.messageBuilder(SelectTechniqueSlotC2S.class,  id(), PacketTable.Direction.TO_SERVER)
				.decoder(SelectTechniqueSlotC2S::new)
				.encoder(SelectTechniqueSlotC2S::toBytes)
				.consumerMainThread(SelectTechniqueSlotC2S::handle)
				.add();

		PacketTable.messageBuilder(TechniqueChargeC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(TechniqueChargeC2S::new)
				.encoder(TechniqueChargeC2S::toBytes)
				.consumerMainThread(TechniqueChargeC2S::handle)
				.add();

		PacketTable.messageBuilder(com.dragonminez.common.network.C2S.StrikeAttackC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(com.dragonminez.common.network.C2S.StrikeAttackC2S::new)
				.encoder(com.dragonminez.common.network.C2S.StrikeAttackC2S::toBytes)
				.consumerMainThread(com.dragonminez.common.network.C2S.StrikeAttackC2S::handle)
				.add();

		PacketTable.messageBuilder(CombatAttackRequestC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(CombatAttackRequestC2S::new)
				.encoder(CombatAttackRequestC2S::encode)
				.consumerNetworkThread(CombatAttackRequestC2S::handle)
				.add();

		PacketTable.messageBuilder(DamageCurioC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(DamageCurioC2S::new)
				.encoder(DamageCurioC2S::toBytes)
				.consumerMainThread(DamageCurioC2S::handle)
				.add();

		PacketTable.messageBuilder(InstantTransmissionTapC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(InstantTransmissionTapC2S::new)
				.encoder(InstantTransmissionTapC2S::toBytes)
				.consumerMainThread(InstantTransmissionTapC2S::handle)
				.add();

		PacketTable.messageBuilder(InstantTransmissionTravelC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(InstantTransmissionTravelC2S::new)
				.encoder(InstantTransmissionTravelC2S::toBytes)
				.consumerMainThread(InstantTransmissionTravelC2S::handle)
				.add();

		PacketTable.messageBuilder(InstantTransmissionTravelToPlayerC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(InstantTransmissionTravelToPlayerC2S::new)
				.encoder(InstantTransmissionTravelToPlayerC2S::toBytes)
				.consumerMainThread(InstantTransmissionTravelToPlayerC2S::handle)
				.add();

		PacketTable.messageBuilder(RequestITTargetsC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(RequestITTargetsC2S::new)
				.encoder(RequestITTargetsC2S::encode)
				.consumerMainThread(RequestITTargetsC2S::handle)
				.add();

		PacketTable.messageBuilder(DeleteMasterC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(DeleteMasterC2S::new)
				.encoder(DeleteMasterC2S::toBytes)
				.consumerMainThread(DeleteMasterC2S::handle)
				.add();

		PacketTable.messageBuilder(DeleteTechniqueC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(DeleteTechniqueC2S::new)
				.encoder(DeleteTechniqueC2S::toBytes)
				.consumerMainThread(DeleteTechniqueC2S::handle)
				.add();

		PacketTable.messageBuilder(BeamClashInputC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(BeamClashInputC2S::new)
				.encoder(BeamClashInputC2S::toBytes)
				.consumerMainThread(BeamClashInputC2S::handle)
				.add();

		PacketTable.messageBuilder(GravityDeviceUpdateC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(GravityDeviceUpdateC2S::new)
				.encoder(GravityDeviceUpdateC2S::encode)
				.consumerMainThread(GravityDeviceUpdateC2S::handle)
				.add();

		PacketTable.messageBuilder(DynamicGrowthToggleC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(DynamicGrowthToggleC2S::new)
				.encoder(DynamicGrowthToggleC2S::encode)
				.consumerMainThread(DynamicGrowthToggleC2S::handle)
				.add();

		PacketTable.messageBuilder(EvasionCastC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(EvasionCastC2S::new)
				.encoder(EvasionCastC2S::toBytes)
				.consumerMainThread(EvasionCastC2S::handle)
				.add();

		/*
		  SERVER -> CLIENT
		 */
		PacketTable.messageBuilder(StatsSyncS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(StatsSyncS2C::decode)
				.encoder(StatsSyncS2C::encode)
				.consumerMainThread(StatsSyncS2C::handle)
				.add();

		PacketTable.messageBuilder(ResourceSyncS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(ResourceSyncS2C::decode)
				.encoder(ResourceSyncS2C::encode)
				.consumerMainThread(ResourceSyncS2C::handle)
				.add();

		PacketTable.messageBuilder(ProgressionSyncS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(ProgressionSyncS2C::decode)
				.encoder(ProgressionSyncS2C::encode)
				.consumerMainThread(ProgressionSyncS2C::handle)
				.add();

		PacketTable.messageBuilder(com.dragonminez.common.network.S2C.TechniqueChargeSyncS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(com.dragonminez.common.network.S2C.TechniqueChargeSyncS2C::decode)
				.encoder(com.dragonminez.common.network.S2C.TechniqueChargeSyncS2C::encode)
				.consumerMainThread(com.dragonminez.common.network.S2C.TechniqueChargeSyncS2C::handle)
				.add();

		PacketTable.messageBuilder(AppearanceSyncS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(AppearanceSyncS2C::decode)
				.encoder(AppearanceSyncS2C::encode)
				.consumerMainThread(AppearanceSyncS2C::handle)
				.add();

		PacketTable.messageBuilder(PlayerAnimationsSync.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(PlayerAnimationsSync::new)
				.encoder(PlayerAnimationsSync::encode)
				.consumerMainThread(PlayerAnimationsSync::handle)
				.add();

		PacketTable.messageBuilder(SyncServerConfigS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(SyncServerConfigS2C::new)
				.encoder(SyncServerConfigS2C::encode)
				.consumerMainThread(SyncServerConfigS2C::handle)
				.add();

		PacketTable.messageBuilder(OpenQuestNPCDialogueS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(OpenQuestNPCDialogueS2C::new)
				.encoder(OpenQuestNPCDialogueS2C::encode)
				.consumerMainThread(OpenQuestNPCDialogueS2C::handle)
				.add();

		PacketTable.messageBuilder(SyncWishesS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(SyncWishesS2C::new)
				.encoder(SyncWishesS2C::encode)
				.consumerMainThread(SyncWishesS2C::handle)
				.add();

		PacketTable.messageBuilder(SyncQuestRegistryS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(SyncQuestRegistryS2C::new)
				.encoder(SyncQuestRegistryS2C::encode)
				.consumerMainThread(SyncQuestRegistryS2C::handle)
				.add();

		PacketTable.messageBuilder(RadarSyncS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(RadarSyncS2C::decode)
				.encoder(RadarSyncS2C::encode)
				.consumerMainThread(RadarSyncS2C::handle)
				.add();

		PacketTable.messageBuilder(TriggerAnimationS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(TriggerAnimationS2C::new)
				.encoder(TriggerAnimationS2C::encode)
				.consumerMainThread(TriggerAnimationS2C::handle)
				.add();

		PacketTable.messageBuilder(OpenRecustomizeS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(OpenRecustomizeS2C::new)
				.encoder(OpenRecustomizeS2C::encode)
				.consumerMainThread(OpenRecustomizeS2C::handle)
				.add();

		PacketTable.messageBuilder(StoryToastS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(StoryToastS2C::decode)
				.encoder(StoryToastS2C::encode)
				.consumerMainThread(StoryToastS2C::handle)
				.add();

		PacketTable.messageBuilder(SagaTitleCardS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(SagaTitleCardS2C::decode)
				.encoder(SagaTitleCardS2C::encode)
				.consumerMainThread(SagaTitleCardS2C::handle)
				.add();

		PacketTable.messageBuilder(OpenDialogueNodeS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(OpenDialogueNodeS2C::decode)
				.encoder(OpenDialogueNodeS2C::encode)
				.consumerMainThread(OpenDialogueNodeS2C::handle)
				.add();

		PacketTable.messageBuilder(DialogueChoiceC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(DialogueChoiceC2S::decode)
				.encoder(DialogueChoiceC2S::encode)
				.consumerMainThread(DialogueChoiceC2S::handle)
				.add();

		PacketTable.messageBuilder(PartyInviteToastS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(PartyInviteToastS2C::new)
				.encoder(PartyInviteToastS2C::encode)
				.consumerMainThread(PartyInviteToastS2C::handle)
				.add();

		PacketTable.messageBuilder(QuestActionFeedbackS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(QuestActionFeedbackS2C::new)
				.encoder(QuestActionFeedbackS2C::encode)
				.consumerMainThread(QuestActionFeedbackS2C::handle)
				.add();

		PacketTable.messageBuilder(SyncWeaponRegistryS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(SyncWeaponRegistryS2C::new)
				.encoder(SyncWeaponRegistryS2C::encode)
				.consumerMainThread(SyncWeaponRegistryS2C::handle)
				.add();

		PacketTable.messageBuilder(MeleeAnimationS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(MeleeAnimationS2C::new)
				.encoder(MeleeAnimationS2C::encode)
				.consumerMainThread(MeleeAnimationS2C::handle)
				.add();

		PacketTable.messageBuilder(TriggerImpactFrameS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(TriggerImpactFrameS2C::new)
				.encoder(TriggerImpactFrameS2C::encode)
				.consumerMainThread(TriggerImpactFrameS2C::handle)
				.add();

		PacketTable.messageBuilder(TaiyokenBlindS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(TaiyokenBlindS2C::new)
				.encoder(TaiyokenBlindS2C::encode)
				.consumerMainThread(TaiyokenBlindS2C::handle)
				.add();

		PacketTable.messageBuilder(SyncSpacePodDestinationsS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(SyncSpacePodDestinationsS2C::new)
				.encoder(SyncSpacePodDestinationsS2C::encode)
				.consumerMainThread(SyncSpacePodDestinationsS2C::handle)
				.add();

		PacketTable.messageBuilder(TechniqueImportResultS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(TechniqueImportResultS2C::new)
				.encoder(TechniqueImportResultS2C::encode)
				.consumerMainThread(TechniqueImportResultS2C::handle)
				.add();

		PacketTable.messageBuilder(BeamClashStateS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(BeamClashStateS2C::decode)
				.encoder(BeamClashStateS2C::encode)
				.consumerMainThread(BeamClashStateS2C::handle)
				.add();

		PacketTable.messageBuilder(OpenITMenuS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(OpenITMenuS2C::new)
				.encoder(OpenITMenuS2C::encode)
				.consumerMainThread(OpenITMenuS2C::handle)
				.add();

		PacketTable.messageBuilder(GravityZoneSyncS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(GravityZoneSyncS2C::new)
				.encoder(GravityZoneSyncS2C::encode)
				.consumerMainThread(GravityZoneSyncS2C::handle)
				.add();

		PacketTable.messageBuilder(KnockbackFlightS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(KnockbackFlightS2C::new)
				.encoder(KnockbackFlightS2C::encode)
				.consumerMainThread(KnockbackFlightS2C::handle)
				.add();

		PacketTable.messageBuilder(RageScreamVfxS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(RageScreamVfxS2C::new)
				.encoder(RageScreamVfxS2C::encode)
				.consumerMainThread(RageScreamVfxS2C::handle)
				.add();

		PacketTable.messageBuilder(RacialDataSyncS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(RacialDataSyncS2C::decode)
				.encoder(RacialDataSyncS2C::encode)
				.consumerMainThread(RacialDataSyncS2C::handle)
				.add();

		PacketTable.messageBuilder(RacialRequestS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(RacialRequestS2C::new)
				.encoder(RacialRequestS2C::encode)
				.consumerMainThread(RacialRequestS2C::handle)
				.add();

		PacketTable.messageBuilder(RacialRequestReplyC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(RacialRequestReplyC2S::new)
				.encoder(RacialRequestReplyC2S::encode)
				.consumerMainThread(RacialRequestReplyC2S::handle)
				.add();

		PacketTable.messageBuilder(RacialSlotActionC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(RacialSlotActionC2S::new)
				.encoder(RacialSlotActionC2S::encode)
				.consumerMainThread(RacialSlotActionC2S::handle)
				.add();

		PacketTable.messageBuilder(NamekRegenC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(NamekRegenC2S::new)
				.encoder(NamekRegenC2S::encode)
				.consumerMainThread(NamekRegenC2S::handle)
				.add();

		PacketTable.messageBuilder(RacialSecondaryActionC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(RacialSecondaryActionC2S::new)
				.encoder(RacialSecondaryActionC2S::encode)
				.consumerMainThread(RacialSecondaryActionC2S::handle)
				.add();

		PacketTable.messageBuilder(RaidMusicS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(RaidMusicS2C::new)
				.encoder(RaidMusicS2C::encode)
				.consumerMainThread(RaidMusicS2C::handle)
				.add();

		PacketTable.messageBuilder(TournamentPackets.OpenBracketS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(TournamentPackets.OpenBracketS2C::decode)
				.encoder(TournamentPackets.OpenBracketS2C::encode)
				.consumerMainThread(TournamentPackets.OpenBracketS2C::handle)
				.add();

		PacketTable.messageBuilder(TournamentPackets.PhaseS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(TournamentPackets.PhaseS2C::decode)
				.encoder(TournamentPackets.PhaseS2C::encode)
				.consumerMainThread(TournamentPackets.PhaseS2C::handle)
				.add();

		PacketTable.messageBuilder(com.dragonminez.common.network.TournamentPackets.ActionC2S.class, id(),
						PacketTable.Direction.TO_SERVER)
				.decoder(com.dragonminez.common.network.TournamentPackets.ActionC2S::new)
				.encoder(com.dragonminez.common.network.TournamentPackets.ActionC2S::encode)
				.consumerMainThread(com.dragonminez.common.network.TournamentPackets.ActionC2S::handle)
				.add();

		PacketTable.messageBuilder(PartyPackets.RequestStatsC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(PartyPackets.RequestStatsC2S::new)
				.encoder(PartyPackets.RequestStatsC2S::encode)
				.consumerMainThread(PartyPackets.RequestStatsC2S::handle)
				.add();

		PacketTable.messageBuilder(PartyPackets.StatsS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(PartyPackets.StatsS2C::decode)
				.encoder(PartyPackets.StatsS2C::encode)
				.consumerMainThread(PartyPackets.StatsS2C::handle)
				.add();

		PacketTable.messageBuilder(KiBurstVfxS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(KiBurstVfxS2C::new)
				.encoder(KiBurstVfxS2C::encode)
				.consumerMainThread(KiBurstVfxS2C::handle)
				.add();

		PacketTable.messageBuilder(AuraModeC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(AuraModeC2S::new)
				.encoder(AuraModeC2S::encode)
				.consumerMainThread(AuraModeC2S::handle)
				.add();

		PacketTable.messageBuilder(ShockwaveVfxS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(ShockwaveVfxS2C::new)
				.encoder(ShockwaveVfxS2C::encode)
				.consumerMainThread(ShockwaveVfxS2C::handle)
				.add();

		PacketTable.messageBuilder(ClawSlashVfxS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(ClawSlashVfxS2C::new)
				.encoder(ClawSlashVfxS2C::encode)
				.consumerMainThread(ClawSlashVfxS2C::handle)
				.add();

		PacketTable.messageBuilder(ImpactBurstVfxS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(ImpactBurstVfxS2C::new)
				.encoder(ImpactBurstVfxS2C::encode)
				.consumerMainThread(ImpactBurstVfxS2C::handle)
				.add();

		PacketTable.messageBuilder(AfterimageVfxS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(AfterimageVfxS2C::new)
				.encoder(AfterimageVfxS2C::encode)
				.consumerMainThread(AfterimageVfxS2C::handle)
				.add();

		PacketTable.messageBuilder(PartyPackets.HudSyncS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(PartyPackets.HudSyncS2C::decode)
				.encoder(PartyPackets.HudSyncS2C::encode)
				.consumerMainThread(PartyPackets.HudSyncS2C::handle)
				.add();

		PacketTable.messageBuilder(BossTelegraphS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(BossTelegraphS2C::new)
				.encoder(BossTelegraphS2C::encode)
				.consumerMainThread(BossTelegraphS2C::handle)
				.add();

		PacketTable.messageBuilder(WorldBossStateS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(WorldBossStateS2C::new)
				.encoder(WorldBossStateS2C::encode)
				.consumerMainThread(WorldBossStateS2C::handle)
				.add();

		PacketTable.messageBuilder(DimensionalFistS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(DimensionalFistS2C::new)
				.encoder(DimensionalFistS2C::encode)
				.consumerMainThread(DimensionalFistS2C::handle)
				.add();

		PacketTable.messageBuilder(DimensionalShatterS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(DimensionalShatterS2C::new)
				.encoder(DimensionalShatterS2C::encode)
				.consumerMainThread(DimensionalShatterS2C::handle)
				.add();

		PacketTable.messageBuilder(SwordSlashS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(SwordSlashS2C::new)
				.encoder(SwordSlashS2C::encode)
				.consumerMainThread(SwordSlashS2C::handle)
				.add();

		PacketTable.messageBuilder(WorldBossContributionS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(WorldBossContributionS2C::new)
				.encoder(WorldBossContributionS2C::encode)
				.consumerMainThread(WorldBossContributionS2C::handle)
				.add();

		PacketTable.messageBuilder(WorldBossPlayerStateS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(WorldBossPlayerStateS2C::new)
				.encoder(WorldBossPlayerStateS2C::encode)
				.consumerMainThread(WorldBossPlayerStateS2C::handle)
				.add();

		PacketTable.messageBuilder(WorldBossResultsS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(WorldBossResultsS2C::new)
				.encoder(WorldBossResultsS2C::encode)
				.consumerMainThread(WorldBossResultsS2C::handle)
				.add();

		PacketTable.messageBuilder(WorldBossReviveC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(WorldBossReviveC2S::new)
				.encoder(WorldBossReviveC2S::encode)
				.consumerMainThread(WorldBossReviveC2S::handle)
				.add();

		PacketTable.messageBuilder(TournamentPackets.RivalS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(TournamentPackets.RivalS2C::decode)
				.encoder(TournamentPackets.RivalS2C::encode)
				.consumerMainThread(TournamentPackets.RivalS2C::handle)
				.add();

		PacketTable.messageBuilder(TriBeamPackets.FollowUpWindowS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(TriBeamPackets.FollowUpWindowS2C::decode)
				.encoder(TriBeamPackets.FollowUpWindowS2C::encode)
				.consumerMainThread(TriBeamPackets.FollowUpWindowS2C::handle)
				.add();

		PacketTable.messageBuilder(TriBeamPackets.FollowUpC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(TriBeamPackets.FollowUpC2S::decode)
				.encoder(TriBeamPackets.FollowUpC2S::encode)
				.consumerMainThread(TriBeamPackets.FollowUpC2S::handle)
				.add();

		PacketTable.messageBuilder(RequestReviveTargetsC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(RequestReviveTargetsC2S::new)
				.encoder(RequestReviveTargetsC2S::encode)
				.consumerMainThread(RequestReviveTargetsC2S::handle)
				.add();

		PacketTable.messageBuilder(ReviveTargetsS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(ReviveTargetsS2C::new)
				.encoder(ReviveTargetsS2C::encode)
				.consumerMainThread(ReviveTargetsS2C::handle)
				.add();

		PacketTable.messageBuilder(MinigameStartC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(MinigameStartC2S::new)
				.encoder(MinigameStartC2S::encode)
				.consumerMainThread(MinigameStartC2S::handle)
				.add();

		PacketTable.messageBuilder(MinigameInputC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(MinigameInputC2S::new)
				.encoder(MinigameInputC2S::encode)
				.consumerMainThread(MinigameInputC2S::handle)
				.add();

		PacketTable.messageBuilder(MinigameStartS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(MinigameStartS2C::new)
				.encoder(MinigameStartS2C::encode)
				.consumerMainThread(MinigameStartS2C::handle)
				.add();

		PacketTable.messageBuilder(MinigameResultS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(MinigameResultS2C::new)
				.encoder(MinigameResultS2C::encode)
				.consumerMainThread(MinigameResultS2C::handle)
				.add();

		PacketTable.messageBuilder(OpenMinigameS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(OpenMinigameS2C::new)
				.encoder(OpenMinigameS2C::encode)
				.consumerMainThread(OpenMinigameS2C::handle)
				.add();

		PacketTable.messageBuilder(UpdateSkinPixelsC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(UpdateSkinPixelsC2S::decode)
				.encoder(UpdateSkinPixelsC2S::encode)
				.consumerMainThread(UpdateSkinPixelsC2S::handle)
				.add();

		PacketTable.messageBuilder(SkinPixelsSyncS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(SkinPixelsSyncS2C::decode)
				.encoder(SkinPixelsSyncS2C::encode)
				.consumerMainThread(SkinPixelsSyncS2C::handle)
				.add();

		PacketTable.messageBuilder(DialogueResultS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(DialogueResultS2C::new)
				.encoder(DialogueResultS2C::encode)
				.consumerMainThread(DialogueResultS2C::handle)
				.add();

		PacketTable.messageBuilder(DragonSkyS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(DragonSkyS2C::new)
				.encoder(DragonSkyS2C::encode)
				.consumerMainThread(DragonSkyS2C::handle)
				.add();

		PacketTable.messageBuilder(BossVfxPackets.LaneTelegraphS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(BossVfxPackets.LaneTelegraphS2C::new)
				.encoder(BossVfxPackets.LaneTelegraphS2C::encode)
				.consumerMainThread(BossVfxPackets.LaneTelegraphS2C::handle)
				.add();

		PacketTable.messageBuilder(BossVfxPackets.GaleS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(BossVfxPackets.GaleS2C::new)
				.encoder(BossVfxPackets.GaleS2C::encode)
				.consumerMainThread(BossVfxPackets.GaleS2C::handle)
				.add();

		PacketTable.messageBuilder(FlightModeLockC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(FlightModeLockC2S::decode)
				.encoder(FlightModeLockC2S::encode)
				.consumerMainThread(FlightModeLockC2S::handle)
				.add();

		PacketTable.messageBuilder(MeleeAttackStartC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(MeleeAttackStartC2S::new)
				.encoder(MeleeAttackStartC2S::encode)
				.consumerNetworkThread(MeleeAttackStartC2S::handle)
				.add();

		PacketTable.messageBuilder(ReserveFirstHotbarSlotC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(ReserveFirstHotbarSlotC2S::new)
				.encoder(ReserveFirstHotbarSlotC2S::encode)
				.consumerMainThread(ReserveFirstHotbarSlotC2S::handle)
				.add();

		PacketTable.messageBuilder(SilentDamageS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(SilentDamageS2C::new)
				.encoder(SilentDamageS2C::encode)
				.consumerMainThread(SilentDamageS2C::handle)
				.add();

		PacketTable.messageBuilder(KiShareC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(KiShareC2S::new)
				.encoder(KiShareC2S::encode)
				.consumerMainThread(KiShareC2S::handle)
				.add();

		PacketTable.messageBuilder(StrikeRushS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(StrikeRushS2C::new)
				.encoder(StrikeRushS2C::encode)
				.consumerMainThread(StrikeRushS2C::handle)
				.add();

		PacketTable.messageBuilder(StrikeClashHoldS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(StrikeClashHoldS2C::new)
				.encoder(StrikeClashHoldS2C::encode)
				.consumerMainThread(StrikeClashHoldS2C::handle)
				.add();

		PacketTable.messageBuilder(KickPartyMemberC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(KickPartyMemberC2S::new)
				.encoder(KickPartyMemberC2S::encode)
				.consumerMainThread(KickPartyMemberC2S::handle)
				.add();

		PacketTable.messageBuilder(DebugFileS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(DebugFileS2C::new)
				.encoder(DebugFileS2C::encode)
				.consumerMainThread(DebugFileS2C::handle)
				.add();

		PacketTable.messageBuilder(VehicleFlightModeC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(VehicleFlightModeC2S::new)
				.encoder(VehicleFlightModeC2S::encode)
				.consumerMainThread(VehicleFlightModeC2S::handle)
				.add();

		PacketTable.messageBuilder(StatsDeltaS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(StatsDeltaS2C::decode)
				.encoder(StatsDeltaS2C::encode)
				.consumerMainThread(StatsDeltaS2C::handle)
				.add();

		PacketTable.messageBuilder(AssimilationVfxS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(AssimilationVfxS2C::new)
				.encoder(AssimilationVfxS2C::encode)
				.consumerMainThread(AssimilationVfxS2C::handle)
				.add();

		PacketTable.messageBuilder(InstantTransmissionVfxS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(InstantTransmissionVfxS2C::new)
				.encoder(InstantTransmissionVfxS2C::encode)
				.consumerMainThread(InstantTransmissionVfxS2C::handle)
				.add();

		PacketTable.messageBuilder(CandyVfxS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(CandyVfxS2C::new)
				.encoder(CandyVfxS2C::encode)
				.consumerMainThread(CandyVfxS2C::handle)
				.add();

		PacketTable.messageBuilder(KiBladeExtendS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(KiBladeExtendS2C::new)
				.encoder(KiBladeExtendS2C::encode)
				.consumerMainThread(KiBladeExtendS2C::handle)
				.add();

		PacketTable.messageBuilder(GumStruggleC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(GumStruggleC2S::new)
				.encoder(GumStruggleC2S::encode)
				.consumerMainThread(GumStruggleC2S::handle)
				.add();

		PacketTable.messageBuilder(VehicleSeatC2S.class, id(), PacketTable.Direction.TO_SERVER)
				.decoder(VehicleSeatC2S::new)
				.encoder(VehicleSeatC2S::encode)
				.consumerMainThread(VehicleSeatC2S::handle)
				.add();

		PacketTable.messageBuilder(StrikeCinematicS2C.class, id(), PacketTable.Direction.TO_CLIENT)
				.decoder(StrikeCinematicS2C::new)
				.encoder(StrikeCinematicS2C::encode)
				.consumerMainThread(StrikeCinematicS2C::handle)
				.add();
	}

	public static <MSG> void sendToServer(MSG message) {
		transport().sendToServer(message);
	}

	public static <MSG> void sendToPlayer(MSG message, ServerPlayer player) {
		transport().sendToPlayer(message, player);
		StatsDeltaSync.onSent(player, message, false);
	}

	public static <MSG> void sendToAllPlayers(MSG message) {
		transport().sendToAllPlayers(message);
	}

	public static <MSG> void sendToTrackingEntityAndSelf(MSG message, Entity entity) {
		if (entity instanceof ServerPlayer player) {
			Object trackerCopy = message instanceof StatsSyncS2C stats ? stats.forTrackers()
					: message instanceof ProgressionSyncS2C progression ? progression.forTrackers()
					: message instanceof StatsDeltaS2C delta ? delta.forTrackers() : null;
			if (trackerCopy != null) {
				transport().sendToPlayer(message, player);
				transport().sendToTrackingEntity(trackerCopy, player);
			} else {
				transport().sendToTrackingEntityAndSelf(message, player);
			}
			StatsDeltaSync.onSent(player, message, true);
			return;
		}
		transport().sendToTrackingEntityAndSelf(message, entity);
	}

	public static <MSG> void sendToTrackingEntity(MSG message, Entity entity) {
		transport().sendToTrackingEntity(message, entity);
	}
}
