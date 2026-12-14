
package ru.bebrastudio.bebraskinmod;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.ResourceLocation;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class SkinFileManager {

    private static final Path DIRECTORY =
            Minecraft.getInstance().gameDirectory.toPath()
                    .resolve("config")
                    .resolve("bebraskinmod");

    private static final Path SKIN_FILE = DIRECTORY.resolve("skin.png");
    private static final Path MODEL_FILE = DIRECTORY.resolve("model.txt");

    private static final ResourceLocation TEXTURE_ID =
            ResourceLocation.fromNamespaceAndPath(
                    BebraSkinMod.MODID,
                    "custom_skin"
            );

    private static boolean slimModel = false;
    private static boolean loaded = false;

    public static void loadSkin() {
        Minecraft minecraft = Minecraft.getInstance();

        try {
            if (!Files.exists(SKIN_FILE)) {
                BebraSkinMod.LOGGER.info("Custom skin not found.");
                return;
            }

            NativeImage image;

            try (InputStream input = Files.newInputStream(SKIN_FILE)) {
                image = NativeImage.read(input);
            }

            if (image.getWidth() != 64 ||
                    (image.getHeight() != 64 && image.getHeight() != 32)) {
                image.close();
                BebraSkinMod.LOGGER.error("Invalid skin dimensions!");
                return;
            }

            String model = "classic";

            if (Files.exists(MODEL_FILE)) {
                model = Files.readString(MODEL_FILE).trim().toLowerCase();
            }

            if (!model.equals("classic") && !model.equals("slim")) {
                model = "classic";
            }

            DynamicTexture texture = new DynamicTexture(image);
            minecraft.getTextureManager().register(TEXTURE_ID, texture);

            slimModel = model.equals("slim");
            loaded = true;

            BebraSkinMod.LOGGER.info(
                    "Custom skin texture registered! Model: {}",
                    model
            );

        } catch (IOException exception) {
            BebraSkinMod.LOGGER.error("Failed to load custom skin!", exception);
        }
    }

    public static boolean isLoaded() {
        return loaded;
    }

    public static boolean isSlimModel() {
        return slimModel;
    }

    public static ResourceLocation getTextureId() {
        return TEXTURE_ID;
    }
}
