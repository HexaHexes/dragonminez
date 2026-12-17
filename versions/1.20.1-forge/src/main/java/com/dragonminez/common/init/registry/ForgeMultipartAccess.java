package com.dragonminez.common.init.registry;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraftforge.entity.PartEntity;

import java.util.List;

/**
 * The forge node's {@link MultipartAccess}: reads the multipart system directly
 * (the {@code getParts()}/{@code getPartEntities()}/{@code getParent()} patches).
 * Registered from the mod constructor.
 */
public final class ForgeMultipartAccess implements MultipartAccess.Impl {

	/** Installs the forge impl; called from the mod constructor. */
	public static void register() {
		MultipartAccess.set(new ForgeMultipartAccess());
	}

	@Override
	public List<Entity> parts(Entity entity) {
		if (!entity.isMultipartEntity() || entity.getParts() == null) return List.of();
		List<Entity> parts = new java.util.ArrayList<>();
		for (PartEntity<?> part : entity.getParts()) {
			if (part != null) parts.add(part);
		}
		return List.copyOf(parts);
	}

	@Override
	public List<Entity> levelParts(Level level) {
		List<Entity> parts = new java.util.ArrayList<>();
		for (PartEntity<?> part : level.getPartEntities()) {
			if (part != null) parts.add(part);
		}
		return List.copyOf(parts);
	}

	@Override
	public Entity parent(Entity part) {
		return part instanceof PartEntity<?> pe ? pe.getParent() : null;
	}
}
