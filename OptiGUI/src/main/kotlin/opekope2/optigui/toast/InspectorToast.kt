package opekope2.optigui.toast

//? if >=26.4 {
/*import net.minecraft.client.gui.GuiPipeline
*///?} else if >=26.1
import net.minecraft.client.renderer.RenderPipelines
//? if >=26.1 {
import net.minecraft.client.gui.Font
import net.minecraft.client.gui.GuiGraphicsExtractor
import net.minecraft.client.gui.components.toasts.ToastManager
//?} else {
/*import net.minecraft.client.gui.GuiGraphics
import net.minecraft.client.gui.components.toasts.ToastComponent
*///?}
import net.minecraft.client.gui.components.toasts.Toast
import net.minecraft.network.chat.Component
import net.minecraft.resources.Identifier

/**
 * A toast displaying the inspector message.
 */
class InspectorToast : Toast {
    //? if >=26.1 {
    private var visibility = Toast.Visibility.HIDE

    override fun getWantedVisibility() = visibility

    override fun update(manager: ToastManager, time: Long) {
        visibility = if (time >= 4000 * manager.notificationDisplayTimeMultiplier) Toast.Visibility.HIDE
        else Toast.Visibility.SHOW
    }

    override fun extractRenderState(context: GuiGraphicsExtractor, textRenderer: Font, startTime: Long) {
        //? if >=26.4 {
        /*context.blitSprite(GuiPipeline.TEXTURED, TEXTURE, 0, 0, width(), height())
        *///?} else
        context.blitSprite(RenderPipelines.GUI_TEXTURED, TEXTURE, 0, 0, width(), height())
        context.text(textRenderer, TITLE, 7, 7, 0xFF00FFFF.toInt(), false)
        context.text(textRenderer, DESCRIPTION, 7, 18, 0xFFFFFFFF.toInt(), false)
    }
    //?} else {
    /*override fun render(context: GuiGraphics, manager: ToastComponent, startTime: Long): Toast.Visibility {
        val textRenderer = manager.minecraft.font
        context.blitSprite(TEXTURE, 0, 0, width(), height())
        context.drawString(textRenderer, TITLE, 7, 7, 0xFF00FFFF.toInt(), false)
        context.drawString(textRenderer, DESCRIPTION, 7, 18, 0xFFFFFFFF.toInt(), false)
        return if (startTime >= 4000 * manager.notificationDisplayTimeMultiplier) Toast.Visibility.HIDE
        else Toast.Visibility.SHOW
    }
    *///?}

    companion object {
        private val TEXTURE = Identifier.withDefaultNamespace("toast/advancement")
        private val TITLE = Component.translatable("optigui.toast.inspector.title")
        private val DESCRIPTION = Component.translatable("optigui.toast.inspector.description")
    }
}
