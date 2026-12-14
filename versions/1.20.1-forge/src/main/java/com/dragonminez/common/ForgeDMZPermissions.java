package com.dragonminez.common;

import com.dragonminez.Reference;
import com.dragonminez.server.commands.DMZPermissions;
import net.minecraft.network.chat.Component;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.server.permission.PermissionAPI;
import net.minecraftforge.server.permission.events.PermissionGatherEvent;
import net.minecraftforge.server.permission.nodes.PermissionNode;
import net.minecraftforge.server.permission.nodes.PermissionTypes;

import java.util.HashMap;
import java.util.Map;

/**
 * The forge node's permission implementation (issue HexaHexes/dragonminez#111):
 * builds the {@link PermissionNode}s from the loader-neutral
 * {@link DMZPermissions} definitions, registers them through the gather event,
 * and answers the shared resolver through {@code PermissionAPI}.
 */
@Mod.EventBusSubscriber(modid = Reference.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class ForgeDMZPermissions {

	private static final Map<String, PermissionNode<Boolean>> NODES = new HashMap<>();

	static {
		for (DMZPermissions.PermissionDefinition def : DMZPermissions.definitions()) {
			// The definition's key carries the namespace; the node ctor wants the bare name.
			String bare = def.key().substring(def.key().indexOf(':') + 1);
			PermissionNode<Boolean> node = new PermissionNode<>(Reference.MOD_ID, bare, PermissionTypes.BOOLEAN,
					(player, uuid, context) -> def.defaultValue());
			node.setInformation(Component.literal(def.description()), Component.literal(def.description()));
			NODES.put(def.key(), node);
		}
	}

	@SubscribeEvent
	public static void onPermissionGather(PermissionGatherEvent.Nodes event) {
		NODES.values().forEach(event::addNodes);
	}

	/** Registers the PermissionAPI-backed resolver; called from the mod constructor. */
	public static void register() {
		DMZPermissions.register((player, key) -> {
			PermissionNode<Boolean> node = NODES.get(key);
			return node != null && PermissionAPI.getPermission(player, node);
		});
	}
}
