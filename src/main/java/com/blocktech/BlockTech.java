package com.blocktech;

import com.blocktech.registry.ModBlocks;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class BlockTech implements ModInitializer {
    public static final String MOD_ID = "blocktech";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModBlocks.initialize();
        LOGGER.info("BlockTech 0.1.0 initialized.");
    }
}
