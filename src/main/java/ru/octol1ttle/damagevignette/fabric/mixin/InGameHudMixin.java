package ru.octol1ttle.damagevignette.fabric.mixin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.octol1ttle.damagevignette.common.DamageVignetteEvents;

@Mixin(InGameHud.class)
public class InGameHudMixin {
    @Inject(method = "renderMiscOverlays", at = @At("HEAD"))
    private void renderDamageVignette(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        DamageVignetteEvents.RENDER_HUD.renderHud(context);
    }
}
