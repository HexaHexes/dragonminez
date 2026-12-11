package com.dragonminez.common.init.registry;

import com.dragonminez.common.init.registry.ModPlatforms;
import com.dragonminez.common.init.registry.ModRegistrar;
import java.util.ServiceLoader;


/**
 * Discovery for the per-node platform services. Each node's source tree ships exactly
 * one implementation per service interface, declared in its
 * {@code META-INF/services} - the shared sources never import loader classes (issue
 * HexaHexes/dragonminez#111).
 */
public final class ModPlatforms {

	private static ModRegistrar registrar;

	private ModPlatforms() {}

	public static synchronized ModRegistrar registrar() {
		if (registrar == null) {
			registrar = ServiceLoader.load(ModRegistrar.class).findFirst()
					.orElseThrow(() -> new IllegalStateException(
							"No ModRegistrar on the classpath - the node's glue sources are missing"));
		}
		return registrar;
	}
}
