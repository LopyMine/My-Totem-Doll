package net.lopymine.mtd.utils;

import net.minecraft.client.gui.components.AbstractWidget;

//? if >=26.4 {
/*import net.minecraft.client.Minecraft;
*///?}

public class WidgetUtils {

	public static boolean isVisible(AbstractWidget widget) {
		//? if >=26.4 {
		/*return widget.isVisible();
		*///?} else {
		return widget.visible;
		//?}
	}

	public static void setVisible(AbstractWidget widget, boolean visible) {
		//? if >=26.4 {
		/*widget.setVisible(visible);
		*///?} else {
		widget.visible = visible;
		//?}
	}

	//? if >=26.4 {
	/*public static float getDeltaTicks() {
		return Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false);
	}
	*///?}
}
