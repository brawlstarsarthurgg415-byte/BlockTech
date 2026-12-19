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
            if (!world.isClient || !player.isSneaking()) return ActionResult.PASS;

            var block = world.getBlockState(hit.getBlockPos()).getBlock();
            var id = Registries.BLOCK.getId(block);
            if (!"blocktech".equals(id.getNamespace())) return ActionResult.PASS;

            var item = Registries.ITEM.get(id);
            if (item == Items.AIR) return ActionResult.PASS;

            MinecraftClient.getInstance().setScreen(new DeviceScreen(id.getPath(), new ItemStack(item)));
            return ActionResult.SUCCESS;
        });
    }
}
