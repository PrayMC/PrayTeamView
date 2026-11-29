package me.praymc.prayteamview.mixin;

import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import me.praymc.prayteamview.render.TeamViewHudRenderer;
import net.minecraft.client.renderer.GameRenderer;

// 1.21.9 이전에는 아무것도 주입하지 않는다.
@Mixin(GameRenderer.class)
abstract class GameRendererMixin {
    //? if >=1.21.9 {
    // 보빙이 곱해진 투영 행렬을 LevelRenderer.renderLevel 로 넘어가는 시점에 받아둔다.
    @ModifyArg(method = "renderLevel(Lnet/minecraft/client/DeltaTracker;)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/Camera;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V"),
            index = 5, require = 0)
    private Matrix4f prayteamview$captureProjection(Matrix4f projection) {
        TeamViewHudRenderer.captureProjectionMatrix(projection);
        return projection;
    }
    //?}
}
