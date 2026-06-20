package net.quepierts.wip;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.renderer.RenderPipelines;
import net.quepierts.urbaneui.UuiRenderPipelines;
import net.quepierts.wip.gui.KeystrokesDisplayLayer;

public class WhatImPressing implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        CommonClass.init();

        HudElementRegistry.addFirst(KeystrokesDisplayLayer.LOCATION, KeystrokesDisplayLayer.INSTANCE::render);
        RenderPipelines.register(UuiRenderPipelines.COLOR_FIELD);
        KeyBindingHelper.registerKeyBinding(CommonClass.KEY_OPEN_EDITOR.get());
    }
}
