package com.blocktech.registry;

import com.blocktech.BlockTech;
import com.blocktech.block.ComputerBlock;
import com.blocktech.block.HouseMapperBlock;
import com.blocktech.block.SmartHomePanelBlock;
import com.blocktech.block.TelevisionBlock;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public final class ModBlocks {
    public static final Block TELEVISION = register("television", new TelevisionBlock());
    public static final Block COMPUTER = register("computer", new ComputerBlock());
    public static final Block SMART_HOME_PANEL = register("smart_home_panel", new SmartHomePanelBlock());
    public static final Block HOUSE_MAPPER = register("house_mapper", new HouseMapperBlock());

    private static Block register(String name, Block block) {
        Identifier id = Identifier.of(BlockTech.MOD_ID, name);
        Registry.register(Registries.BLOCK, id, block);
        Registry.register(Registries.ITEM, id, new BlockItem(block, new Item.Settings()));
        return block;
    }

    public static void initialize() {
        BlockTech.LOGGER.info("Registering BlockTech devices and home tools.");
    }

    private ModBlocks() {}
}
