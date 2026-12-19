package com.blocktech.block;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public class MotionSensorBlock extends Block {
    public static final BooleanProperty POWERED = BooleanProperty.of("powered");
    private static final int DETECTION_RANGE = 8;

    public MotionSensorBlock() {
        super(AbstractBlock.Settings.create().strength(1.8f).requiresTool());
        setDefaultState(getStateManager().getDefaultState().with(POWERED, false));
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(POWERED);
    }

    @Override
    protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
        super.onBlockAdded(state, world, pos, oldState, notify);
        if (!world.isClient) world.scheduleBlockTick(pos, this, 10);
    }

    @Override
    protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        Box area = new Box(pos).expand(DETECTION_RANGE);
        boolean detected = !world.getEntitiesByClass(LivingEntity.class, area, LivingEntity::isAlive).isEmpty();
        if (state.get(POWERED) != detected) {
            world.setBlockState(pos, state.with(POWERED, detected), Block.NOTIFY_ALL);
            world.updateNeighbors(pos, this);
        }
        world.scheduleBlockTick(pos, this, 10);
    }

    @Override
    public int getWeakRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
        return state.get(POWERED) ? 15 : 0;
    }

    @Override
    public boolean emitsRedstonePower(BlockState state) {
        return true;
    }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        if (!world.isClient) {
            player.sendMessage(Text.literal("§bBlockTech • Sensor de presença"), false);
            player.sendMessage(Text.literal("§7Alcance atual: §f" + DETECTION_RANGE + " blocos"), false);
            player.sendMessage(Text.literal("§7Detecta entidades vivas mesmo atrás de paredes e envia sinal de redstone."), false);
            player.sendMessage(Text.literal("§8Ajuste de alcance por módulos de upgrade será ligado ao painel de manutenção."), false);
        }
        return ActionResult.SUCCESS;
    }
}