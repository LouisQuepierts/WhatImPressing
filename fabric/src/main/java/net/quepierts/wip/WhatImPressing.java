package net.quepierts.wip;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.quepierts.wip.gui.KeystrokesDisplayLayer;

public class WhatImPressing implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        CommonClass.init();

        /*HudRenderCallback.EVENT.register(this::onRenderOverlay);
        CoreShaderRegistrationCallback.EVENT.register(this::onRegisterShader);
        KeyBindingHelper.registerKeyBinding(CommonClass.KEY_OPEN_EDITOR.get());*/

        // todo
    }



    private void onRenderOverlay(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker) {
        KeystrokesDisplayLayer.INSTANCE.render(graphics, deltaTracker);
    }
}
