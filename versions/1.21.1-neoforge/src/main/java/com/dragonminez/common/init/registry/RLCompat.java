package com.dragonminez.common.init.registry;

import net.minecraft.resources.ResourceLocation;

/**
 * The ResourceLocation construction shim (issue HexaHexes/dragonminez#111):
 * the 1.21 form. The 1.20.1 constructor is public; the 1.21 line removed it
 * in favor of the static factories - each node's glue carries this class with
 * its version's form, and the shared sources call it instead of the
 * constructor so the whole tree compiles on both lines.
 */
public final class RLCompat {

	private RLCompat() {}

	public static ResourceLocation create(String full) {
		return ResourceLocation.parse(full);
	}
	public static ResourceLocation create(String namespace, String path) {
		return ResourceLocation.fromNamespaceAndPath(namespace, path);
	}

	/** {@code null} when the string is not a valid resource location (the 1.20.1 tryParse semantic). */
	public static ResourceLocation tryParse(String string) {
		try {
			return ResourceLocation.parse(string);
		} catch (Exception e) {
			return null;
		}
	}

	/** {@code null} when the namespace or path is invalid (the 1.20.1 tryBuild semantic). */
	public static ResourceLocation tryBuild(String namespace, String path) {
		try {
			return ResourceLocation.fromNamespaceAndPath(namespace, path);
		} catch (Exception e) {
			return null;
		}
	}
}