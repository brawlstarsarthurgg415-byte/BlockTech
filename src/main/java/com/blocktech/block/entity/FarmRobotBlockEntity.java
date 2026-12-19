package com.blocktech.block.entity;

import com.blocktech.registry.ModBlockEntities;
import net.minecraft.block.BlockState;
import net.minecraft.block.CropBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class FarmRobotBlockEntity extends BlockEntity {
    private static final int[] RANGES = {4, 8, 12, 16};
    private int radius = 4;
    private int tickCounter = 0;
    private boolean active = true;

    public FarmRobotBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.FARM_ROBOT, pos, state);
    }

    public static void tick(World world, BlockPos pos, BlockState state, FarmRobotBlockEntity robot) {
        if (world.isClient || !robot.active) return;
        if (++robot.tickCounter < 40) return;
        robot.tickCounter = 0;

        int r = robot.radius;
        for (int y = -1; y <= 2; y++) {
            for (int x = -r; x <= r; x++) {
                for (int z = -r; z <= r; z++) {
                    BlockPos target = pos.add(x, y, z);
                    BlockState cropState = world.getBlockState(target);
                    if (cropState.getBlock() instanceof CropBlock crop && crop.isMature(cropState)) {
                        world.breakBlock(target, true);
                        return;
                    }
                }
            }
        }
    }

    public boolean isActive() {
        return active;
    }

    public int getRadius() {
        return radius;
    }

    public void toggleActive() {
        active = !active;
        tickCounter = 0;
        markDirty();
    }

    public void cycleRadius() {
        int next = 0;
        for (int i = 0; i < RANGES.length; i++) {
            if (RANGES[i] == radius) next = (i + 1) % RANGES.length;
        }
        radius = RANGES[next];
        markDirty();
    }

    @Override
    protected void writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        super.writeNbt(nbt, registryLookup);
        nbt.putInt("WorkRadius", radius);
        nbt.putBoolean("RobotActive", active);
    }

    @Override
    protected void readNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        super.readNbt(nbt, registryLookup);
        int stored = nbt.getInt("WorkRadius");
        radius = (stored == 8 || stored == 12 || stored == 16) ? stored : 4;
        active = !nbt.contains("RobotActive") || nbt.getBoolean("RobotActive");
    }
}