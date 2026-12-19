package com.blocktech.client.screen;

import com.blocktech.client.DeviceMaintenanceStore;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;
import net.minecraft.util.math.RotationAxis;

import java.util.List;

public final class DeviceScreen extends Screen {
    private static final int PAGE_SIZE = 5;
    private final String device;
    private final ItemStack modelStack;
    private final List<DevicePartCatalog.Part> parts;
    private int selectedIndex = 0;
    private int page = 0;
    private float rotation = -25.0f;

    public DeviceScreen(String device, ItemStack modelStack) {
        super(Text.literal("BlockTech • Manutenção 3D"));
        this.device = device;
        this.modelStack = modelStack.copy();
        this.parts = DevicePartCatalog.forDevice(device);
    }

    private DevicePartCatalog.Part selectedPart() {
        return parts.get(Math.max(0, Math.min(selectedIndex, parts.size() - 1)));
    }

    @Override
    protected void init() {
        clearChildren();
        int panelWidth = Math.min(340, width - 8);
        int panelHeight = Math.min(230, height - 8);
        int left = (width - panelWidth) / 2;
        int top = (height - panelHeight) / 2;

        int rows = Math.min(PAGE_SIZE, parts.size() - page * PAGE_SIZE);
        for (int i = 0; i < rows; i++) {
            int index = page * PAGE_SIZE + i;
            DevicePartCatalog.Part part = parts.get(index);
            int buttonY = top + 38 + i * 19;
            addDrawableChild(ButtonWidget.builder(
                Text.literal((index == selectedIndex ? "» " : "") + part.name()),
                button -> selectedIndex = index
            ).dimensions(left + 7, buttonY, 105, 17).build());
        }

        if (page > 0) {
            addDrawableChild(ButtonWidget.builder(Text.literal("‹"), button -> {
                page--;
                selectedIndex = Math.min(selectedIndex, parts.size() - 1);
                init();
            }).dimensions(left + 7, top + 137, 48, 17).build());
        }
        if ((page + 1) * PAGE_SIZE < parts.size()) {
            addDrawableChild(ButtonWidget.builder(Text.literal("›"), button -> {
                page++;
                selectedIndex = page * PAGE_SIZE;
                init();
            }).dimensions(left + 64, top + 137, 48, 17).build());
        }

        int detailX = left + panelWidth - 112;
        addDrawableChild(ButtonWidget.builder(Text.literal("Reparar"), button -> {
            DeviceMaintenanceStore.repair(device, selectedPart().id());
        }).dimensions(detailX, top + 160, 51, 18).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Melhorar"), button -> {
            DeviceMaintenanceStore.upgrade(device, selectedPart().id());
        }).dimensions(detailX + 55, top + 160, 51, 18).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Girar ‹"), button -> rotation -= 25.0f)
            .dimensions(left + 119, top + 164, 49, 18).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Girar ›"), button -> rotation += 25.0f)
            .dimensions(left + 173, top + 164, 49, 18).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Fechar"), button -> close())
            .dimensions(left + panelWidth - 70, top + panelHeight - 24, 63, 18).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        int panelWidth = Math.min(340, width - 8);
        int panelHeight = Math.min(230, height - 8);
        int left = (width - panelWidth) / 2;
        int top = (height - panelHeight) / 2;
        int detailX = left + panelWidth - 112;
        int detailWidth = 105;

        context.fill(left, top, left + panelWidth, top + panelHeight, 0xF018202B);
        context.fill(left + 5, top + 31, left + 116, top + 158, 0xD0202C3B);
        context.fill(left + 119, top + 31, left + panelWidth - 118, top + 158, 0xD0202C3B);
        context.fill(detailX - 4, top + 31, left + panelWidth - 6, top + 158, 0xD0202C3B);

        context.drawCenteredTextWithShadow(textRenderer, title(), width / 2, top + 9, 0x62D6FF);
        context.drawText(textRenderer, Text.literal("Peças"), left + 10, top + 20, 0xFFFFFF, false);
        context.drawText(textRenderer, Text.literal("Prévia 3D"), left + 144, top + 20, 0xFFFFFF, false);
        context.drawText(textRenderer, Text.literal("Componente"), detailX, top + 20, 0xFFFFFF, false);
        context.drawText(textRenderer, Text.literal("Salvo localmente • protótipo"), left + 8, top + panelHeight - 17, 0x9AA8B8, false);

        // Render the registered Minecraft block item model with a rotatable 3D GUI transform.
        MatrixStack matrices = context.getMatrices();
        matrices.push();
        matrices.translate(left + 168.0, top + 91.0, 120.0);
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-22.0f));
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(rotation));
        matrices.scale(3.0f, 3.0f, 3.0f);
        context.drawItem(modelStack, -8, -8);
        matrices.pop();

        DevicePartCatalog.Part selected = selectedPart();
        context.drawText(textRenderer, Text.literal(selected.name()), detailX, top + 39, 0xFFFFFF, false);
        List<OrderedText> lines = textRenderer.wrapLines(Text.literal(selected.description()), detailWidth);
        int lineY = top + 53;
        for (int i = 0; i < Math.min(lines.size(), 5); i++) {
            context.drawText(textRenderer, lines.get(i), detailX, lineY, 0xC4D0DD, false);
            lineY += 10;
        }
        int condition = DeviceMaintenanceStore.condition(device, selected.id());
        int level = DeviceMaintenanceStore.level(device, selected.id());
        context.drawText(textRenderer, Text.literal("Estado: " + condition + "%"), detailX, top + 116, 0x8BE0B0, false);
        context.drawText(textRenderer, Text.literal("Nível: " + level + "/5"), detailX, top + 129, 0x8BE0B0, false);
        context.drawText(textRenderer, Text.literal("Dados desta tela ainda"), detailX, top + 143, 0x9AA8B8, false);
        context.drawText(textRenderer, Text.literal("não alteram o servidor."), detailX, top + 153, 0x9AA8B8, false);

        super.render(context, mouseX, mouseY, delta);
    }

    private Text title() {
        String name = device.replace('_', ' ');
        return Text.literal("BlockTech • " + Character.toUpperCase(name.charAt(0)) + name.substring(1));
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
