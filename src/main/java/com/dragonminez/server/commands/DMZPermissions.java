package com.dragonminez.server.commands;

import com.dragonminez.Reference;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.level.ServerPlayer;

import java.util.ArrayList;
import java.util.List;

/**
 * The mod's command permission surface, loader-neutral (issue
 * HexaHexes/dragonminez#111).
 *
 * <p>The permission keys are string constants with their descriptions and
 * default grants carried alongside (the {@link PermissionDefinition} list the
 * node's permission implementation registers). The check itself goes through
 * the {@link Resolver} hook: the forge glue registers the
 * {@code PermissionAPI}-backed implementation from the mod constructor, the
 * fabric node's server port registers its equivalent, and with nothing
 * registered the check falls back to the vanilla op level - the honest
 * interim for a dedicated server without a permission mod.
 */
public class DMZPermissions {

	/** A permission key with its player-facing description and default grant. */
	public record PermissionDefinition(String key, String description, boolean defaultValue) {}

	private static final List<PermissionDefinition> DEFINITIONS = new ArrayList<>();

	/**
	 * The permission resolution hook: {@code true} when the node's permission
	 * system grants {@code key} to {@code player}.
	 */
	public interface Resolver {
		boolean has(ServerPlayer player, String key);
	}

	private static volatile Resolver resolver;

	/** Registers the node's permission implementation; called from the bootstrap. */
	public static void register(Resolver impl) {
		resolver = impl;
	}

	private static String register(String node, String description, boolean defaultValue) {
		String key = Reference.MOD_ID + ":" + node;
		DEFINITIONS.add(new PermissionDefinition(key, description, defaultValue));
		return key;
	}

	/** The key + description + default triples, in registration order, for the node's implementation to register. */
	public static List<PermissionDefinition> definitions() {
		return List.copyOf(DEFINITIONS);
	}

	// Admin (All)
	public static final String ADMIN = register("admin", "Grants all DragonMineZ permissions.", false);

	// Stats
	public static final String STATS_SET_SELF = register("dmzstats.set.self", "Allows setting your own stats.", false);
	public static final String STATS_SET_OTHERS = register("dmzstats.set.others", "Allows setting other players' stats.", false);
	public static final String STATS_ADD_SELF = register("dmzstats.add.self", "Allows adding to your own stats.", false);
	public static final String STATS_ADD_OTHERS = register("dmzstats.add.others", "Allows adding to other players' stats.", false);
	public static final String STATS_INFO_SELF = register("dmzstats.info.self", "Allows viewing your own stats.", true);
	public static final String STATS_INFO_OTHERS = register("dmzstats.info.others", "Allows viewing other players' stats.", false);
	public static final String STATS_RESET_SELF = register("dmzstats.reset.self", "Allows resetting your own stats.", false);
	public static final String STATS_RESET_OTHERS = register("dmzstats.reset.others", "Allows resetting other players' stats.", false);

	// Skills
	public static final String SKILLS_SET_SELF = register("dmzskill.set.self", "Allows setting your own skills.", false);
	public static final String SKILLS_SET_OTHERS = register("dmzskill.set.others", "Allows setting other players' skills.", false);
	public static final String SKILLS_ADD_SELF = register("dmzskill.add.self", "Allows adding skills to yourself.", false);
	public static final String SKILLS_ADD_OTHERS = register("dmzskill.add.others", "Allows adding skills to other players.", false);
	public static final String SKILLS_REMOVE_SELF = register("dmzskill.remove.self", "Allows removing your own skills.", false);
	public static final String SKILLS_REMOVE_OTHERS = register("dmzskill.remove.others", "Allows removing other players' skills.", false);
	public static final String SKILLS_LIST_SELF = register("dmzskill.list.self", "Allows listing your own skills.", true);
	public static final String SKILLS_LIST_OTHERS = register("dmzskill.list.others", "Allows listing other players' skills.", false);

	// Techniques
	public static final String TECH_ADD_SELF = register("dmztech.add.self", "Allows adding ki techniques to yourself.", false);
	public static final String TECH_ADD_OTHERS = register("dmztech.add.others", "Allows adding ki techniques to other players.", false);
	public static final String TECH_REMOVE_SELF = register("dmztech.remove.self", "Allows removing your own ki techniques.", false);
	public static final String TECH_REMOVE_OTHERS = register("dmztech.remove.others", "Allows removing ki techniques from other players.", false);
	public static final String TECH_LIST_SELF = register("dmztech.list.self", "Allows listing your own ki techniques.", true);
	public static final String TECH_LIST_OTHERS = register("dmztech.list.others", "Allows listing other players' ki techniques.", false);
	public static final String TECH_EXP_SELF = register("dmztech.experience.self", "Allows changing the experience of your own ki techniques.", false);
	public static final String TECH_EXP_OTHERS = register("dmztech.experience.others", "Allows changing the experience of other players' ki techniques.", false);

	// Technique cooldowns
	public static final String COOLDOWNS_SELF = register("dmzcooldowns.self", "Allows changing your own ki/strike technique cooldowns.", false);
	public static final String COOLDOWNS_OTHERS = register("dmzcooldowns.others", "Allows changing other players' ki/strike technique cooldowns.", false);

	// Bonus
	public static final String BONUS_ADD_SELF = register("dmzbonus.add.self", "Allows adding bonus stats to yourself.", false);
	public static final String BONUS_ADD_OTHERS = register("dmzbonus.add.others", "Allows adding bonus stats to other players.", false);
	public static final String BONUS_CLEAR_SELF = register("dmzbonus.clear.self", "Allows clearing your own bonus stats.", false);
	public static final String BONUS_CLEAR_OTHERS = register("dmzbonus.clear.others", "Allows clearing other players' bonus stats.", false);

	// Effects
	public static final String EFFECTS_GIVE_SELF = register("dmzeffect.give.self", "Allows giving effects to yourself.", false);
	public static final String EFFECTS_GIVE_OTHERS = register("dmzeffect.give.others", "Allows giving effects to other players.", false);
	public static final String EFFECTS_REMOVE_SELF = register("dmzeffect.remove.self", "Allows removing your own effects.", false);
	public static final String EFFECTS_REMOVE_OTHERS = register("dmzeffect.remove.others", "Allows removing other players' effects.", false);
	public static final String EFFECTS_CLEAR_SELF = register("dmzeffect.clear.self", "Allows clearing your own effects.", false);
	public static final String EFFECTS_CLEAR_OTHERS = register("dmzeffect.clear.others", "Allows clearing other players' effects.", false);
	public static final String EFFECTS_LIST_SELF = register("dmzeffect.list.self", "Allows listing your own effects.", true);
	public static final String EFFECTS_LIST_OTHERS = register("dmzeffect.list.others", "Allows listing other players' effects.", false);

	// Points
	public static final String POINTS_SET_SELF = register("dmzpoints.set.self", "Allows setting your own points.", false);
	public static final String POINTS_SET_OTHERS = register("dmzpoints.set.others", "Allows setting other players' points.", false);
	public static final String POINTS_ADD_SELF = register("dmzpoints.add.self", "Allows adding to your own points.", false);
	public static final String POINTS_ADD_OTHERS = register("dmzpoints.add.others", "Allows adding to other players' points.", false);
	public static final String POINTS_REMOVE_SELF = register("dmzpoints.remove.self", "Allows removing your own points.", false);
	public static final String POINTS_REMOVE_OTHERS = register("dmzpoints.remove.others", "Allows removing other players' points.", false);
	public static final String POINTS_INFO_SELF = register("dmzpoints.info.self", "Allows viewing your own points.", true);
	public static final String POINTS_INFO_OTHERS = register("dmzpoints.info.others", "Allows viewing other players' points.", false);

	// Quests
	public static final String QUEST_LIST_SELF = register("dmzquest.list.self", "Allows listing your own quest progress.", true);
	public static final String QUEST_LIST_OTHERS = register("dmzquest.list.others", "Allows listing other players' quest progress.", false);
	public static final String QUEST_INFO = register("dmzquest.info", "Allows viewing quest metadata.", true);
	public static final String QUEST_START_SELF = register("dmzquest.start.self", "Allows force-starting quests for yourself.", false);
	public static final String QUEST_START_OTHERS = register("dmzquest.start.others", "Allows force-starting quests for other players.", false);
	public static final String QUEST_FINISH_SELF = register("dmzquest.finish.self", "Allows finishing quests for yourself.", false);
	public static final String QUEST_FINISH_OTHERS = register("dmzquest.finish.others", "Allows finishing quests for other players.", false);
	public static final String QUEST_FAIL_SELF = register("dmzquest.fail.self", "Allows force-failing quests for yourself.", false);
	public static final String QUEST_FAIL_OTHERS = register("dmzquest.fail.others", "Allows force-failing quests for other players.", false);
	public static final String QUEST_RESET_SELF = register("dmzquest.reset.self", "Allows resetting quests for yourself.", false);
	public static final String QUEST_RESET_OTHERS = register("dmzquest.reset.others", "Allows resetting quests for other players.", false);
	public static final String QUEST_TRACK_SELF = register("dmzquest.track.self", "Allows setting your own tracked quest.", true);
	public static final String QUEST_TRACK_OTHERS = register("dmzquest.track.others", "Allows setting other players' tracked quest.", false);
	public static final String QUEST_STARTSAGA_SELF = register("dmzquest.startsaga.self", "Allows force-starting all quests in a saga for yourself.", false);
	public static final String QUEST_STARTSAGA_OTHERS = register("dmzquest.startsaga.others", "Allows force-starting all quests in a saga for other players.", false);
	public static final String QUEST_FINISHSAGA_SELF = register("dmzquest.finishsaga.self", "Allows finishing all quests in a saga for yourself.", false);
	public static final String QUEST_FINISHSAGA_OTHERS = register("dmzquest.finishsaga.others", "Allows finishing all quests in a saga for other players.", false);
	public static final String QUEST_RESETSAGA_SELF = register("dmzquest.resetsaga.self", "Allows resetting saga progress for yourself.", false);
	public static final String QUEST_RESETSAGA_OTHERS = register("dmzquest.resetsaga.others", "Allows resetting saga progress for other players.", false);
	public static final String QUEST_DIFFICULTY_SELF = register("dmzquest.difficulty.self", "Allows changing your own story difficulty.", false);
	public static final String QUEST_DIFFICULTY_OTHERS = register("dmzquest.difficulty.others", "Allows changing other players' story difficulty.", false);

	// Locate
	public static final String LOCATE = register("dmzlocate", "Allows locating special structures.", false);
	public static final String STRUCTURE = register("dmzstructure", "Allows reading structure-local coordinates and structure NPCs.", false);

	// Dragon Balls
	public static final String DRAGONBALLS_STATUS = register("dmzdragonballs.status", "Allows viewing where every Dragon Ball set is tracked.", false);
	public static final String DRAGONBALLS_REGENERATE = register("dmzdragonballs.regenerate", "Allows refilling a Dragon Ball set up to its configured copies.", false);

	// Revive
	public static final String REVIVE_SELF = register("dmzrevive.self", "Allows reviving yourself.", false);
	public static final String REVIVE_OTHERS = register("dmzrevive.others", "Allows reviving other players.", false);

	// Party
	public static final String PARTY_USE = register("dmzparty.use", "Allows using party commands.", true);

	// Mastery
	public static final String MASTERY_SET = register("dmzmastery.set", "Allows setting transformation mastery.", false);
	public static final String MASTERY_ADD = register("dmzmastery.add", "Allows adding transformation mastery.", false);
	public static final String MASTERY_SET_OTHERS = register("dmzmastery.set.others", "Allows setting transformation mastery of other players.", false);
	public static final String MASTERY_ADD_OTHERS = register("dmzmastery.add.others", "Allows adding transformation mastery of other players.", false);

	// Reload
	public static final String RELOAD = register("dmz.reload", "Allows reloading server configurations.", false);

	// Forms
	public static final String FORMS_SET_SELF = register("dmzform.set.self", "Allows setting your own forms.", false);
	public static final String FORMS_SET_OTHERS = register("dmzform.set.others", "Allows setting other players' forms.", false);
	public static final String FORMS_ADD_SELF = register("dmzform.add.self", "Allows adding forms to yourself.", false);
	public static final String FORMS_ADD_OTHERS = register("dmzform.add.others", "Allows adding forms to other players.", false);
	public static final String FORMS_REMOVE_SELF = register("dmzform.remove.self", "Allows removing your own forms.", false);
	public static final String FORMS_REMOVE_OTHERS = register("dmzform.remove.others", "Allows removing other players' forms.", false);
	public static final String FORMS_LIST_SELF = register("dmzform.list.self", "Allows listing your own forms.", true);
	public static final String FORMS_LIST_OTHERS = register("dmzform.list.others", "Allows listing other players' forms.", false);

	// Racial Skill reset
	public static final String RACIAL_RESET_SELF = register("dmzracial.reset.self", "Allows resetting your own racial skills.", false);
	public static final String RACIAL_RESET_OTHERS = register("dmzracial.reset.others", "Allows resetting other players' racial skills.", false);

	// Weights
	public static final String WEIGHT_GIVE = register("dmzweight.give", "Allows giving Weight items.", false);

	// Alignment
	public static final String ALIGNMENT_SET_SELF = register("dmzalignment.set.self", "Allows setting your own alignment.", false);
	public static final String ALIGNMENT_SET_OTHERS = register("dmzalignment.set.others", "Allows setting other players' alignment.", false);
	public static final String ALIGNMENT_ADD_SELF = register("dmzalignment.add.self", "Allows adding to your own alignment.", false);
	public static final String ALIGNMENT_ADD_OTHERS = register("dmzalignment.add.others", "Allows adding to other players' alignment.", false);
	public static final String ALIGNMENT_REMOVE_SELF = register("dmzalignment.remove.self", "Allows removing your own alignment.", false);
	public static final String ALIGNMENT_REMOVE_OTHERS = register("dmzalignment.remove.others", "Allows removing other players' alignment.", false);
	public static final String ALIGNMENT_INFO_SELF = register("dmzalignment.info.self", "Allows viewing your own alignment.", true);
	public static final String ALIGNMENT_INFO_OTHERS = register("dmzalignment.info.others", "Allows viewing other players' alignment.", false);

	// Tail
	public static final String TAIL_SELF = register("dmztail.self", "Allows cutting/growing your own tail.", true);
	public static final String TAIL_OTHERS = register("dmztail.others", "Allows cutting/growing other players' tails.", false);

	// Minigames
	public static final String MINIGAME_SELF = register("dmzminigame.self", "Allows opening or learning minigames for yourself via command.", false);
	public static final String MINIGAME_OTHERS = register("dmzminigame.others", "Allows opening or teaching minigames to other players via command.", false);

	// Halo
	public static final String HALO_SELF = register("dmzhalo.self", "Allows toggling your own halo.", false);
	public static final String HALO_OTHERS = register("dmzhalo.others", "Allows toggling other players' halos.", false);

	// Hair
	public static final String HAIR_SELF = register("dmzhair.self", "Allows resyncing/resetting your own hair.", true);
	public static final String HAIR_OTHERS = register("dmzhair.others", "Allows resyncing/resetting other players' hair.", false);

	// Class
	public static final String CLASS_SET_SELF = register("dmzclass.set.self", "Allows changing your own class.", false);
	public static final String CLASS_SET_OTHERS = register("dmzclass.set.others", "Allows changing other players' class.", false);

	// Trigger
	public static final String TRIGGER_SELF = register("dmztrigger.self", "Allows triggering test forms and racial skills on yourself.", false);
	public static final String TRIGGER_OTHERS = register("dmztrigger.others", "Allows triggering test forms and racial skills on other players.", false);

	public static void init() {}

	public static boolean hasPermission(CommandSourceStack source, String node) {
		if (source.getEntity() instanceof ServerPlayer player) {
			Resolver r = resolver;
			if (r != null && r.has(player, node)) return true;
			return hasRegularPermission(player);
		}
		return true;
	}

	private static boolean hasRegularPermission(ServerPlayer player) {
		Resolver r = resolver;
		if (r != null && r.has(player, ADMIN)) return true;
		return player.hasPermissions(2);
	}

	public static boolean check(CommandSourceStack source, String selfNode, String othersNode) {
		return hasPermission(source, selfNode) || hasPermission(source, othersNode);
	}
}
