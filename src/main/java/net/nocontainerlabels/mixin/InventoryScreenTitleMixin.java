package net.nocontainerlabels.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.text.Text;
import net.nocontainerlabels.NoContainerLabelsConfig;

@Mixin(InventoryScreen.class)
public abstract class InventoryScreenTitleMixin {

        @WrapOperation(method = "drawForeground", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawText(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/text/Text;IIIZ)I", ordinal = 0))
        private int eraseInventoryTitleText(
                        DrawContext instance,
                        TextRenderer textRenderer,
                        Text text,
                        int x,
                        int y,
                        int color,
                        boolean shadow,
                        Operation<Integer> original) {
                if (NoContainerLabelsConfig.config.hideInventoryScreenTitle) {
                        return 0;
                }

                return original.call(instance, textRenderer, text, x, y, color, shadow);
        }
}