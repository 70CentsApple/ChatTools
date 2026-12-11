package net.apple70cents.chattools.utils;

import net.minecraft.client.gui.screens.Overlay;
import net.minecraft.client.gui.screens.Screen;

//? if >=26.1 {
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jspecify.annotations.NonNull;
//?} elif >=1.20 {
/*import net.minecraft.client.gui.GuiGraphics;
*///?} else {
/*import com.mojang.blaze3d.vertex.PoseStack;
*///?}

/**
 * @author 70CentsApple
 */
public abstract class ScreenOverlayHelper extends Overlay {

    private final Overlay oldOverlay;
    private final Screen screenToOpen;

    public ScreenOverlayHelper(Screen screenToOpen) {
        this.oldOverlay = McUtils.getOverlay();
        this.screenToOpen = screenToOpen;
    }

//? if >=26.4 {
    public void extractRenderState(@NonNull GuiGraphicsExtractor context) {
//?} elif >=26.1 {
    /*public void extractRenderState(GuiGraphicsExtractor context, int mouseX, int mouseY, float delta) {
*///?} elif >=1.20 {
    /*public void render(GuiGraphics context, int mouseX, int mouseY, float delta) {
*///?} else {
    /*public void render(PoseStack context, int mouseX, int mouseY, float delta) {
*///?}
        if (McUtils.getScreen() == null) {
            McUtils.setScreen(screenToOpen);
            McUtils.setOverlay(oldOverlay);
        }
    }
}
