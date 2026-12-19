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

public class SecurityCameraBlock extends Block {
    public SecurityCameraBlock() {
        super(AbstractBlock.Settings.create().strength(1.8f).requiresTool());
    }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        if (!world.isClient) {
            player.sendMessage(Text.literal("§bBlockTech • Câmera de Segurança"), false);
            player.sendMessage(Text.literal("§7Dispositivo registrado. Integração de rede e controles avançados serão adicionados na próxima etapa."), false);
            player.sendMessage(Text.literal("§8Identificador: blocktech:security_camera"), false);
        }
        return ActionResult.SUCCESS;
    }
}
