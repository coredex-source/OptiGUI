package opekope2.optigui.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
//? if >=26.1
import net.minecraft.client.input.KeyEvent;
import opekope2.optigui.internal.InitializerKt;
import opekope2.optigui.registry.RetexturableScreenRegistry;
import opekope2.optigui.toast.InspectorToast;
import opekope2.optigui.util.InteractionUtil;
//? if >=26.1
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Screen.class)
public abstract class ScreenMixin {
    //? if >=26.1
    @Final
    @Shadow
    protected Minecraft minecraft;

    @Inject(method = "keyPressed", at = @At("TAIL"))
    //? if >=26.1 {
    void handleKeyPress(KeyEvent input, CallbackInfoReturnable<Boolean> cir) {
    //?} else
    //void handleKeyPress(int keyCode, int scanCode, int modifiers, CallbackInfoReturnable<Boolean> cir) {
        Screen thiz = (Screen) (Object) this;
        if (!RetexturableScreenRegistry.contains(thiz)) return;

        //? if >=26.1 {
        if (!InitializerKt.INSPECTOR_KEY_BINDING.matches(input)) return;
        //?} else
        //if (!InitializerKt.INSPECTOR_KEY_BINDING.matches(keyCode, scanCode)) return;

        String inspection = InteractionUtil.inspectInteraction();
        if (inspection == null) return;

        minecraft.keyboardHandler.setClipboard(inspection);
        //? if >=26.2 {
        minecraft.gui.toastManager().addToast(new InspectorToast());
        //?} else if >=26.1 {
        /*minecraft.getToastManager().addToast(new InspectorToast());
        *///?} else
        //minecraft.getToasts().addToast(new InspectorToast());
    }
}
