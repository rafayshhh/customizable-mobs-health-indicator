package io.github.rafayshhh.customizablemobshealthindicator.client.health;

/**
 * Immutable data container for a mob's extracted health state.
 */
public record HealthInfo(
	float health,
	float maxHealth,
	float absorption,
	boolean hasAbsorption,
	float percentage
) {
	public static HealthInfo of(float health, float maxHealth, float absorption) {
		float finiteMax = Float.isFinite(maxHealth) ? maxHealth : 1.0f;
		float finiteHealth = Float.isFinite(health) ? health : 0.0f;
		float finiteAbsorption = Float.isFinite(absorption) ? absorption : 0.0f;

		float safeMax = Math.max(1.0f, Math.max(finiteMax, finiteHealth));
		float safeHealth = Math.clamp(finiteHealth, 0.0f, safeMax);
		float safeAbsorption = Math.max(0.0f, finiteAbsorption);
		float pct = Math.clamp(safeHealth / safeMax, 0.0f, 1.0f);
		return new HealthInfo(safeHealth, safeMax, safeAbsorption, safeAbsorption > 0.0f, pct);
	}
}
