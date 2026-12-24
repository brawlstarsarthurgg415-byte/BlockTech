package com.blocktech.client.screen;

import com.blocktech.client.DeviceMaintenanceStore;
import com.blocktech.client.MaintenancePartState;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RotationAxis;

import java.util.List;

public final class DeviceScreen extends Screen {
    private final String device;
    private final ItemStack modelStack;
    private final String dimension;
    private final BlockPos position;
    private final List<DevicePartCatalog.Part> parts;
    private int selectedIndex;
    private float rotation = -25.0f;
    private boolean draggingPreview;
    private double previousMouseX;
    private String feedback = "Estado salvo neste cliente.";

    public DeviceScreen(String device, ItemStack modelStack, String dimension, BlockPos position) {
        super(Text.literal("BlockTech • Manutenção"));
        this.device = device;
        this.modelStack = modelStack.copy();
        this.dimension = dimension;
        this.position = position.toImmutable();
        this.parts = DevicePartCatalog.forDevice(device);
    }

    private DevicePartCatalog.Part selectedPart() {
        return parts.get(Math.max(0, Math.min(selectedIndex, parts.size() - 1)));
    }

    private int sideWidth() {
        return Math.min(94, Math.max(68, (int) (Math.min(400, width - 8) * 0.25)));
    }

    private int detailWidth() {
        return Math.min(112, Math.max(82, (int) (Math.min(400, width - 8) * 0.27)));
    }

    private int panelWidth() { return Math.min(400, width - 8); }
    private int panelHeight() { return Math.min(292, height - 8); }
    private int panelLeft() { return (width - panelWidth()) / 2; }
    private int panelTop() { return (height - panelHeight()) / 2; }
    private int previewLeft() { return panelLeft() + sideWidth() + 5; }
    private int previewRight() { return panelLeft() + panelWidth() - detailWidth() - 5; }
    private int previewTop() { return panelTop() + 39; }
    private int previewBottom() { return panelTop() + panelHeight() - 54; }

    @Override
    protected void init() {
        clearChildren();
        int left = panelLeft();
        int top = panelTop();
        int side = sideWidth();
        int detail = detailWidth();
        int rowY = top + 39;
        int rowHeight = 20;

        for (int i = 0; i < parts.size(); i++) {
            final int index = i;
            DevicePartCatalog.Part part = parts.get(i);
            addDrawableChild(ButtonWidget.builder(
                Text.literal((i == selectedIndex ? "» " : "") + part.name()),
                button -> selectedIndex = index
            ).dimensions(left + 5, rowY + i * rowHeight, Math.max(58, side - 10), 18).build());
        }

        int actionsY = top + panelHeight() - 43;
        int detailX = left + panelWidth() - detail + 1;
        addDrawableChild(ButtonWidget.builder(Text.literal("Reparar"), button -> {
            boolean saved = DeviceMaintenanceStore.repair(device, dimension, position, selectedPart().id());
            feedback = saved ? "Peça reparada e salva." : "Sem desgaste ou falha ao salvar.";
        }).dimensions(detailX, actionsY, Math.max(58, (detail - 8) / 2), 19).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Melhorar"), button -> {
            boolean saved = DeviceMaintenanceStore.upgrade(device, dimension, position, selectedPart().id());
            feedback = saved ? "Nível melhorado e salvo." : "Limite atingido, peça danificada ou falha ao salvar.";
        }).dimensions(detailX + Math.max(58, (detail - 8) / 2) + 3, actionsY,
            Math.max(58, (detail - 8) / 2), 19).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("⟲"), button -> rotation -= 18.0f)
            .dimensions(previewLeft() + 4, actionsY, 27, 19).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("⟳"), button -> rotation += 18.0f)
            .dimensions(previewLeft() + 35, actionsY, 27, 19).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Fechar"), button -> close())
            .dimensions(left + panelWidth() - 58, top + panelHeight() - 21, 53, 17).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        int left = panelLeft();
        int top = panelTop();
        int right = left + panelWidth();
        int bottom = top + panelHeight();
        int detailX = left + panelWidth() - detailWidth() + 1;

        context.fill(left, top, right, bottom, 0xF018202B);
        context.fill(left + 4, top + 34, left + sideWidth(), bottom - 50, 0xD0202C3B);
        context.fill(previewLeft(), top + 34, previewRight(), bottom - 50, 0xD0202C3B);
        context.fill(detailX - 3, top + 34, right - 4, bottom - 50, 0xD0202C3B);
        context.drawCenteredTextWithShadow(textRenderer, title(), width / 2, top + 8, 0x62D6FF);
        context.drawText(textRenderer, Text.literal("Peças"), left + 8, top + 21, 0xFFFFFF, false);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal("Aparelho 3D"), (previewLeft() + previewRight()) / 2, top + 21, 0xFFFFFF);
        context.drawText(textRenderer, Text.literal("Componente"), detailX, top + 21, 0xFFFFFF, false);

        // The actual registered block item model is rendered here, not an emoji or icon.
        MatrixStack matrices = context.getMatrices();
        matrices.push();
        matrices.translate((previewLeft() + previewRight()) / 2.0, (previewTop() + previewBottom()) / 2.0, 120.0);
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-22.0f));
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(rotation));
        matrices.scale(3.0f, 3.0f, 3.0f);
        context.drawItem(modelStack, -8, -8);
        matrices.pop();

        drawPartHotspots(context);
        DevicePartCatalog.Part selected = selectedPart();
        MaintenancePartState state = DeviceMaintenanceStore.state(device, dimension, position, selected.id());
        context.drawText(textRenderer, Text.literal(selected.name()), detailX, top + 43, 0xFFFFFF, false);
        int textWidth = Math.max(40, detailWidth() - 8);
        List<net.minecraft.text.OrderedText> lines =
            textRenderer.wrapLines(Text.literal(selected.description()), textWidth);
        int lineY = top + 58;
        for (int i = 0; i < Math.min(lines.size(), 5); i++) {
            context.drawText(textRenderer, lines.get(i), detailX, lineY, 0xC4D0DD, false);
            lineY += 10;
        }

        int conditionColor = state.condition() >= 70 ? 0x8BE0B0 : state.condition() >= 30 ? 0xFFD27A : 0xFF8B8B;
        String conditionLabel = state.condition() >= 70 ? "Bom" : state.condition() >= 30 ? "Atenção" : "Crítico";
        context.drawText(textRenderer, Text.literal("Estado: " + conditionLabel), detailX, top + 116, conditionColor, false);
        context.drawText(textRenderer, Text.literal("Durabilidade: " + state.condition() + "%"), detailX, top + 130, 0xFFFFFF, false);
        context.drawText(textRenderer, Text.literal("Nível: " + state.level() + "/5"), detailX, top + 144, 0xFFFFFF, false);
        context.drawText(textRenderer, Text.literal(state.needsRepair() ? "Reparo disponível" : "Sem reparo pendente"),
            detailX, top + 161, 0xAFC5D8, false);
        context.drawText(textRenderer, Text.literal(state.canUpgrade() ? "Melhoria disponível" : "Melhoria bloqueada"),
            detailX, top + 174, 0xAFC5D8, false);

        context.drawText(textRenderer, Text.literal("Arraste o modelo para girar • toque numa peça para selecionar"),
            left + 7, bottom - 34, 0xB7C6D8, false);
        context.drawText(textRenderer, Text.literal(feedback), left + 7, bottom - 12, 0x9AD8FF, false);
        super.render(context, mouseX, mouseY, delta);
    }

    private void drawPartHotspots(DrawContext context) {
        int x = previewLeft();
        int y = previewTop();
        int w = Math.max(1, previewRight() - previewLeft());
        int h = Math.max(1, previewBottom() - previewTop());
        for (int i = 0; i < parts.size(); i++) {
            DevicePartCatalog.Hotspot hit = parts.get(i).hotspot();
            if (hit == null) continue;
            int x1 = x + Math.round(hit.x() * w);
            int y1 = y + Math.round(hit.y() * h);
            int x2 = x + Math.round((hit.x() + hit.width()) * w);
            int y2 = y + Math.round((hit.y() + hit.height()) * h);
            boolean selected = i == selectedIndex;
            context.fill(x1, y1, x2, y2, selected ? 0x503EDBFF : 0x182D9BC7);
            int border = selected ? 0xFF4AD8FF : 0x806EB6D8;
            context.fill(x1, y1, x2, y1 + 1, border);
            context.fill(x1, y2 - 1, x2, y2, border);
            context.fill(x1, y1, x1 + 1, y2, border);
            context.fill(x2 - 1, y1, x2, y2, border);
        }
    }

    private int partAtPreview(double mouseX, double mouseY) {
        int x = previewLeft();
        int y = previewTop();
        int w = Math.max(1, previewRight() - previewLeft());
        int h = Math.max(1, previewBottom() - previewTop());
        for (int i = parts.size() - 1; i >= 0; i--) {
            DevicePartCatalog.Hotspot hit = parts.get(i).hotspot();
            if (hit == null) continue;
            double x1 = x + hit.x() * w, y1 = y + hit.y() * h;
            double x2 = x + (hit.x() + hit.width()) * w;
            double y2 = y + (hit.y() + hit.height()) * h;
            if (mouseX >= x1 && mouseX <= x2 && mouseY >= y1 && mouseY <= y2) return i;
        }
        return -1;
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0 && mouseX >= previewLeft() && mouseX <= previewRight()
                && mouseY >= previewTop() && mouseY <= previewBottom()) {
            int hit = partAtPreview(mouseX, mouseY);
            if (hit >= 0) selectedIndex = hit;
            draggingPreview = true;
            previousMouseX = mouseX;
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        if (draggingPreview && button == 0) {
            rotation += (float) (deltaX * 0.9);
            previousMouseX = mouseX;
            return true;
        }
        return super.mouseDragged(mouseX, mouseY, button, deltaX, deltaY);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (button == 0 && draggingPreview) {
            draggingPreview = false;
            return true;
        }
        return super.mouseReleased(mouseX, mouseY, button);
    }

    private Text title() {
        String name = device.replace('_', ' ');
        return Text.literal("BlockTech • " + Character.toUpperCase(name.charAt(0)) + name.substring(1));
    }

    @Override
    public boolean shouldPause() { return false; }
}
