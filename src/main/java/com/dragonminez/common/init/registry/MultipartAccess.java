package com.dragonminez.common.init.registry;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;

import java.util.List;

/**
 * Loader-neutral multipart-entity queries (issue HexaHexes/dragonminez#111, the
 * PartEntity seam). Forge carries a multipart system ({@code PartEntity}, the
 * {@code getParts()}/{@code isMultipartEntity()} entity patches, and
 * {@code level.getPartEntities()}); vanilla and the fabric nodes do not.
 *
 * <p>The neutral default answers "no parts": the consumers' part loops no-op and
 * the entities keep their single base hitbox. The forge node installs the real
 * impl from its mod constructor ({@code ForgeMultipartAccess.register()}), which
 * restores the multipart targeting for the dragon/saga bosses and the ki-blast
 * bounds widening.
 *
 * <p>The saga multipart classes themselves ({@code DBSagasEntity}'s forge-shaped
 * overrides, {@code DBSagasPart}) stay forge-gated: the override signatures are
 * bound to forge's entity patches and the tree carries no in-source
 * version conditionals.
 */
public final class MultipartAccess {

	/** The per-node multipart queries. */
	public interface Impl {

		/** The entity's hitbox parts, or an empty list when it is not a multipart entity. */
		List<Entity> parts(Entity entity);

		/** Every part entity loaded in the level (forge {@code level.getPartEntities()}). */
		List<Entity> levelParts(Level level);

		/** The part's parent entity, or {@code null} when the entity is not a part. */
		Entity parent(Entity part);
	}

	private static volatile Impl impl = neutral();

	private MultipartAccess() {}

	private static Impl neutral() {
		return new Impl() {
			@Override
			public List<Entity> parts(Entity entity) {
				return List.of();
			}

			@Override
			public List<Entity> levelParts(Level level) {
				return List.of();
			}

			@Override
			public Entity parent(Entity part) {
				return null;
			}
		};
	}

	/** Installs the node's impl (the forge mod constructor calls this). */
	public static void set(Impl installed) {
		impl = installed == null ? neutral() : installed;
	}

	public static List<Entity> parts(Entity entity) {
		return impl.parts(entity);
	}

	public static List<Entity> levelParts(Level level) {
		return impl.levelParts(level);
	}

	public static Entity parent(Entity part) {
		return impl.parent(part);
	}
}
