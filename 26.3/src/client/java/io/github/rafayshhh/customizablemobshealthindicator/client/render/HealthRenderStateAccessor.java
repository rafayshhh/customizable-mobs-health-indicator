package io.github.rafayshhh.customizablemobshealthindicator.client.render;

import io.github.rafayshhh.customizablemobshealthindicator.client.health.HealthInfo;
import net.minecraft.network.chat.Component;

import java.util.List;

/**
 * Duck-typing interface injected onto LivingEntityRenderState.
 * Kept outside of the mixin package to comply with SpongePowered Mixin classloader restrictions.
 */
public interface HealthRenderStateAccessor {
	HealthInfo cmhi$getHealthInfo();
	void cmhi$setHealthInfo(HealthInfo info);
	List<Component> cmhi$getHealthRows();
	void cmhi$setHealthRows(List<Component> rows);
}
