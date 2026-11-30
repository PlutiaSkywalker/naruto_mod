package net.narutomod;

import com.mojang.logging.LogUtils;
import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;

@Mod(NarutoMod.MOD_ID)
public class NarutoMod {

    public static final String MOD_ID = "narutomod";
    public static final Logger LOGGER = LogUtils.getLogger();

    public NarutoMod() {
        LOGGER.info("Naruto Mod 1.20.1 initialized.");
    }
}
