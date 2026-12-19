package com.blocktech.registry;

import com.blocktech.BlockTech;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public final class ModItemGroups {
    public static final ItemGroup BLOCKTECH = Registry.register(
        Registries.ITEM_GROUP,
        Identifier.of(BlockTech.MOD_ID, "devices"),
        FabricItemGroup.builder()
            .icon(() -> new ItemStack(ModBlocks.ROUTER))
            .displayName(Text.translatable("itemGroup.blocktech.devices"))
            .entries((context, entries) -> {
                entries.add(ModBlocks.COMPUTER);
                entries.add(ModBlocks.TELEVISION);
                entries.add(ModBlocks.SMART_HOME_PANEL);
                entries.add(ModBlocks.HOUSE_MAPPER);
                entries.add(ModBlocks.HOUSE_LINKER);
                entries.add(ModBlocks.ROUTER);
                entries.add(ModBlocks.SMART_BULB);
                entries.add(ModBlocks.SMART_SPEAKER);
                entries.add(ModBlocks.SECURITY_CAMERA);
                entries.add(ModBlocks.SMART_PLUG);
                entries.add(ModBlocks.SMART_THERMOSTAT);
                entries.add(ModBlocks.SMART_DOORBELL);
                entries.add(ModBlocks.SMART_DISPLAY);
                entries.add(ModBlocks.MOTION_SENSOR);
                entries.add(ModBlocks.SMART_SMOKE_ALARM);
                entries.add(ModBlocks.FLOODLIGHT_CAMERA);
                entries.add(ModBlocks.SMART_PET_FEEDER);
                entries.add(ModBlocks.SMART_LOCK);
                entries.add(ModBlocks.FARM_ROBOT);
                entries.add(ModBlocks.PRINTER);
                entries.add(ModBlocks.SMART_FRIDGE);
                entries.add(ModBlocks.SMART_STOVE);
                entries.add(ModBlocks.SMART_WASHER);
                entries.add(ModBlocks.WATER_DISPENSER);
            })
            .build()
    );

    public static void initialize() {
        BlockTech.LOGGER.info("Registered the BlockTech creative tab.");
    }

    private ModItemGroups() {}
}
