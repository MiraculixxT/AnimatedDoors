package de.miraculixx.animated_doors.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import de.miraculixx.animated_doors.client.animation.AnimatedDoorRenderer;
import de.miraculixx.animated_doors.client.animation.AnimationManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LevelRenderer.class)
public abstract class LevelRendererMixin {

    @Inject(
        method = "submitFeatures",
        at = @At("TAIL")
    )
    private void animated_doors$collectSubmits(LevelRenderState levelRenderState, SubmitNodeCollector submitNodeCollector, boolean renderOutline, CallbackInfo ci, @Local PoseStack poseStack) {
        if (Minecraft.getInstance().level == null) {
            return;
        }

        AnimationManager.tick();
        AnimatedDoorRenderer.render(poseStack, submitNodeCollector, levelRenderState.cameraRenderState.pos);
    }
}
