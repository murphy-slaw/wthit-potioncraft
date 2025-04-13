package net.funkpla.wthit_potioncraft;

import mcp.mobius.waila.api.IClientRegistrar;
import mcp.mobius.waila.api.IWailaClientPlugin;
import net.minecraft.resources.ResourceLocation;
import net.sploder12.potioncraft.PotionCauldronBlock;

import static net.funkpla.wthit_potioncraft.PotioncraftWthit.MOD_ID;

public class PotioncraftWthitClient implements IWailaClientPlugin {

    public static final ResourceLocation ICON_TEXTURE = new ResourceLocation(MOD_ID, "textures/gui/icons.png");
    public static final int ICON_SIZE =16;
    public static final int ATLAS_WIDTH = 30;
    public static final int ATLAS_HEIGHT = 20;

    @Override
    public void register(IClientRegistrar registrar) {
        registrar.body(PotionCauldronBlockProvider.INSTANCE, PotionCauldronBlock.class);
    }
}