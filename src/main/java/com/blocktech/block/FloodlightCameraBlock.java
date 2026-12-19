package com.blocktech.block;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class FloodlightCameraBlock extends Block {
    public FloodlightCameraBlock() {
        super(AbstractBlock.Settings.create().strength(1.8f).requiresTool());
    }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        if (!world.isClient) {
            player.sendMessage(Text.literal("§bBlockTech • Câmera com Refletor"), false);
            player.sendMessage(Text.literal("§7Dispositivo adicionado ao catálogo. Os sensores e atuadores ainda não executam automações."), false);
            player.sendMessage(Text.literal("§8ID: blocktech:floodlight_camera"), false);
        }
        return ActionResult.SUCCESS;
    }
}
