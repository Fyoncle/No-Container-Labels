package net.nocontainerlabels;

import net.fabricmc.api.ClientModInitializer;

public class NoContainerLabels implements ClientModInitializer {
    public static final String MOD_ID = "no-container-labels";

    @Override
    public void onInitializeClient() {
        NoContainerLabelsConfig.init();
    }
}