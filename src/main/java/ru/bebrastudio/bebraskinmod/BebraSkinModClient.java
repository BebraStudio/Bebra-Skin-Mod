
package ru.bebrastudio.bebraskinmod;

import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = BebraSkinMod.MODID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = BebraSkinMod.MODID, value = Dist.CLIENT)
public class BebraSkinModClient {

    public BebraSkinModClient(ModContainer container) {
        container.registerExtensionPoint(
                IConfigScreenFactory.class,
                ConfigurationScreen::new
        );
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(SkinFileManager::loadSkin);

        BebraSkinMod.LOGGER.info("Bebra Skin Mod client initialized!");
        BebraSkinMod.LOGGER.info(
                "Minecraft player: {}",
                Minecraft.getInstance().getUser().getName()
        );
    }
}
