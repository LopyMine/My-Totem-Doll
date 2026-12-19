package net.lopymine.mtd.mixin;

import net.lopymine.mtd.utils.tooltip.*;
//? if >=26.4 {
/*import net.lopymine.mtd.utils.WidgetUtils;
*///?}
import net.minecraft.client.gui.*;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.components.events.AbstractContainerEventHandler;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Screen.class)
public abstract class ScreenMixin extends AbstractContainerEventHandler implements Renderable, IRequestableTooltipScreen {

	@Final
	@Shadow
	public Font font;
	@Unique
	private TooltipRequest myTotemDoll$tooltipRequest;

	@Inject(at = @At("TAIL"), method = "extractRenderStateWithTooltipAndSubtitles")
	//? if >=26.4 {
	/*private void renderWithTooltip(GuiGraphicsExtractor context, CallbackInfo ci) {
		if (this.myTotemDoll$tooltipRequest != null) {
			context.nextStratum();
			this.myTotemDoll$tooltipRequest.renderRenderState(context, context.mouseX(), context.mouseY(), WidgetUtils.getDeltaTicks());
	*///?} else {
	private void renderWithTooltip(GuiGraphicsExtractor context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
		if (this.myTotemDoll$tooltipRequest != null) {
			context.nextStratum();
			this.myTotemDoll$tooltipRequest.renderRenderState(context, mouseX, mouseY, delta);
	//?}
			this.myTotemDoll$tooltipRequest = null;
		}
	}

	@Override
	public void myTotemDoll$requestTooltip(TooltipRequest tooltipRequest) {
		this.myTotemDoll$tooltipRequest = tooltipRequest;
	}

	@Override
	public TooltipRequest myTotemDoll$getCurrentRequest() {
		return this.myTotemDoll$tooltipRequest;
	}
}
