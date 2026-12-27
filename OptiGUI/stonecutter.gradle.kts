plugins {
    id("dev.kikugie.stonecutter")
}

stonecutter active "26.3"

stonecutter parameters {
    val oldNames = current.parsed < "26.1"
    replacements.regex(oldNames) {
        replace(
            """\bIdentifier\b""", "ResourceLocation",
            """\bResourceLocation\b""", "Identifier"
        )
        replace(
            """\bIdentifierException\b""", "ResourceLocationException",
            """\bResourceLocationException\b""", "IdentifierException"
        )
        replace(
            """\.identifier\(\)""", ".location()",
            """\.location\(\)""", ".identifier()"
        )
    }
    replacements.string(oldNames) {
        replace("net.minecraft.world.entity.animal.equine.", "net.minecraft.world.entity.animal.horse.")
        replace("net.minecraft.world.entity.npc.villager.Villager", "net.minecraft.world.entity.npc.Villager")
    }
}
