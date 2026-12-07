package io.github.rafayshhh.customizablemobshealthindicator;

import io.github.rafayshhh.customizablemobshealthindicator.client.config.CustomizableHealthConfig;
import io.github.rafayshhh.customizablemobshealthindicator.client.config.HealthPreset;
import io.github.rafayshhh.customizablemobshealthindicator.client.health.HealthComponentCache;
import io.github.rafayshhh.customizablemobshealthindicator.client.health.HealthInfo;
import net.minecraft.network.chat.Component;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class HealthTrackerTest {

	@BeforeEach
	void setUp() {
		HealthComponentCache.clear();
	}

	@Test
	void testHealthInfoSanitizesNonFiniteAndNegativeValues() {
		HealthInfo nanInfo = HealthInfo.of(Float.NaN, Float.NaN, Float.NaN);
		assertEquals(0.0f, nanInfo.health());
		assertEquals(1.0f, nanInfo.maxHealth());
		assertEquals(0.0f, nanInfo.absorption());
		assertFalse(nanInfo.hasAbsorption());
		assertEquals(0.0f, nanInfo.percentage());

		HealthInfo infInfo = HealthInfo.of(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY);
		assertEquals(0.0f, infInfo.health());
		assertEquals(1.0f, infInfo.maxHealth());
		assertEquals(0.0f, infInfo.absorption());

		HealthInfo negInfo = HealthInfo.of(-5.0f, -10.0f, -2.0f);
		assertEquals(0.0f, negInfo.health());
		assertEquals(1.0f, negInfo.maxHealth());
		assertEquals(0.0f, negInfo.absorption());
	}

	@Test
	void testHealthInfoMaxHealthUpgrade() {
		// If current health exceeds reported maxHealth, safeMax upgrades to match
		HealthInfo upgraded = HealthInfo.of(40.0f, 20.0f, 0.0f);
		assertEquals(40.0f, upgraded.health());
		assertEquals(40.0f, upgraded.maxHealth());
		assertEquals(1.0f, upgraded.percentage());
	}

	@Test
	void testComponentCacheHitInvalidationAndCleanup() {
		UUID mobId = UUID.randomUUID();
		CustomizableHealthConfig config = new CustomizableHealthConfig();
		HealthInfo info1 = HealthInfo.of(20.0f, 20.0f, 0.0f);

		List<Component> first = HealthComponentCache.getOrBuild(mobId, info1, config);
		List<Component> second = HealthComponentCache.getOrBuild(mobId, info1, config);
		assertSame(first, second, "Unchanged health and config should return the exact cached List instance");
		assertEquals(1, HealthComponentCache.size());

		// Health change invalidates cache
		HealthInfo info2 = HealthInfo.of(18.0f, 20.0f, 0.0f);
		List<Component> third = HealthComponentCache.getOrBuild(mobId, info2, config);
		assertNotSame(first, third, "Changed health should rebuild cached rows");

		// Config change invalidates cache
		config.preset = HealthPreset.COMPACT;
		List<Component> fourth = HealthComponentCache.getOrBuild(mobId, info2, config);
		assertNotSame(third, fourth, "Changed preset should rebuild cached rows");

		// Forget removes specific UUID
		HealthComponentCache.forget(mobId);
		assertEquals(0, HealthComponentCache.size());

		// Clear removes all entries
		HealthComponentCache.getOrBuild(UUID.randomUUID(), info1, config);
		HealthComponentCache.getOrBuild(UUID.randomUUID(), info1, config);
		assertEquals(2, HealthComponentCache.size());
		HealthComponentCache.clear();
		assertEquals(0, HealthComponentCache.size());
	}
}
