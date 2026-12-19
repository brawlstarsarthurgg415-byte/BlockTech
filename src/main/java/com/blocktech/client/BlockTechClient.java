package com.blocktech.client;

import com.blocktech.client.screen.DeviceScreen;
import com.blocktech.registry.ModBlocks;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.ActionResult;

public final class BlockTechClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        UseBlockCallback.EVENT.register((player, world, hand, hit) -> {
            if (!world.isClient || !player.isSneaking()) return ActionResult.PASS;
            var block = world.getBlockState(hit.getBlockPos()).getBlock();
            String device = null;
            if (block == ModBlocks.COMPUTER) device = "computer";
            else if (block == ModBlocks.TELEVISION) device = "television";
            else if (block == ModBlocks.SMART_HOME_PANEL) device = "home";
            else if (block == ModBlocks.FARM_ROBOT) device = "farm_robot";
            else if (block == ModBlocks.MOTION_SENSOR) device = "motion_sensor";
            if (device == null) return ActionResult.PASS;
            MinecraftClient.getInstance().setScreen(new DeviceScreen(device));
            return ActionResult.SUCCESS;
        });
    }
}
