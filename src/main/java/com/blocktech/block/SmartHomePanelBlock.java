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

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class SmartHomePanelBlock extends Block {
    private static final int RADIUS = 16;

    public SmartHomePanelBlock() {
        super(AbstractBlock.Settings.create().strength(3.0f).requiresTool());
    }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        if (!world.isClient) {
            List<String> found = new ArrayList<>();
            BlockPos.iterate(pos.add(-RADIUS, -8, -RADIUS), pos.add(RADIUS, 8, RADIUS)).forEach(check -> {
                if (found.size() < 12 && check.getSquaredDistance(pos) > 0) {
                    var id = Registries.BLOCK.getId(world.getBlockState(check).getBlock());
                    if ("blocktech".equals(id.getNamespace()) && !id.getPath().equals("smart_home_panel") && !id.getPath().equals("house_mapper")) {
                        String line = id.getPath() + " @ " + check.getX() + ", " + check.getY() + ", " + check.getZ();
                        if (!found.contains(line)) found.add(line);
                    }
                }
            });
            player.sendMessage(Text.literal("§bBlockTech • Painel da Casa Inteligente"), false);
            player.sendMessage(Text.literal("§7Área monitorada: 16 blocos ao redor."), false);
            player.sendMessage(Text.literal("§aDispositivos BlockTech encontrados: " + found.size()), false);
            if (found.isEmpty()) player.sendMessage(Text.literal("§7Nenhum dispositivo compatível por perto."), false);
            else found.forEach(line -> player.sendMessage(Text.literal("§f• " + line), false));
            player.sendMessage(Text.literal("§8Controle remoto de energia e automações será conectado aos dispositivos nas próximas etapas."), false);
        }
        return ActionResult.SUCCESS;
    }
}
