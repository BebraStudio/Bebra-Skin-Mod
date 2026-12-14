
package ru.bebrastudio.bebraskinmod.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.resources.PlayerSkin;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.bebrastudio.bebraskinmod.SkinFileManager;

@Mixin(PlayerInfo.class)
public class PlayerInfoMixin {

    @Inject(method = "getSkin", at = @At("HEAD"), cancellable = true)
    private void bebraskinmod$replaceSkin(
            CallbackInfoReturnable<PlayerSkin> cir
    ) {
        Minecraft minecraft = Minecraft.getInstance();

        if (!SkinFileManager.isLoaded()) {
            return;
        }

        PlayerInfo info = (PlayerInfo) (Object) this;

        if (minecraft.getConnection() == null ||
                minecraft.player == null ||
                !info.getProfile().getId().equals(
                        minecraft.player.getUUID()
                )) {
            return;
        }

        PlayerSkin.Model model = SkinFileManager.isSlimModel()
                ? PlayerSkin.Model.SLIM
                : PlayerSkin.Model.WIDE;

        cir.setReturnValue(
                new PlayerSkin(
                        SkinFileManager.getTextureId(),
                        null,
                        null,
                        null,
                        model,
                        false
                )
        );
    }
}
