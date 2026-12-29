package com.dragonminez.common.util;

import com.dragonminez.common.config.FormConfig;
import com.google.gson.Gson;

import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;

public final class FusionAppearance {
	private static final Gson GSON = new Gson();
	private static final float FORM_COLOR_WEIGHT = 0.5f;
	private static final int MAX_ENTRIES_PER_VISUALS = 32;
	private static final Map<CharacterVisuals, Map<FormConfig.FormData, Entry>> CACHE = new HashMap<>();

	/** The character's visual state, extracted by the caller so this class holds no Character reference. */
	public record CharacterVisuals(String raceName, String bodyColor, String bodyColor2, String bodyColor3,
			String hairColor, String auraColor) {
	}

	private record Entry(String signature, FormConfig.FormData presented) {
	}

	private FusionAppearance() {
	}

	public static FormConfig.FormData present(CharacterVisuals visuals, String group, FormConfig.FormData raw) {
		if (raw == null || visuals == null) return raw;
		boolean foreign = FusionForms.isQualified(group);
		String signature = visuals.raceName() + '|' + visuals.bodyColor() + '|' + visuals.bodyColor2() + '|'
				+ visuals.bodyColor3() + '|' + visuals.hairColor() + '|' + visuals.auraColor() + '|' + foreign;

		synchronized (CACHE) {
			Map<FormConfig.FormData, Entry> entries = CACHE.computeIfAbsent(visuals, key -> new IdentityHashMap<>());
			Entry entry = entries.get(raw);
			if (entry != null && entry.signature().equals(signature)) return entry.presented();
			if (entries.size() >= MAX_ENTRIES_PER_VISUALS) entries.clear();
			FormConfig.FormData presented = build(visuals, raw, foreign);
			entries.put(raw, new Entry(signature, presented));
			return presented;
		}
	}

	private static FormConfig.FormData build(CharacterVisuals visuals, FormConfig.FormData raw, boolean foreign) {
		FormConfig.FormData copy = GSON.fromJson(GSON.toJson(raw), FormConfig.FormData.class);
		copy.setBodyColor1(blend(visuals.bodyColor(), raw.getBodyColor1()));
		copy.setBodyColor2(blend(visuals.bodyColor2(), raw.getBodyColor2()));
		copy.setBodyColor3(blend(visuals.bodyColor3(), raw.getBodyColor3()));
		copy.setHairColor(blend(visuals.hairColor(), raw.getHairColor()));
		copy.setAuraColor(blend(visuals.auraColor(), raw.getAuraColor()));

		if (foreign) {
			copy.setHairType("");
			copy.setForcedHairCode("");
			copy.setKeepBaseFormHeadBones(true);
		}
		return copy;
	}

	private static String blend(String base, String form) {
		if (form == null || form.isEmpty()) return form;
		int[] baseRgb = parse(base);
		int[] formRgb = parse(form);
		if (baseRgb == null || formRgb == null) return form;
		int r = Math.round(baseRgb[0] + (formRgb[0] - baseRgb[0]) * FORM_COLOR_WEIGHT);
		int g = Math.round(baseRgb[1] + (formRgb[1] - baseRgb[1]) * FORM_COLOR_WEIGHT);
		int b = Math.round(baseRgb[2] + (formRgb[2] - baseRgb[2]) * FORM_COLOR_WEIGHT);
		return String.format("#%02X%02X%02X", r, g, b);
	}

	private static int[] parse(String hex) {
		if (hex == null) return null;
		String value = hex.trim();
		if (value.startsWith("#")) value = value.substring(1);
		if (value.length() != 6) return null;
		try {
			int rgb = Integer.parseInt(value, 16);
			return new int[]{(rgb >> 16) & 0xFF, (rgb >> 8) & 0xFF, rgb & 0xFF};
		} catch (NumberFormatException e) {
			return null;
		}
	}
}
