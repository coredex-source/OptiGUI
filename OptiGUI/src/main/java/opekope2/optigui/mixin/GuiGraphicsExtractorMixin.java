package opekope2.optigui.mixin;

//? if >=26.1 {
import net.minecraft.client.gui.GuiGraphicsExtractor;
//?} else
//import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.resources.Identifier;
import opekope2.optigui.internal.TextureReplacer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

//? if >=26.1 {
@Mixin(value = GuiGraphicsExtractor.class, priority = 900)
//?} else
//@Mixin(value = RenderSystem.class, priority = 900)
abstract class GuiGraphicsExtractorMixin {
    //? if >=26.4 {
    /*@ModifyVariable(method = "blit(Lnet/minecraft/client/gui/GuiPipeline;Lnet/minecraft/resources/Identifier;IIFFIIIIIII)V", at = @At("HEAD"), index = 2, argsOnly = true)
    private Identifier drawTextureMixin(Identifier id) {
    *///?} else if >=26.3 {
    @ModifyVariable(method = "blit(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIFFIIIIIII)V", at = @At("HEAD"), index = 2, argsOnly = true)
    private Identifier drawTextureMixin(Identifier id) {
    //?} else if >=26.1 {
    /*@ModifyVariable(method = "blit(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIFFIIIIIII)V", at = @At("HEAD"), index = 2, argsOnly = true)
    private Identifier drawTextureMixin(Identifier id) {
    *///?} else {
    /*@ModifyVariable(method = "_setShaderTexture(ILnet/minecraft/resources/Identifier;)V", at = @At("HEAD"), index = 1, argsOnly = true)
    private static Identifier drawTextureMixin(Identifier id) {
    *///?}
        return TextureReplacer.isReplacingTextures() && id != null ? TextureReplacer.replaceTexture(id) : id;
    }
}
