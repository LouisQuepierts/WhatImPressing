package net.quepierts.wip.mixin;

import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.input.KeyEvent;
import net.quepierts.wip.CommonClass;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardHandler.class)
public class KeyboardHandlerMixin {
    @Shadow @Final private Minecraft minecraft;

    @Inject(
            method = "keyPress",
            at = @At(
                    value = "RETURN"
            )
    )
    private void wip$keyPressInject(
            final long handle,
            final int action,
            final KeyEvent event,
            final CallbackInfo ci
    ) {
        if (handle == this.minecraft.getWindow().handle()) {
            CommonClass.handleInput(event.key(), action);
        }
    }
}
