package org.polyfrost.vanillahud.mixin;

//? if = 1.8.9 {
/*import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.render.Window;
import org.polyfrost.vanillahud.render.ContainerScale;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Minecraft.class)
public class ContainerScaleMinecraftMixin {
    @Shadow
    public Screen screen;

    @WrapOperation(
        method = "openScreen(Lnet/minecraft/client/gui/screen/Screen;)V",
        at = @At(value = "NEW", target = "(Lnet/minecraft/client/Minecraft;)Lnet/minecraft/client/render/Window;")
    )
    private Window vanillahud$scaleWindowOnSetScreen(Minecraft mc, Operation<Window> original) {
        int prev = ContainerScale.pushOverride(this.screen);
        try {
            return original.call(mc);
        } finally {
            ContainerScale.popOverride(prev);
        }
    }

    @WrapOperation(
        method = "openScreen(Lnet/minecraft/client/gui/screen/Screen;)V",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screen/Screen;init(Lnet/minecraft/client/Minecraft;II)V")
    )
    private void vanillahud$scaleInitOnSetScreen(
        Screen target,
        Minecraft mc,
        int width,
        int height,
        Operation<Void> original
    ) {
        int scale = ContainerScale.resolveScale(target);
        if (scale != ContainerScale.NO_OVERRIDE) {
            ContainerScale.markScaled(target);
        }
        int prev = ContainerScale.pushScale(scale);
        try {
            original.call(target, mc, width, height);
        } finally {
            ContainerScale.popOverride(prev);
        }
    }

    @WrapOperation(
        method = "resize(II)V",
        at = @At(value = "NEW", target = "(Lnet/minecraft/client/Minecraft;)Lnet/minecraft/client/render/Window;")
    )
    private Window vanillahud$scaleWindowOnResize(Minecraft mc, Operation<Window> original) {
        int prev = ContainerScale.pushOverride(this.screen);
        try {
            return original.call(mc);
        } finally {
            ContainerScale.popOverride(prev);
        }
    }

    @WrapOperation(
        method = "resize(II)V",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screen/Screen;resize(Lnet/minecraft/client/Minecraft;II)V")
    )
    private void vanillahud$scaleResizeOnResize(
        Screen target,
        Minecraft mc,
        int width,
        int height,
        Operation<Void> original
    ) {
        int scale = ContainerScale.resolveScale(target);
        if (scale != ContainerScale.NO_OVERRIDE) {
            ContainerScale.markScaled(target);
        }
        int prev = ContainerScale.pushScale(scale);
        try {
            original.call(target, mc, width, height);
        } finally {
            ContainerScale.popOverride(prev);
        }
    }

    @WrapOperation(
        method = "tick()V",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screen/Screen;handleInputs()V")
    )
    private void vanillahud$scaleInputsOnTick(Screen target, Operation<Void> original) {
        int prev = ContainerScale.pushOverride(target);
        try {
            original.call(target);
        } finally {
            ContainerScale.popOverride(prev);
        }
    }
}
*///?} else {
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(Minecraft.class)
public class ContainerScaleMinecraftMixin {
}
//?}
