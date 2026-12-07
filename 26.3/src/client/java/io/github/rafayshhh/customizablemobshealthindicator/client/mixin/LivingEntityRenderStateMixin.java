package io.github.rafayshhh.customizablemobshealthindicator.client.mixin;

import io.github.rafayshhh.customizablemobshealthindicator.client.health.HealthInfo;
import io.github.rafayshhh.customizablemobshealthindicator.client.render.HealthRenderStateAccessor;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

import java.util.List;

@Mixin(LivingEntityRenderState.class)
public class LivingEntityRenderStateMixin implements HealthRenderStateAccessor {
	@Unique
	private HealthInfo cmhi$healthInfo;
	@Unique
	private List<Component> cmhi$healthRows;

	@Override
	public HealthInfo cmhi$getHealthInfo() {
		return this.cmhi$healthInfo;
	}

	@Override
	public void cmhi$setHealthInfo(HealthInfo info) {
		this.cmhi$healthInfo = info;
	}

	@Override
	public List<Component> cmhi$getHealthRows() {
		return this.cmhi$healthRows;
	}

	@Override
	public void cmhi$setHealthRows(List<Component> rows) {
		this.cmhi$healthRows = rows;
	}
}
