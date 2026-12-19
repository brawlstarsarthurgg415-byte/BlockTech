package com.blocktech.block;

import net.minecraft.block.Block;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;

public class TelevisionBlock extends Block {
    public TelevisionBlock() { super(AbstractBlock.Settings.create().strength(2.0f).requiresTool()); }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        if (!world.isClient) {
            player.sendMessage(Text.literal("BlockTech TV - media player planned for a future build."), false);
            player.sendMessage(Text.literal("Planned media folder: .minecraft/config/blocktech/videos"), false);
        }
        return ActionResult.SUCCESS;
    }
}
