package io.github.hellfraud.scaletooltips.mixin;

import java.util.List;

import org.joml.Matrix3x2fStack;
import org.joml.Vector2ic;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import io.github.hellfraud.scaletooltips.TooltipScaler;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipPositioner;
import net.minecraft.client.gui.screens.inventory.tooltip.DefaultTooltipPositioner;
import net.minecraft.resources.Identifier;

@Mixin(GuiGraphicsExtractor.class)
public abstract class GuiGraphicsExtractorMixin {
    private static final String TOOLTIP = "tooltip(Lnet/minecraft/client/gui/Font;Ljava/util/List;IILnet/minecraft/client/gui/screens/inventory/tooltip/ClientTooltipPositioner;Lnet/minecraft/resources/Identifier;I)V";

    @Shadow
    public abstract Matrix3x2fStack pose();

    @Shadow
    public abstract int guiWidth();

    @Shadow
    public abstract int guiHeight();

    @ModifyVariable(method = TOOLTIP, ordinal = 0, at = @At("STORE"))
    private Vector2ic scaletooltips$position(Vector2ic origin, Font font, List<ClientTooltipComponent> components,
            int x, int y, ClientTooltipPositioner positioner, Identifier background, int linesBeforeExtraSpace) {
        boolean hasExtraSpace = linesBeforeExtraSpace > 0 && linesBeforeExtraSpace < components.size();
        int width = 0;
        int height = hasExtraSpace ? 0 : -2;
        for (ClientTooltipComponent component : components) {
            width = Math.max(width, component.getWidth(font));
            height += component.getHeight(font);
        }

        return TooltipScaler.position(guiWidth(), guiHeight(), width, height, origin,
                positioner == DefaultTooltipPositioner.INSTANCE);
    }

    @Inject(method = TOOLTIP, at = @At(value = "INVOKE", target = "Lorg/joml/Matrix3x2fStack;pushMatrix()Lorg/joml/Matrix3x2fStack;", shift = At.Shift.AFTER, remap = false))
    private void scaletooltips$fit(Font font, List<ClientTooltipComponent> components, int x, int y,
            ClientTooltipPositioner positioner, Identifier background, int linesBeforeExtraSpace, CallbackInfo ci) {
        boolean hasExtraSpace = linesBeforeExtraSpace > 0 && linesBeforeExtraSpace < components.size();
        int width = 0;
        int height = hasExtraSpace ? 0 : -2;
        for (ClientTooltipComponent component : components) {
            width = Math.max(width, component.getWidth(font));
            height += component.getHeight(font);
        }

        TooltipScaler.fit(pose(), width, height, guiWidth(), guiHeight());
    }
}
