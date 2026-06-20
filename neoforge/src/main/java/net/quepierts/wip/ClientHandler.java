package net.quepierts.wip;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.InputEvent;
import net.neoforged.neoforge.client.event.RegisterRenderPipelinesEvent;
import net.quepierts.urbaneui.UuiRenderPipelines;

@EventBusSubscriber(value = Dist.CLIENT, modid = Constants.MODID)
public class ClientHandler {
    @SubscribeEvent
    public static void onKeyPressed(final InputEvent.Key event) {
        CommonClass.handleInput(event.getKey(), event.getAction());
    }

    @SubscribeEvent
    public static void onMouseClicked(final InputEvent.MouseButton.Pre event) {
        CommonClass.handleInput(event.getButton(), event.getAction());
    }

    @SubscribeEvent
    public static void onRegisterRenderPipelines(final RegisterRenderPipelinesEvent event) {
        event.registerPipeline(UuiRenderPipelines.COLOR_FIELD);
    }
}
