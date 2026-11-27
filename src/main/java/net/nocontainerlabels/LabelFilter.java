package net.nocontainerlabels;

import net.minecraft.registry.Registries;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.util.Identifier;
import net.nocontainerlabels.mixin.accessor.ScreenHandlerAccessor;

public class LabelFilter {

    public static boolean keepLabel(ScreenHandler h) {
        ScreenHandlerType<?> type = ((ScreenHandlerAccessor) h).ncl$getType();

        if (type == null)
            return true;

        Identifier id = Registries.SCREEN_HANDLER.getId(type);

        if (id == null)
            return true;
        if (NoContainerLabelsConfig.config.blacklist.contains(id))
            return true;

        return !id.getNamespace().equals("minecraft")
                && !NoContainerLabelsConfig.config.affectModdedScreens;
    }
}