package net.nocontainerlabels.mixin;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.MerchantScreen;
import net.minecraft.text.Text;
import net.nocontainerlabels.NoContainerLabelsConfig;

@Mixin(MerchantScreen.class)
public abstract class MerchantScreenMixin {

    @Shadow
    @Final
    private static Text TRADES_TEXT;

    @WrapOperation(method = "drawForeground", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawText(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/text/Text;IIIZ)I"), require = 0)
    private int ncl$hideTradesLabel(
            DrawContext context,
            TextRenderer textRenderer,
            Text text,
            int x,
            int y,
            int color,
            boolean shadow,
            Operation<Integer> original) {
        if (text == TRADES_TEXT && NoContainerLabelsConfig.config.hideTradesLabel) {
            return 0;
        }

        return original.call(context, textRenderer, text, x, y, color, shadow);
    }
}