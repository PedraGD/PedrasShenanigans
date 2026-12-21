package net.pedragd.shenanigans;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;

@Mod(PedrasShenanigans.MOD_ID)
public class PedrasShenanigans {
    public static final String MOD_ID = "pedrasshenanigans";
    public static final Logger LOGGER = LogUtils.getLogger();

    public PedrasShenanigans(IEventBus modEventBus, ModContainer modContainer) {
        // modContainer.registerConfig(ModConfig.Type.LOCAL, PMConfig.SPEC);
    }
}
