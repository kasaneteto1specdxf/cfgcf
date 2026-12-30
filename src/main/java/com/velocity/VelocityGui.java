package com.velocity;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import java.io.IOException;

public class VelocityGui extends GuiScreen {
    private GuiButton enabled, horizontalToggle, verticalToggle, mode, reset, done;
    private boolean draggingH, draggingV;

    @Override
    public void initGui() {
        int cx = width / 2;
        int y = height / 2 - 82;
        buttonList.clear();
        enabled = addButton(1, cx - 100, y, 200, 20, "");
        horizontalToggle = addButton(2, cx - 100, y + 27, 95, 20, "");
        verticalToggle = addButton(3, cx + 5, y + 27, 95, 20, "");
        mode = addButton(4, cx - 100, y + 140, 200, 20, "");
        reset = addButton(5, cx - 100, y + 167, 95, 20, "Reset");
        done = addButton(6, cx + 5, y + 167, 95, 20, "Done");
        refreshLabels();
    }

    private GuiButton addButton(int id, int x, int y, int w, int h, String label) {
        GuiButton b = new GuiButton(id, x, y, w, h, label);
        buttonList.add(b);
        return b;
    }

    private void refreshLabels() {
        VelocitySettings s = Main.SETTINGS;
        enabled.displayString = "Velocity: " + (s.enabled ? "ON" : "OFF");
        horizontalToggle.displayString = "Horizontal: " + (s.horizontalEnabled ? "ON" : "OFF");
        verticalToggle.displayString = "Vertical: " + (s.verticalEnabled ? "ON" : "OFF");
        mode.displayString = "Mode: " + s.mode.getDisplayName();
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        drawCenteredString(fontRendererObj, "Velocity Settings", width / 2, height / 2 - 105, 0xFFFFFF);
        drawCenteredString(fontRendererObj, String.format("Horizontal  %.0f%%", Main.SETTINGS.horizontal * 100), width / 2, height / 2 - 20, 0xFFFFFF);
        drawSlider(width / 2 - 100, height / 2 - 4, Main.SETTINGS.horizontal, 0x55AAFF);
        drawCenteredString(fontRendererObj, String.format("Vertical  %.0f%%", Main.SETTINGS.vertical * 100), width / 2, height / 2 + 20, 0xFFFFFF);
        drawSlider(width / 2 - 100, height / 2 + 36, Main.SETTINGS.vertical, 0x55AAFF);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    private void drawSlider(int x, int y, float value, int color) {
        drawRect(x, y, x + 200, y + 5, 0xFF444444);
        drawRect(x, y, x + (int)(200 * value), y + 5, color);
        drawRect(x + (int)(200 * value) - 2, y - 2, x + (int)(200 * value) + 2, y + 7, 0xFFFFFFFF);
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        super.mouseClicked(mouseX, mouseY, mouseButton);
        if (mouseButton == 0) {
            int sx = width / 2 - 100;
            int syH = height / 2 - 4;
            int syV = height / 2 + 36;
            if (mouseX >= sx && mouseX <= sx + 200 && mouseY >= syH - 5 && mouseY <= syH + 10) {
                draggingH = true; updateSlider(mouseX, true);
            } else if (mouseX >= sx && mouseX <= sx + 200 && mouseY >= syV - 5 && mouseY <= syV + 10) {
                draggingV = true; updateSlider(mouseX, false);
            }
        }
    }

    @Override
    protected void mouseClickMove(int mouseX, int mouseY, int clickedMouseButton, long timeSinceLastClick) {
        super.mouseClickMove(mouseX, mouseY, clickedMouseButton, timeSinceLastClick);
        if (draggingH) updateSlider(mouseX, true);
        if (draggingV) updateSlider(mouseX, false);
    }

    @Override
    protected void mouseReleased(int mouseX, int mouseY, int state) {
        super.mouseReleased(mouseX, mouseY, state);
        if (state == 0) {
            draggingH = false; draggingV = false;
            VelocityConfig.save();
        }
    }

    private void updateSlider(int mouseX, boolean horizontal) {
        float value = Math.max(0F, Math.min(1F, (mouseX - (width / 2 - 100)) / 200F));
        if (horizontal) Main.SETTINGS.horizontal = value;
        else Main.SETTINGS.vertical = value;
    }

    @Override
    protected void actionPerformed(GuiButton button) {
        VelocitySettings s = Main.SETTINGS;
        switch (button.id) {
            case 1: s.enabled = !s.enabled; break;
            case 2: s.horizontalEnabled = !s.horizontalEnabled; break;
            case 3: s.verticalEnabled = !s.verticalEnabled; break;
            case 4: s.mode = s.mode.next(); break;
            case 5: s.reset(); break;
            case 6: mc.displayGuiScreen(null); break;
        }
        refreshLabels();
        VelocityConfig.save();
    }

    @Override
    public void onGuiClosed() { VelocityConfig.save(); }

    @Override
    public boolean doesGuiPauseGame() { return false; }
}
