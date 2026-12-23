package org.polyfrost.vanillahud.mixin;

//? if = 1.8.9 {
/*import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.options.GameOptions;
import net.minecraft.client.render.Window;
import org.objectweb.asm.Opcodes;
import org.polyfrost.vanillahud.render.ContainerScale;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Window.class)
public class ContainerScaleWindowMixin {
    @WrapOperation(
        method = "<init>(Lnet/minecraft/client/Minecraft;)V",
        at = @At(value = "FIELD", target = "Lnet/minecraft/client/options/GameOptions;guiScale:I", opcode = Opcodes.GETFIELD)
    )
    private int vanillahud$overrideContainerGuiScale(GameOptions options, Operation<Integer> original) {
        int override = ContainerScale.getActiveScaleOverride();
        return override != ContainerScale.NO_OVERRIDE ? override : original.call(options);
    }
}
*///?} else {
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(Minecraft.class)
public class ContainerScaleWindowMixin {
}
//?}
