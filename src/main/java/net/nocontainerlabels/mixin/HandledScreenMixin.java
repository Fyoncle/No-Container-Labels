
package net.nocontainerlabels.mixin;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.text.Text;
import net.nocontainerlabels.LabelFilter;
import net.nocontainerlabels.NoContainerLabelsConfig;

@Mixin(HandledScreen.class)
public abstract class HandledScreenMixin<T extends ScreenHandler> {

    @Shadow
    @Final
    protected T handler;

    @Shadow
    protected Text playerInventoryTitle;

    @WrapOperation(method = "drawForeground", require = 0, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawText(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/text/Text;IIIZ)I"))
    private int ncl$label(
            DrawContext ctx,
            TextRenderer tr,
            Text text,
            int x,
            int y,
            int color,
            boolean shadow,
            Operation<Integer> original) {
        Text title = ((Screen) (Object) this).getTitle();

        if (!LabelFilter.keepLabel(handler)) {
            if (text == title && NoContainerLabelsConfig.config.hideContainerTitles)
                return 0;

            if (text == playerInventoryTitle && NoContainerLabelsConfig.config.hidePlayerInventoryTitle)
                return 0;
        }

        return original.call(ctx, tr, text, x, y, color, shadow);
    }
}
