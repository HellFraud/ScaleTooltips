package io.github.hellfraud.scaletooltips;

import org.joml.Matrix3x2fStack;
import org.joml.Vector2i;
import org.joml.Vector2ic;

import net.minecraft.client.MinecraftClient;

public final class TooltipScaler {
    private TooltipScaler() {
    }

    public static Vector2i position(int screenWidth, int screenHeight, int width, int height,
            Vector2ic origin, boolean followMouse) {
        int boxWidth = width + 24;
        int boxHeight = height + 24;
        int scaledWidth = scaledSize(boxWidth, boxHeight, screenWidth, screenHeight, true);
        int scaledHeight = scaledSize(boxWidth, boxHeight, screenWidth, screenHeight, false);

        int targetX;
        int targetY;
        if (followMouse) {
            MinecraftClient client = MinecraftClient.getInstance();
            double mouseScale = client.getWindow().getScaleFactor();
            int mouseX = (int) (client.mouse.getX() / mouseScale);
            int mouseY = (int) (client.mouse.getY() / mouseScale);
            targetX = clamp(mouseX + 12, 0, screenWidth - scaledWidth);
            targetY = clamp(mouseY - 12, 0, screenHeight - scaledHeight);
        } else {
            targetX = clamp(origin.x() - 12, 0, screenWidth - scaledWidth);
            targetY = clamp(origin.y() - 12, 0, screenHeight - scaledHeight);
        }

        float scaleX = (float) scaledWidth / boxWidth;
        float scaleY = (float) scaledHeight / boxHeight;
        return new Vector2i(Math.round(targetX / scaleX) + 12, Math.round(targetY / scaleY) + 12);
    }

    public static void fit(Matrix3x2fStack matrices, int width, int height, int screenWidth, int screenHeight) {
        int boxWidth = width + 24;
        int boxHeight = height + 24;
        int scaledWidth = scaledSize(boxWidth, boxHeight, screenWidth, screenHeight, true);
        int scaledHeight = scaledSize(boxWidth, boxHeight, screenWidth, screenHeight, false);
        matrices.scale((float) scaledWidth / boxWidth, (float) scaledHeight / boxHeight);
    }

    private static int scaledSize(int width, int height, int screenWidth, int screenHeight, boolean horizontal) {
        double scale = Math.min(1.0, Math.min((double) screenWidth / width, (double) screenHeight / height));
        return (int) ((horizontal ? width : height) * scale);
    }

    private static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(value, Math.max(min, max)));
    }
}
