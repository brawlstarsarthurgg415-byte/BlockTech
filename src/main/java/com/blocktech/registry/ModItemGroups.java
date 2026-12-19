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
            .icon(() -> new ItemStack(ModBlocks.SMART_HOME_PANEL))
            .displayName(Text.translatable("itemGroup.blocktech.devices"))
            .entries((context, entries) -> {
                entries.add(ModBlocks.COMPUTER);
                entries.add(ModBlocks.TELEVISION);
                entries.add(ModBlocks.SMART_HOME_PANEL);
                entries.add(ModBlocks.HOUSE_MAPPER);
            })
            .build()
    );

    public static void initialize() {
        BlockTech.LOGGER.info("Registered the BlockTech creative tab.");
    }

    private ModItemGroups() {}
}
