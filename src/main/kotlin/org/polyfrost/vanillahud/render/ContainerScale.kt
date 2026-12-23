package org.polyfrost.vanillahud.render

//? if = 1.8.9 {
/*import net.minecraft.client.gui.screen.Screen
import net.minecraft.client.gui.screen.game.inventory.CreativeInventoryScreen
import net.minecraft.client.gui.screen.game.inventory.InventoryMenuScreen
import net.minecraft.client.gui.screen.game.inventory.SurvivalInventoryScreen
import org.polyfrost.vanillahud.config.VanillaHudConfig
import java.lang.ref.WeakReference

object ContainerScale {
    const val NO_OVERRIDE = -1
    const val AUTO_SCALE = 0

    @Volatile
    private var activeScaleOverride: Int = NO_OVERRIDE

    private var lastScaledScreen: WeakReference<Screen>? = null

    @JvmStatic
    fun getActiveScaleOverride(): Int = activeScaleOverride

    @JvmStatic
    fun resolveScale(screen: Screen?): Int {
        if (screen == null || !VanillaHudConfig.enableContainerScale) return NO_OVERRIDE
        if (screen !is InventoryMenuScreen) return NO_OVERRIDE
        val isPlayerInventory = screen is SurvivalInventoryScreen || screen is CreativeInventoryScreen
        if (isPlayerInventory && !VanillaHudConfig.scalePlayerInventory) return NO_OVERRIDE
        if (!isPlayerInventory && !VanillaHudConfig.scaleOtherContainers) return NO_OVERRIDE
        return scaleFromOption(VanillaHudConfig.containerScale)
    }

    @JvmStatic
    fun scaleFromOption(option: Int): Int = when (option) {
        1 -> 1
        2 -> 2
        3 -> 3
        4 -> 4
        5 -> 5
        6 -> 6
        7 -> AUTO_SCALE
        else -> NO_OVERRIDE
    }

    @JvmStatic
    fun pushOverride(screen: Screen?): Int = pushScale(resolveScale(screen))

    @JvmStatic
    fun pushScale(scale: Int): Int {
        val previous = activeScaleOverride
        activeScaleOverride = scale
        return previous
    }

    @JvmStatic
    fun popOverride(previous: Int) {
        activeScaleOverride = previous
    }

    @JvmStatic
    fun markScaled(screen: Screen) {
        if (lastScaledScreen?.get() !== screen) {
            lastScaledScreen = WeakReference(screen)
        }
    }

    @JvmStatic
    fun consumeWasScaled(screen: Screen): Boolean {
        if (lastScaledScreen?.get() === screen) {
            lastScaledScreen = null
            return true
        }
        return false
    }
}
*///?}
