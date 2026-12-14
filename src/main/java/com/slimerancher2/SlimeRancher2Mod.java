package com.slimerancher2;

import com.slimerancher2.registry.ModBlocks;
import com.slimerancher2.registry.ModCreativeTabs;
import com.slimerancher2.registry.ModEntities;
import com.slimerancher2.registry.ModItems;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SlimeRancher2Mod implements ModInitializer {
    public static final String MOD_ID = "slimerancher2";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModBlocks.register();
        ModItems.register();
        ModEntities.register();
        ModCreativeTabs.register();
        LOGGER.info("Slime Rancher 2: Rainbow Island initialized with all 26 slimes & 6 biomes!");
    }
}
