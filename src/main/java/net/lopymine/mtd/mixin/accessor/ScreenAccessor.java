package net.lopymine.mtd.mixin.accessor;

import java.util.List;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Screen.class)
public interface ScreenAccessor {

	@Accessor("renderables")
	List<Renderable> myTotemDoll$getRenderables();

}
