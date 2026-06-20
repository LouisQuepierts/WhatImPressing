package net.quepierts.wip;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.quepierts.urbaneui.UuiRenderPipelines;
import net.quepierts.wip.gui.KeystrokesDisplayLayer;
import org.jspecify.annotations.NonNull;

public class WhatImPressing implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        CommonClass.init();

        // todo
        RenderPipelines.register(UuiRenderPipelines.COLOR_FIELD);
        KeyMappingHelper.registerKeyMapping(CommonClass.KEY_OPEN_EDITOR.get());
        HudElementRegistry.addLast(KeystrokesDisplayLayer.LOCATION, (guiGraphicsExtractor, deltaTracker) -> KeystrokesDisplayLayer.INSTANCE.render(guiGraphicsExtractor, deltaTracker));
    }
}
