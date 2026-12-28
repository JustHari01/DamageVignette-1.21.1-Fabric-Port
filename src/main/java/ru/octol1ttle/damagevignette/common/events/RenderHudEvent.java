package ru.octol1ttle.damagevignette.common.events;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;
import ru.octol1ttle.damagevignette.common.DamageVignetteCommon;
import ru.octol1ttle.damagevignette.common.api.Vignette;
import ru.octol1ttle.damagevignette.common.config.VignetteSettings;
import ru.octol1ttle.damagevignette.common.util.FloatColor;

public class RenderHudEvent {
    private static final Identifier VIGNETTE_TEXTURE = Identifier.of("damagevignette", "textures/vignette.png");

    public void renderHud(DrawContext graphics) {
        FloatColor color = computeVignetteColor();
        if (color == null) return;

        graphics.draw();
        RenderSystem.disableDepthTest();
        RenderSystem.depthMask(false);
        RenderSystem.enableBlend();
        RenderSystem.blendFuncSeparate(GlStateManager.SrcFactor.ZERO, GlStateManager.DstFactor.ONE_MINUS_SRC_COLOR,
                GlStateManager.SrcFactor.SRC_ALPHA, GlStateManager.DstFactor.DST_ALPHA);
        try {
            drawVignette(graphics, color);
        } finally {
            RenderSystem.depthMask(true);
            RenderSystem.enableDepthTest();
            RenderSystem.setShaderColor(1f, 1f, 1f, 1f);
            RenderSystem.defaultBlendFunc();
        }
    }

    private void drawVignette(DrawContext graphics, FloatColor color) {
        int width = graphics.getScaledWindowWidth();
        int height = graphics.getScaledWindowHeight();
        Matrix4f matrix = graphics.getMatrices().peek().getPositionMatrix();
        BufferBuilder buffer = Tessellator.getInstance().begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        buffer.vertex(matrix, 0, 0, -90).texture(0, 0).color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
        buffer.vertex(matrix, 0, height, -90).texture(0, 1).color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
        buffer.vertex(matrix, width, height, -90).texture(1, 1).color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
        buffer.vertex(matrix, width, 0, -90).texture(1, 0).color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
        RenderSystem.setShader(GameRenderer::getPositionTexColorProgram);
        RenderSystem.setShaderTexture(0, VIGNETTE_TEXTURE);
        RenderSystem.setShaderColor(color.getAlpha(), color.getAlpha(), color.getAlpha(), 1f);
        BufferRenderer.drawWithGlobalProgram(buffer.end());
    }

    private FloatColor computeVignetteColor() {
        var player = MinecraftClient.getInstance().player;
        if (player == null) return null;
        VignetteSettings active = null;
        float strength = 0f;
        for (Vignette vignette : DamageVignetteCommon.vignettes) {
            VignetteSettings settings = vignette.settingsSupplier().get();
            float candidate = settings.scale(vignette.getStrength(player));
            if (candidate > strength) {
                active = settings;
                strength = candidate;
            }
        }
        if (active == null) return null;
        return new FloatColor(active.color.getRed() / 255f, active.color.getGreen() / 255f,
                active.color.getBlue() / 255f, strength).invert();
    }
}
