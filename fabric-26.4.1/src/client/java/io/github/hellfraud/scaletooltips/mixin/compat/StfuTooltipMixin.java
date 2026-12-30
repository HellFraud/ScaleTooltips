package io.github.hellfraud.scaletooltips.mixin.compat;

import java.util.List;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;

@Mixin(targets = "stfu.mixin.Tooltips", remap = false)
public abstract class StfuTooltipMixin {
    @Inject(method = "wrapLines(Ljava/util/List;)Ljava/util/List;", at = @At("HEAD"), cancellable = true)
    private void scaletooltips$preserveLines(List<ClientTooltipComponent> components,
            CallbackInfoReturnable<List<ClientTooltipComponent>> cir) {
        cir.setReturnValue(components);
    }
}
