package net.funkpla.wthit_potioncraft;

import mcp.mobius.waila.api.*;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffectUtil;
import net.minecraft.world.level.material.Fluid;
import net.sploder12.potioncraft.PotionCauldronBlockEntity;


public enum PotionCauldronBlockProvider implements IBlockComponentProvider {
    INSTANCE;

    @Override
    public void appendBody(ITooltip tooltip, IBlockAccessor accessor, IPluginConfig config) {
        PotionCauldronBlockEntity cauldron = accessor.getBlockEntity();
        assert cauldron != null;
        Fluid fluid = cauldron.getFluid();

        if (config.getBoolean(PotioncraftWthit.CONFIG_SHOW_TEXT)) {
            var text = Component.translatable("potioncraft.fluid.label",
                    fluid.defaultFluidState().createLegacyBlock().getBlock().getName());
            tooltip.addLine(text);
        }

        if (cauldron.hasEffects()) {

            // Minecraft client = Minecraft.getInstance();
            //LocalPlayer player = client.player;

            if (config.getBoolean(PotioncraftWthit.CONFIG_SHOW_TEXT)) {
                tooltip.addLine(Component.translatable("potioncraft.effect.label"));
            }
            cauldron.getEffects().forEach(mobEffectInstance -> {
                ITooltipLine line = tooltip.addLine();
                if (config.getBoolean(PotioncraftWthit.CONFIG_SHOW_ICONS)) {
                    line.with(new IconComponent(mobEffectInstance));
                }
                if (config.getBoolean(PotioncraftWthit.CONFIG_SHOW_TEXT)) {
                    line.with(Component.translatable("potioncraft.effect.item", getEffectName(mobEffectInstance),
                            MobEffectUtil.formatDuration(mobEffectInstance, 1.0f)));
                }
            });
        }
    }

    private MutableComponent getEffectName(MobEffectInstance effect) {
        MutableComponent mutableComponent = effect.getEffect().getDisplayName().copy();
        if (effect.getAmplifier() >= 1 && effect.getAmplifier() <= 9) {
            mutableComponent.append(CommonComponents.SPACE).append(Component.translatable("enchantment" + ".level" +
                    "." + (effect.getAmplifier() + 1)));
        }
        return mutableComponent;
    }
}