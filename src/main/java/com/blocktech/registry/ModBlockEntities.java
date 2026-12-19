package com.blocktech.registry;

import com.blocktech.BlockTech;
import com.blocktech.block.entity.FarmRobotBlockEntity;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public final class ModBlockEntities {
    public static final BlockEntityType<FarmRobotBlockEntity> FARM_ROBOT = Registry.register(
        Registries.BLOCK_ENTITY_TYPE,
        Identifier.of(BlockTech.MOD_ID, "farm_robot"),
        FabricBlockEntityTypeBuilder.create(FarmRobotBlockEntity::new, ModBlocks.FARM_ROBOT).build()
    );

    public static void initialize() {
        BlockTech.LOGGER.info("Registered BlockTech automation robot block entities.");
    }

    private ModBlockEntities() {}
}