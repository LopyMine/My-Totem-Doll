package net.lopymine.mtd.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.*;
import net.lopymine.mtd.MyTotemDoll;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;

//? if <26.4 {
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.renderer.texture.TextureManager;
//?}

//? if >=26.4 {
/*@Mixin(targets = "net.minecraft.client.renderer.texture.TextureManager$Entry")
*///?} else {
@Mixin(TextureManager.class)
//?}
public class TextureManagerMixin {

	//? if >=26.4 {
	/*@Shadow
	@Final
	private Identifier identifier;

	@WrapOperation(
			at = @At(
					value = "INVOKE",
					target = "Lorg/slf4j/Logger;error(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V",
					remap = false
			),
			method = "loadContentsSafe"
	)
	private void suppressMTDWarning(Logger instance, String s, Object first, Object second, Operation<Void> original) {
		Identifier id = this.identifier;
		if (MyTotemDoll.MOD_ID.equals(id.getNamespace()) && id.getPath().startsWith("remapped_textures")) {
			return;
		}
		original.call(instance, s, first, second);
	}
	*///?} else {
	@WrapOperation(
			at = @At(
					value = "INVOKE",
					target = "Lorg/slf4j/Logger;error(Ljava/lang/String;[Ljava/lang/Object;)V",
					remap = false
			),
			method = "loadContentsSafe(Lnet/minecraft/resources/Identifier;Lnet/minecraft/client/renderer/texture/ReloadableTexture;)Lnet/minecraft/client/renderer/texture/TextureContents;"
	)
	private void suppressMTDWarning(Logger instance, String s, Object[] objects, Operation<Void> original, @Local(argsOnly = true) Identifier id) {
		if (id == null) {
			return;
		}
		if (MyTotemDoll.MOD_ID.equals(id.getNamespace()) && id.getPath().startsWith("remapped_textures")) {
			return;
		}
		original.call(instance, s, objects);
	}
	//?}

}
