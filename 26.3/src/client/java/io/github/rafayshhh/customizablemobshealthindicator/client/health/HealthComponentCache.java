package io.github.rafayshhh.customizablemobshealthindicator.client.health;

import io.github.rafayshhh.customizablemobshealthindicator.client.config.CustomizableHealthConfig;
import io.github.rafayshhh.customizablemobshealthindicator.client.config.HealthPreset;
import io.github.rafayshhh.customizablemobshealthindicator.client.config.HeartTextureStyle;
import net.minecraft.network.chat.Component;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Per-mob cache for formatted health indicator rows.
 * Eliminates redundant Component and List allocations on frames where a mob's
 * health, absorption, and relevant display configuration have not changed.
 */
public final class HealthComponentCache {
	private static final int MAX_ENTRIES = 1000;
	private static final Map<UUID, CachedEntry> CACHE = new ConcurrentHashMap<>();

	private record CacheKey(
		float health,
		float maxHealth,
		float absorption,
		HealthPreset preset,
		HeartTextureStyle heartTexture,
		boolean showAbsorption,
		boolean colorGrading
	) {
		static CacheKey of(HealthInfo info, CustomizableHealthConfig config) {
			return new CacheKey(
				info.health(),
				info.maxHealth(),
				info.absorption(),
				config.preset,
				config.heartTexture,
				config.showAbsorption,
				config.colorGrading
			);
		}
	}

	private record CachedEntry(CacheKey key, List<Component> rows) {}

	private HealthComponentCache() {}

	public static List<Component> getOrBuild(UUID uuid, HealthInfo info, CustomizableHealthConfig config) {
		if (info == null || config == null) {
			return List.of();
		}
		if (uuid == null) {
			return HealthComponentBuilder.buildRows(info, config.preset, config);
		}

		CacheKey key = CacheKey.of(info, config);
		CachedEntry existing = CACHE.get(uuid);
		if (existing != null && existing.key().equals(key)) {
			return existing.rows();
		}

		if (CACHE.size() >= MAX_ENTRIES) {
			CACHE.clear();
		}

		List<Component> built = List.copyOf(HealthComponentBuilder.buildRows(info, config.preset, config));
		CACHE.put(uuid, new CachedEntry(key, built));
		return built;
	}

	public static void forget(UUID uuid) {
		if (uuid != null) {
			CACHE.remove(uuid);
		}
	}

	public static void clear() {
		CACHE.clear();
	}

	public static int size() {
		return CACHE.size();
	}
}
