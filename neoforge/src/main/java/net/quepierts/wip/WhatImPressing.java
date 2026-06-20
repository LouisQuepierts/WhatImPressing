package net.quepierts.wip;


import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.gui.GuiLayer;
import net.quepierts.wip.gui.KeystrokesDisplayLayer;
import org.jspecify.annotations.NonNull;

import static net.quepierts.wip.CommonClass.KEY_OPEN_EDITOR;

@Mod(value = Constants.MODID, dist = Dist.CLIENT)
public class WhatImPressing {

    public WhatImPressing(IEventBus bus) {
        // This method is invoked by the NeoForge mod loader when it is ready
        // to load your mod. You can access NeoForge and Common code in this
        // project.

        // Use NeoForge to bootstrap the Common mod.
        Constants.LOG.info("Hello NeoForge world!");
        CommonClass.init();

        bus.addListener(this::onClientSetup);
        bus.addListener(this::onRegisterGuiLayers);
        bus.addListener(this::onRegisterKeyMappings);
    }

    private void onClientSetup(final FMLClientSetupEvent event) {
        CommonClass.onClientSetup();
    }

    private void onRegisterKeyMappings(final RegisterKeyMappingsEvent event) {
        event.register(KEY_OPEN_EDITOR.get());
    }

    private void onRegisterGuiLayers(final RegisterGuiLayersEvent event) {
        event.registerAboveAll(KeystrokesDisplayLayer.LOCATION, new GuiLayer() {
            @Override
            public void render(
                    final @NonNull GuiGraphicsExtractor guiGraphics,
                    final @NonNull DeltaTracker deltaTracker
            ) {
                KeystrokesDisplayLayer.INSTANCE.render(guiGraphics, deltaTracker);
            }
        });
    }

    /*private void onRegisterShader(final RegisterShadersEvent event)  {
        ResourceProvider provider = event.getResourceProvider();

        try {
            event.registerShader(
                    new ShaderInstance(
                            provider,
                            Identifier.fromNamespaceAndPath("urbaneui", "color_field"),
                            DefaultVertexFormat.POSITION_TEX_COLOR
                    ),
                    Shaders::setColorFieldShader
            );
        } catch (Exception e) {
            Constants.LOG.error("Cannot load shader for urbaneui", e);
        }
    }*/
}
