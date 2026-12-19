package net.lopymine.mtd.mixin;

//? if >=26.4 {
/*import com.mojang.blaze3d.platform.NativeImage;
import java.util.concurrent.CompletableFuture;
import net.lopymine.mtd.utils.texture.DownloadedTexturesCache;
import net.minecraft.client.renderer.texture.SkinTextureDownloader;
import net.minecraft.core.ClientAsset;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;

@Mixin(SkinTextureDownloader.class)
public class SkinTextureDownloaderMixin {

	@Inject(at = @At("HEAD"), method = "registerTextureInManager")
	private void cacheDownloadedImage(ClientAsset.Texture texture, NativeImage image, CallbackInfoReturnable<CompletableFuture<ClientAsset.Texture>> cir) {
		DownloadedTexturesCache.put(texture.texturePath(), image);
	}

	@Inject(at = @At("HEAD"), method = "close")
	private void clearCachedImages(CallbackInfo ci) {
		DownloadedTexturesCache.clear();
	}

}
*///?}
