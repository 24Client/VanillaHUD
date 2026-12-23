package org.polyfrost.vanillahud.config

import org.polyfrost.oneconfig.api.config.v1.Config
import org.polyfrost.oneconfig.api.config.v1.annotations.Dropdown
import org.polyfrost.oneconfig.api.config.v1.annotations.Switch

object VanillaHudConfig : Config(
    "vanillahud.json",
    "/assets/vanillahud/vanillahud_dark.svg",
    "VanillaHUD",
    Category.HUD,
) {
    @Switch(
        title = "Enable Container Scale",
        description = "Override the GUI scale used for container screens without changing the vanilla GUI scale for menus and HUD elements.",
        category = "Containers",
    )
    var enableContainerScale = false

    @Dropdown(
        title = "Container Scale",
        description = "The GUI scale to use for container screens. Vanilla leaves the game's GUI scale unchanged.",
        category = "Containers",
        options = ["Vanilla", "1x", "2x", "3x", "4x", "5x", "6x", "Auto"],
    )
    var containerScale = 0

    @Switch(
        title = "Player Inventory",
        description = "Apply the container scale to the survival and creative player inventory screens.",
        category = "Containers",
    )
    var scalePlayerInventory = true

    @Switch(
        title = "Other Containers",
        description = "Apply the container scale to other containers such as chests, crafting tables, furnaces, and enchanting tables.",
        category = "Containers",
    )
    var scaleOtherContainers = true

    init {
        addDependency("containerScale", "enableContainerScale")
        addDependency("scalePlayerInventory", "enableContainerScale")
        addDependency("scaleOtherContainers", "enableContainerScale")
    }
}
