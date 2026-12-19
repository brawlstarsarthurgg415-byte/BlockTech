package com.blocktech.block;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class HouseMapperBlock extends Block {
    private static final int HORIZONTAL_RADIUS = 12;
    private static final int BELOW = 4;
    private static final int ABOVE = 8;

    public HouseMapperBlock() {
        super(AbstractBlock.Settings.create().strength(3.0f).requiresTool());
    }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        if (!world.isClient) {
            Map<String, Integer> counts = new HashMap<>();
            int total = 0;
            for (int x = -HORIZONTAL_RADIUS; x <= HORIZONTAL_RADIUS; x++) {
                for (int y = -BELOW; y <= ABOVE; y++) {
                    for (int z = -HORIZONTAL_RADIUS; z <= HORIZONTAL_RADIUS; z++) {
                        if (x == 0 && y == 0 && z == 0) continue;
                        var blockState = world.getBlockState(pos.add(x, y, z));
                        if (blockState.isAir()) continue;
                        total++;
                        String id = Registries.BLOCK.getId(blockState.getBlock()).toString();
                        counts.merge(id, 1, Integer::sum);
                    }
                }
            }
            player.sendMessage(Text.literal("§dBlockTech • Mapeador de Casa"), false);
            player.sendMessage(Text.literal("§7Levantamento concluído em uma área de 25 × 13 × 25 blocos."), false);
            player.sendMessage(Text.literal("§aBlocos encontrados: " + total), false);
            counts.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue(Comparator.reverseOrder()))
                .limit(6)
                .forEach(entry -> player.sendMessage(Text.literal("§f• " + entry.getKey() + ": " + entry.getValue()), false));
            player.sendMessage(Text.literal("§8Mapa visual por cômodos e exportação serão adicionados na próxima etapa."), false);
        }
        return ActionResult.SUCCESS;
    }
}
