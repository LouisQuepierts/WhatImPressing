package net.quepierts.wip;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.CustomizeGuiOverlayEvent;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.quepierts.urbaneui.UuiRenderPipelines;
import net.quepierts.wip.gui.KeystrokesDisplayLayer;
import net.quepierts.wip.mixin.RenderPipelinesAccessor;

import static net.quepierts.wip.CommonClass.KEY_OPEN_EDITOR;

@Mod.EventBusSubscriber(modid = Constants.MODID, value = Dist.CLIENT)
public class ClientHandler {
    @SubscribeEvent
    public static void onRenderOverlay(final CustomizeGuiOverlayEvent.Chat event) {
        DeltaTracker timer = Minecraft.getInstance().getDeltaTracker();
        KeystrokesDisplayLayer.INSTANCE.render(event.getGuiGraphics(), timer);
    }

    @SubscribeEvent
    public static void onKeyPressed(final InputEvent.Key event) {
        CommonClass.handleInput(event.getKey(), event.getAction());
    }

    @SubscribeEvent
    public static void onMouseClicked(final InputEvent.MouseButton.Pre event) {
        CommonClass.handleInput(event.getButton(), event.getAction());
    }

    @SubscribeEvent
    public static void onClientSetup(final FMLClientSetupEvent event) {
        CommonClass.onClientSetup();
        RenderPipelinesAccessor.wip$register(UuiRenderPipelines.COLOR_FIELD);
    }

    @SubscribeEvent
    public static void onRegisterKeyMappings(final RegisterKeyMappingsEvent event) {
        event.register(KEY_OPEN_EDITOR.get());
    }
}
