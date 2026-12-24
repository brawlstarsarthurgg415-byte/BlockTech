package com.blocktech.client;

import com.blocktech.client.screen.DeviceScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.util.ActionResult;

public final class BlockTechClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        UseBlockCallback.EVENT.register((player, world, hand, hit) -> {
            if (!world.isClient) return ActionResult.PASS;

            var blockId = Registries.BLOCK.getId(world.getBlockState(hit.getBlockPos()).getBlock());
            if (!"blocktech".equals(blockId.getNamespace())) return ActionResult.PASS;

            if (!player.isSneaking()) {
                // Using the computer normally wears its keyboard component by 2 points.
                if ("computer".equals(blockId.getPath())) {
                    DeviceMaintenanceStore.wear("computer",
                        world.getRegistryKey().getValue().toString(),
                        hit.getBlockPos(), "keyboard", 2);
                }
                return ActionResult.PASS;
            }

            var item = Registries.ITEM.get(blockId);
            if (item == Items.AIR) return ActionResult.PASS;

            MinecraftClient.getInstance().setScreen(new DeviceScreen(
                blockId.getPath(), new ItemStack(item),
                world.getRegistryKey().getValue().toString(), hit.getBlockPos()
            ));
            return ActionResult.SUCCESS;
        });
    }
}
