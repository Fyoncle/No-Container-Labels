package net.nocontainerlabels;

import me.fzzyhmstrs.fzzy_config.api.ConfigApiJava;
import me.fzzyhmstrs.fzzy_config.api.RegisterType;
import me.fzzyhmstrs.fzzy_config.config.Config;
import me.fzzyhmstrs.fzzy_config.validation.collection.ValidatedList;
import me.fzzyhmstrs.fzzy_config.validation.minecraft.ValidatedIdentifier;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

public class NoContainerLabelsConfig extends Config {
    public static NoContainerLabelsConfig config = ConfigApiJava.registerAndLoadConfig(NoContainerLabelsConfig::new,
            RegisterType.CLIENT);

    public NoContainerLabelsConfig() {
        super(Identifier.of(NoContainerLabels.MOD_ID, "config"));
    }

    public boolean hideContainerTitles = true;
    public boolean hidePlayerInventoryTitle = true;
    public boolean hideInventoryScreenTitle = true;
    public boolean hideTradesLabel = true;
    public boolean affectModdedScreens = false;

    public ValidatedList<Identifier> blacklist = ValidatedIdentifier
            .ofRegistry(Identifier.of("minecraft", "anvil"), Registries.SCREEN_HANDLER).toList();

    public static void init() {
    }
}