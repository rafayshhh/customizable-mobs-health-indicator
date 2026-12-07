package io.github.rafayshhh.customizablemobshealthindicator;

import io.github.rafayshhh.customizablemobshealthindicator.client.config.CustomizableHealthConfig;
import io.github.rafayshhh.customizablemobshealthindicator.client.config.HealthPreset;
import io.github.rafayshhh.customizablemobshealthindicator.client.config.HeartTextureStyle;
import io.github.rafayshhh.customizablemobshealthindicator.client.config.IndicatorPosition;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class CustomizableHealthConfigTest {

	private static final Path CONFIG_DIR = Path.of("config");
	private static final Path NEW_CONFIG = CONFIG_DIR.resolve("customizable-mobs-health-indicator.json");
	private static final Path LEGACY_CONFIG = CONFIG_DIR.resolve("shhh-mob-health-indicators.json");

	@AfterEach
	void cleanUp() throws IOException {
		Files.deleteIfExists(NEW_CONFIG);
		Files.deleteIfExists(LEGACY_CONFIG);
	}

	@Test
	void testLegacyConfigMigrationPreservesSettings() throws IOException {
		Files.createDirectories(CONFIG_DIR);
		Files.deleteIfExists(NEW_CONFIG);
		String legacyJson = """
			{
			  "enabled": false,
			  "preset": "BAR",
			  "position": "BELOW_NAME",
			  "heartTexture": "HARDCORE",
			  "showAbsorption": false,
			  "maxDistance": 48.0
			}
			""";
		Files.writeString(LEGACY_CONFIG, legacyJson, StandardCharsets.UTF_8);

		CustomizableHealthConfig.load();
		CustomizableHealthConfig loaded = CustomizableHealthConfig.get();

		assertFalse(loaded.enabled);
		assertEquals(HealthPreset.BAR, loaded.preset);
		assertEquals(IndicatorPosition.BELOW_NAME, loaded.position);
		assertEquals(HeartTextureStyle.HARDCORE, loaded.heartTexture);
		assertFalse(loaded.showAbsorption);
		assertEquals(48.0f, loaded.maxDistance);
	}

	@Test
	void testInvalidAndCorruptedConfigRecovery() throws IOException {
		Files.createDirectories(CONFIG_DIR);
		Files.writeString(NEW_CONFIG, "{ invalid json !!!", StandardCharsets.UTF_8);

		CustomizableHealthConfig.load();
		CustomizableHealthConfig recovered = CustomizableHealthConfig.get();

		assertTrue(recovered.enabled);
		assertEquals(HealthPreset.HEARTS, recovered.preset);
		assertEquals(32.0f, recovered.maxDistance);
	}

	@Test
	void testOutOfRangeAndNullConfigFieldsSanitized() throws IOException {
		Files.createDirectories(CONFIG_DIR);
		String badValues = """
			{
			  "preset": null,
			  "position": null,
			  "heartTexture": null,
			  "maxDistance": 999.0
			}
			""";
		Files.writeString(NEW_CONFIG, badValues, StandardCharsets.UTF_8);

		CustomizableHealthConfig.load();
		CustomizableHealthConfig sanitized = CustomizableHealthConfig.get();

		assertEquals(HealthPreset.HEARTS, sanitized.preset);
		assertEquals(IndicatorPosition.ABOVE_NAME, sanitized.position);
		assertEquals(HeartTextureStyle.VANILLA, sanitized.heartTexture);
		assertEquals(64.0f, sanitized.maxDistance);
	}
}
