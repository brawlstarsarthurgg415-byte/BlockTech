package com.blocktech.block;

import com.blocktech.block.entity.FarmRobotBlockEntity;
import com.blocktech.registry.ModBlockEntities;
import com.mojang.serialization.MapCodec;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.BlockRenderType;
import net.minecraft.block.BlockState;
import net.minecraft.block.BlockWithEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class FarmRobotBlock extends BlockWithEntity {
    public FarmRobotBlock(AbstractBlock.Settings settings) { super(settings); }

    @Override
    protected MapCodec<? extends BlockWithEntity> getCodec() { return createCodec(FarmRobotBlock::new); }

    @Override
    public BlockEntity createBlockEntity(BlockPos pos, BlockState state) { return new FarmRobotBlockEntity(pos, state); }

    @Override
    protected BlockRenderType getRenderType(BlockState state) { return BlockRenderType.MODEL; }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
        return validateTicker(type, ModBlockEntities.FARM_ROBOT, FarmRobotBlockEntity::tick);
    }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        if (!world.isClient && !player.isSneaking() && world.getBlockEntity(pos) instanceof FarmRobotBlockEntity robot) {
            robot.cycleRadius();
            player.sendMessage(Text.literal("§bBlockTech • Alcance de trabalho: §f" + robot.getRadius() + " blocos"), false);
            player.sendMessage(Text.literal("§7Use Shift + toque para abrir as opções do robô."), false);
        }
        return ActionResult.SUCCESS;
    }
}
