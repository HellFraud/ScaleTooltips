package io.github.hellfraud.scaletooltips;

import org.joml.Vector2i;
import org.joml.Vector2ic;

import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.Minecraft;

public final class TooltipScaler {
    private TooltipScaler() {
    }

    public static Vector2i position(int screenWidth, int screenHeight, int width, int height,
            Vector2ic origin, boolean followMouse) {
        int boxWidth = width + 10;
        int boxHeight = height + 10;
        int scaledWidth = scaledSize(boxWidth, boxHeight, screenWidth, screenHeight, true);
        int scaledHeight = scaledSize(boxWidth, boxHeight, screenWidth, screenHeight, false);

        int targetX;
        int targetY;
        if (followMouse) {
            Minecraft minecraft = Minecraft.getInstance();
            double mouseScale = minecraft.getWindow().getGuiScale();
            int mouseX = (int) (minecraft.mouseHandler.xpos() / mouseScale);
            int mouseY = (int) (minecraft.mouseHandler.ypos() / mouseScale);
            targetX = clamp(mouseX + 12, 0, screenWidth - scaledWidth);
            targetY = clamp(mouseY - 12, 0, screenHeight - scaledHeight);
        } else {
            targetX = clamp(origin.x() - 5, 0, screenWidth - scaledWidth);
            targetY = clamp(origin.y() - 5, 0, screenHeight - scaledHeight);
        }

        float scaleX = (float) scaledWidth / boxWidth;
        float scaleY = (float) scaledHeight / boxHeight;
        return new Vector2i(Math.round(targetX / scaleX) + 5, Math.round(targetY / scaleY) + 5);
    }

    public static void fit(PoseStack pose, int width, int height, int screenWidth, int screenHeight) {
        int boxWidth = width + 10;
        int boxHeight = height + 10;
        int scaledWidth = scaledSize(boxWidth, boxHeight, screenWidth, screenHeight, true);
        int scaledHeight = scaledSize(boxWidth, boxHeight, screenWidth, screenHeight, false);
        pose.scale((float) scaledWidth / boxWidth, (float) scaledHeight / boxHeight, 1.0f);
    }

    private static int scaledSize(int width, int height, int screenWidth, int screenHeight, boolean horizontal) {
        double scale = Math.min(1.0, Math.min((double) screenWidth / width, (double) screenHeight / height));
        return (int) ((horizontal ? width : height) * scale);
    }

    private static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(value, Math.max(min, max)));
    }
}
