package me.kreo.customscope.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import me.kreo.customscope.ScopeHelper;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;


@Mixin(Gui.class)
public class InGameHudMixin {

    @WrapOperation(
            method = "renderSpyglassOverlay",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;blit(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIFFIIII)V", ordinal = 0)
    )
    private void csm$customRenderSpyglassOverlay(GuiGraphics instance, RenderPipeline pipeline, Identifier atlas, int x, int y, float u, float v, int width, int height, int textureWidth, int textureHeight, Operation<Void> original) {
        ItemStack stack = Minecraft.getInstance().player.getItemInHand(Minecraft.getInstance().player.getUsedItemHand());
        Identifier scope = ScopeHelper.getScope(stack);
        if (scope != null) {
            original.call(instance, pipeline, scope, x, y, u, v, width, height, textureWidth, textureHeight);
        } else {
            original.call(instance, pipeline, atlas,x, y, u, v, width, height, textureWidth, textureHeight);
        }
    }
}
