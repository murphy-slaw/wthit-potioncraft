package net.funkpla.wthit_potioncraft;

import mcp.mobius.waila.api.ITooltipComponent;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.MobEffectTextureManager;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;

public class IconComponent implements ITooltipComponent {
    protected static final int iconSize = PotioncraftWthitClient.ICON_SIZE;
    protected MobEffectInstance effectInstance;
    protected MobEffectTextureManager mobEffectTextureManager;

    public IconComponent(MobEffectInstance effectInstance) {
        this.effectInstance = effectInstance;
        this.mobEffectTextureManager = Minecraft.getInstance().getMobEffectTextures();
    }

    @Override
    public int getHeight() {
        return iconSize;
    }

    public int getWidth() {
        return iconSize;
    }

    @Override
    public void render(GuiGraphics ctx, int x, int y, float delta) {
        MobEffect mobEffect = this.effectInstance.getEffect();
        TextureAtlasSprite textureAtlasSprite = mobEffectTextureManager.get(mobEffect);
        ctx.blit(x, y, 0, iconSize, iconSize, textureAtlasSprite);
    }
}
