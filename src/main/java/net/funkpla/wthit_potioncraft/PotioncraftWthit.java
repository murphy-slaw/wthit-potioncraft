package net.funkpla.wthit_potioncraft;

import mcp.mobius.waila.api.ICommonRegistrar;
import mcp.mobius.waila.api.IWailaCommonPlugin;
import net.minecraft.resources.ResourceLocation;

public class PotioncraftWthit implements IWailaCommonPlugin {
    public static final String MOD_ID = "wthit_potioncraft";
    public static final ResourceLocation CONFIG_SHOW_ICONS = new ResourceLocation(MOD_ID,"show_icons");
    public static final ResourceLocation CONFIG_SHOW_TEXT = new ResourceLocation(MOD_ID,"show_text");
    public static final ResourceLocation CONFIG_ICON_LENGTH = new ResourceLocation(MOD_ID,"icon_length");

    @Override
    public void register(ICommonRegistrar registrar) {
        registrar.localConfig(CONFIG_SHOW_ICONS, true);
        registrar.localConfig(CONFIG_SHOW_TEXT, true);
        registrar.localConfig(CONFIG_ICON_LENGTH, 15);
    }
}