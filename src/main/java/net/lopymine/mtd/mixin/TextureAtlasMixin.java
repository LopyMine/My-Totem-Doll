package net.lopymine.mtd.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.*;
import net.lopymine.mtd.atlas.manager.MyTotemDollAtlasManager;
import net.minecraft.client.renderer.texture.TextureAtlas;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;

//? if >=26.4 {
/*import java.util.List;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import org.spongepowered.asm.mixin.Shadow;
*///?}

@Mixin(TextureAtlas.class)
public class TextureAtlasMixin {

	//? if >=26.4 {
	/*@Shadow
	private List<TextureAtlasSprite> sprites;
	*///?}

	@WrapOperation(at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/texture/TextureAtlas;clearTextureData()V"), method = "close")
	private void preventMyTotemDollSpritesFromClosing(TextureAtlas atlas, Operation<Void> original) {
		if (atlas.location().equals(MyTotemDollAtlasManager.ATLAS_ID)) {
			//? if >=26.4 {
			/*this.sprites = List.of();
			original.call(atlas);
			*///?}
			return;
		}
		original.call(atlas);
	}

}
