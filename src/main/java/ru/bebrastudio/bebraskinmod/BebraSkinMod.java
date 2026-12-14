package ru.bebrastudio.bebraskinmod;

import com.mojang.logging.LogUtils;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(BebraSkinMod.MODID)
public class BebraSkinMod {

    public static final String MODID = "bebraskinmod";
    public static final Logger LOGGER = LogUtils.getLogger();

    public BebraSkinMod() {
        LOGGER.info("Bebra Skin Mod loaded!");
    }
}
