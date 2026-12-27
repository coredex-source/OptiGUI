package opekope2.optigui.internal

import net.minecraft.client.gui.screens.inventory.BookEditScreen
import net.minecraft.client.gui.screens.inventory.BookViewScreen
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen
import net.minecraft.client.gui.screens.inventory.HangingSignEditScreen
import net.minecraft.client.KeyMapping
import com.mojang.blaze3d.platform.InputConstants
//? if >=26.1
import net.minecraft.resources.Identifier
import net.neoforged.bus.api.IEventBus
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent
import opekope2.optigui.registry.FilterLoaderRegistry
import opekope2.optigui.registry.RetexturableScreenRegistry
import opekope2.optigui.resource.OptiFineFilterLoader
import opekope2.optigui.resource.OptiGuiFilterLoader
//? if >=26.1
import opekope2.optigui.util.MOD_ID

@JvmField
internal val OPTIGUI_INSPECTOR_CATEGORY =
    //? if >=26.1 {
    KeyMapping.Category(Identifier.fromNamespaceAndPath(MOD_ID, "inspector"))
    //?} else
    //"key.category.optigui.inspector"

@JvmField
internal val INSPECTOR_KEY_BINDING: KeyMapping = KeyMapping(
    "key.optigui.inspect",
    //? if >=26.3 {
    InputConstants.Type.KEYBOARD,
    //?} else
    //InputConstants.Type.KEYSYM,
    InputConstants.KEY_F12,
    OPTIGUI_INSPECTOR_CATEGORY
)

internal fun initialize(modEventBus: IEventBus) {
    RetexturableScreenRegistry.register(AbstractContainerScreen::class.java)
    RetexturableScreenRegistry.register(BookViewScreen::class.java)
    RetexturableScreenRegistry.register(BookEditScreen::class.java)
    RetexturableScreenRegistry.register(HangingSignEditScreen::class.java)

    FilterLoaderRegistry.register(OptiGuiFilterLoader())
    FilterLoaderRegistry.register(OptiFineFilterLoader())

    modEventBus.addListener(RegisterKeyMappingsEvent::class.java, ::registerKeyMappings)
}

private fun registerKeyMappings(event: RegisterKeyMappingsEvent) {
    //? if >=26.1
    event.registerCategory(OPTIGUI_INSPECTOR_CATEGORY)
    event.register(INSPECTOR_KEY_BINDING)
}
