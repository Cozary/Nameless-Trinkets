package com.cozary.nameless_trinkets.items.trinkets;

import com.cozary.nameless_trinkets.utils.TooltipUtils;
import com.cozary.nameless_trinkets.items.subTrinket.TrinketData;
import com.cozary.nameless_trinkets.items.subTrinket.TrinketItem;
import com.cozary.nameless_trinkets.items.subTrinket.TrinketsStats;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;

import java.util.function.Consumer;

public class RageMindBase extends TrinketItem<RageMindBase.Stats> {
    public static RageMindBase INSTANCE;

    public RageMindBase() {
        super(new TrinketData("rage_mind", null, null, Stats.class));

        INSTANCE = this;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay tooltipDisplay, Consumer<Component> tooltip, TooltipFlag flag) {
        Stats config = RageMindBase.INSTANCE.getTrinketConfig();
        if (!config.isEnable) {
            TooltipUtils.appendDisabled(tooltip);
            return;
        }

        TooltipUtils.appendLore(tooltip, "tooltip.nameless_trinkets.rage_mind_lore");
        TooltipUtils.appendSpacer(tooltip);

        if (TooltipUtils.isShiftDown()) {
            TooltipUtils.appendEffect(tooltip, "tooltip.nameless_trinkets.rage_mind_1");
            TooltipUtils.appendEffect(tooltip, "tooltip.nameless_trinkets.rage_mind_2", config.damageMultiplierPercentage + "%");
        } else {
            TooltipUtils.appendShift(tooltip);
        }
    }

    public static class Stats extends TrinketsStats {
        public float damageMultiplierPercentage = 150.0F;
        public float range = 50;
        public boolean isEnable = true;
    }

}