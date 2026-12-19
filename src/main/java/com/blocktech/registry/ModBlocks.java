package com.blocktech.registry;

import com.blocktech.BlockTech;
import com.blocktech.block.ApplianceBlock;
import com.blocktech.block.ComputerBlock;
import com.blocktech.block.FarmRobotBlock;
import com.blocktech.block.HouseMapperBlock;
import com.blocktech.block.SmartHomePanelBlock;
import com.blocktech.block.TelevisionBlock;
import com.blocktech.block.SmartLockBlock;
import com.blocktech.block.PetFeederBlock;
import com.blocktech.block.FloodlightCameraBlock;
import com.blocktech.block.SmokeAlarmBlock;
import com.blocktech.block.MotionSensorBlock;
import com.blocktech.block.SmartDisplayBlock;
import com.blocktech.block.SmartDoorbellBlock;
import com.blocktech.block.ThermostatBlock;
import com.blocktech.block.SmartPlugBlock;
import com.blocktech.block.SecurityCameraBlock;
import com.blocktech.block.SmartSpeakerBlock;
import com.blocktech.block.SmartBulbBlock;
import com.blocktech.block.RouterBlock;
import net.minecraft.block.Block;
import net.minecraft.block.AbstractBlock;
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
    public static final Block HOUSE_LINKER = register("house_linker", new ApplianceBlock("Vinculador de Casa", AbstractBlock.Settings.create().strength(2.5f).requiresTool()));
    public static final Block ROUTER = register("router", new RouterBlock());
    public static final Block SMART_BULB = register("smart_bulb", new SmartBulbBlock());
    public static final Block SMART_SPEAKER = register("smart_speaker", new SmartSpeakerBlock());
    public static final Block SECURITY_CAMERA = register("security_camera", new SecurityCameraBlock());
    public static final Block SMART_PLUG = register("smart_plug", new SmartPlugBlock());
    public static final Block SMART_THERMOSTAT = register("smart_thermostat", new ThermostatBlock());
    public static final Block SMART_DOORBELL = register("smart_doorbell", new SmartDoorbellBlock());
    public static final Block SMART_DISPLAY = register("smart_display", new SmartDisplayBlock());
    public static final Block MOTION_SENSOR = register("motion_sensor", new MotionSensorBlock());
    public static final Block SMART_SMOKE_ALARM = register("smart_smoke_alarm", new SmokeAlarmBlock());
    public static final Block FLOODLIGHT_CAMERA = register("floodlight_camera", new FloodlightCameraBlock());
    public static final Block SMART_PET_FEEDER = register("smart_pet_feeder", new PetFeederBlock());
    public static final Block SMART_LOCK = register("smart_lock", new SmartLockBlock());
    public static final Block FARM_ROBOT = register("farm_robot", new FarmRobotBlock(AbstractBlock.Settings.create().strength(3.0f).requiresTool()));

    public static final Block PRINTER = register("printer", new ApplianceBlock("Impressora 3D inteligente", AbstractBlock.Settings.create().strength(2.5f).requiresTool()));
    public static final Block SMART_FRIDGE = register("smart_fridge", new ApplianceBlock("Geladeira Inteligente", AbstractBlock.Settings.create().strength(3.0f).requiresTool()));
    public static final Block SMART_STOVE = register("smart_stove", new ApplianceBlock("Fogão Inteligente", AbstractBlock.Settings.create().strength(3.0f).requiresTool()));
    public static final Block SMART_WASHER = register("smart_washer", new ApplianceBlock("Lavadora Inteligente", AbstractBlock.Settings.create().strength(3.0f).requiresTool()));
    public static final Block WATER_DISPENSER = register("water_dispenser", new ApplianceBlock("Bebedouro Inteligente", AbstractBlock.Settings.create().strength(2.0f).requiresTool()));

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
