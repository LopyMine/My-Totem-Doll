package net.lopymine.mtd.utils.texture;

import com.mojang.blaze3d.platform.NativeImage;
import java.util.*;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.Nullable;

public class DownloadedTexturesCache {

	private static final Map<Identifier, NativeImage> IMAGES = new HashMap<>();

	public static synchronized void put(Identifier id, NativeImage image) {
		NativeImage old = IMAGES.put(id, copy(image));
		if (old != null) {
			old.close();
		}
	}

	@Nullable
	public static synchronized NativeImage getCopy(Identifier id) {
		NativeImage image = IMAGES.get(id);
		return image == null ? null : copy(image);
	}

	public static synchronized void clear() {
		IMAGES.values().forEach(NativeImage::close);
		IMAGES.clear();
	}

	private static NativeImage copy(NativeImage image) {
		NativeImage copy = new NativeImage(image.format(), image.getWidth(), image.getHeight(), true);
		copy.copyFrom(image);
		return copy;
	}
}
