package com.blocktech.client.screen;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class DeviceScreen extends Screen {
    private final String device;
    private String page = "home";

    public DeviceScreen(String device) {
        super(Text.literal("BlockTech"));
        this.device = device;
    }

    @Override
    protected void init() {
        clearChildren();
        int left = width / 2 - 100;
        int top = height / 2 - 38;
        if (device.equals("computer")) {
            addDrawableChild(ButtonWidget.builder(Text.literal("Área de trabalho"), b -> page = "desktop").dimensions(left, top, 200, 20).build());
            addDrawableChild(ButtonWidget.builder(Text.literal("Arquivos locais"), b -> page = "files").dimensions(left, top + 25, 200, 20).build());
            addDrawableChild(ButtonWidget.builder(Text.literal("Configurações"), b -> page = "settings").dimensions(left, top + 50, 200, 20).build());
        } else if (device.equals("television")) {
            addDrawableChild(ButtonWidget.builder(Text.literal("Biblioteca de mídia"), b -> page = "media").dimensions(left, top, 200, 20).build());
            addDrawableChild(ButtonWidget.builder(Text.literal("Entradas"), b -> page = "inputs").dimensions(left, top + 25, 200, 20).build());
            addDrawableChild(ButtonWidget.builder(Text.literal("Configurações"), b -> page = "settings").dimensions(left, top + 50, 200, 20).build());
        } else if (device.equals("home")) {
            addDrawableChild(ButtonWidget.builder(Text.literal("Dispositivos próximos"), b -> page = "devices").dimensions(left, top, 200, 20).build());
            addDrawableChild(ButtonWidget.builder(Text.literal("Automações"), b -> page = "automation").dimensions(left, top + 25, 200, 20).build());
            addDrawableChild(ButtonWidget.builder(Text.literal("Configurações"), b -> page = "settings").dimensions(left, top + 50, 200, 20).build());
        } else {
            addDrawableChild(ButtonWidget.builder(Text.literal("Estado e tarefas"), b -> page = "tasks").dimensions(left, top, 200, 20).build());
            addDrawableChild(ButtonWidget.builder(Text.literal("Melhorias"), b -> page = "upgrades").dimensions(left, top + 25, 200, 20).build());
            addDrawableChild(ButtonWidget.builder(Text.literal("Configurações"), b -> page = "settings").dimensions(left, top + 50, 200, 20).build());
        }
        addDrawableChild(ButtonWidget.builder(Text.literal("Fechar"), b -> close()).dimensions(left, top + 82, 200, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        context.fill(width / 2 - 125, height / 2 - 105, width / 2 + 125, height / 2 + 112, 0xE018202B);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal(title()), width / 2, height / 2 - 91, 0x55D9FF);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal(description()), width / 2, height / 2 + 65, 0xFFFFFF);
        super.render(context, mouseX, mouseY, delta);
    }

    private String title() {
        return switch (device) {
            case "computer" -> "BlockTech • Computador";
            case "television" -> "BlockTech • TV";
            case "home" -> "BlockTech • Casa inteligente";
            case "farm_robot" -> "BlockTech • Robô agrícola";
            default -> "BlockTech • Sensor";
        };
    }

    private String description() {
        return switch (page) {
            case "desktop" -> "Área de trabalho local • aplicativos ainda não instalados";
            case "files" -> "Arquivos: config/blocktech/computer";
            case "media" -> "Mídia: config/blocktech/videos • leitor ainda não conectado";
            case "inputs" -> "Entradas de mídia • nenhuma fonte conectada";
            case "devices" -> "A lista completa será carregada pelo painel do mundo";
            case "automation" -> "Automações locais • configuração ainda não conectada";
            case "tasks" -> "Robô agrícola: colhe plantações maduras na área";
            case "upgrades" -> "Melhorias disponíveis: alcance e capacidade (em desenvolvimento)";
            case "settings" -> "Configurações do dispositivo BlockTech";
            default -> "Interface local BlockTech";
        };
    }

    @Override
    public boolean shouldPause() { return false; }
}
