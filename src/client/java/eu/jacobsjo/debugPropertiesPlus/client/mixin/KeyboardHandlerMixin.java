package eu.jacobsjo.debugPropertiesPlus.client.mixin;

import eu.jacobsjo.debugPropertiesPlus.client.DebugPropertiesPlusClient;
import eu.jacobsjo.debugPropertiesPlus.client.screen.DebugPropertyScreen;
import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.input.KeyEvent;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(KeyboardHandler.class)
public class KeyboardHandlerMixin {

    @Shadow
    @Final
    private Minecraft minecraft;

    @Inject(method = "handleDebugKeys", at= @At("TAIL"), cancellable = true)
    public void handleDebugKeys(KeyEvent event, CallbackInfoReturnable<Boolean> cir){
        assert DebugPropertiesPlusClient.screenOpenKey != null;
        if (DebugPropertiesPlusClient.screenOpenKey.matches(event)){
            if (this.minecraft.gui.screen() instanceof DebugPropertyScreen) {
                this.minecraft.gui.screen().onClose();
            } else if (this.minecraft.canInterruptScreen()) {
                if (this.minecraft.gui.screen() != null) {
                    this.minecraft.gui.screen().onClose();
                }

                this.minecraft.gui.setScreen(new DebugPropertyScreen(false, null));
            }

            cir.setReturnValue(true);
        }
    }
}
