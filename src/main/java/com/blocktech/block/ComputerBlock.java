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

public class ComputerBlock extends Block {
    public ComputerBlock() { super(AbstractBlock.Settings.create().strength(2.5f).requiresTool()); }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        if (!world.isClient) {
            player.sendMessage(Text.literal("BlockTech Computer - desktop interface planned for a future build."), false);
            player.sendMessage(Text.literal("Android browser bridge is not implemented yet."), false);
        }
        return ActionResult.SUCCESS;
    }
}
