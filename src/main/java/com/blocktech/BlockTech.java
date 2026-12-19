package com.blocktech;

import com.blocktech.device.DeviceCatalog;
import com.blocktech.registry.ModBlockEntities;
import com.blocktech.registry.ModBlocks;
import com.blocktech.registry.ModItemGroups;
import com.blocktech.system.DeviceSystemManager;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class BlockTech implements ModInitializer {
    public static final String MOD_ID = "blocktech";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModBlocks.initialize();
        ModBlockEntities.initialize();
        ModItemGroups.initialize();
        new DeviceSystemManager().initialize();
        new DeviceCatalog().initialize();
        LOGGER.info("BlockTech device platform initialized.");
    }
}