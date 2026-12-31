package io.github.hellfraud.scaletooltips.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import net.minecraft.client.StringSplitter;

@Mixin(StringSplitter.class)
public abstract class StringSplitterMixin {
    @ModifyVariable(method = "splitLines(Lnet/minecraft/network/chat/FormattedText;ILnet/minecraft/network/chat/Style;Ljava/util/function/BiConsumer;)V", at = @At("HEAD"), ordinal = 0)
    private int scaletooltips$disableUpstreamWrapping(int width) {
        for (StackTraceElement element : Thread.currentThread().getStackTrace()) {
            if (element.getClassName().contains("stfu") || element.getMethodName().toLowerCase().contains("wrap")) {
                return Integer.MAX_VALUE;
            }
        }
        return width;
    }
}
