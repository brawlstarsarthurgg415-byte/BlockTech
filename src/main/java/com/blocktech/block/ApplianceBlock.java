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

/** Shared base for the new household appliances. */
public final class ApplianceBlock extends Block {
    private final String displayName;

    public ApplianceBlock(String displayName, AbstractBlock.Settings settings) {
        super(settings);
        this.displayName = displayName;
    }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        if (!world.isClient && !player.isSneaking()) {
            player.sendMessage(Text.literal("§bBlockTech • " + displayName), false);
            player.sendMessage(Text.literal("§7Use Shift + interação para abrir a bancada 3D de manutenção."), false);
        }
        return ActionResult.SUCCESS;
    }
}
