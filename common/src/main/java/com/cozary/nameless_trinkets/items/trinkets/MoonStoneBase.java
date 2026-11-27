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

public class MoonStoneBase extends TrinketItem<MoonStoneBase.Stats> {
    public static MoonStoneBase INSTANCE;

    public MoonStoneBase() {
        super(new TrinketData("moon_stone", null, null, Stats.class));

        INSTANCE = this;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay tooltipDisplay, Consumer<Component> tooltip, TooltipFlag flag) {
        Stats config = MoonStoneBase.INSTANCE.getTrinketConfig();
        if (!config.isEnable) {
            TooltipUtils.appendDisabled(tooltip);
            return;
        }

        TooltipUtils.appendLore(tooltip, "tooltip.nameless_trinkets.moon_stone_lore");
        TooltipUtils.appendSpacer(tooltip);

        if (TooltipUtils.isShiftDown()) {
            String gravityPercentage = String.format("%.1f", ((config.gravityValue * 100) / 0.08)) + "%";
            TooltipUtils.appendEffect(tooltip, "tooltip.nameless_trinkets.moon_stone_1", gravityPercentage);
            TooltipUtils.appendEffect(tooltip, "tooltip.nameless_trinkets.moon_stone_2");
        } else {
            TooltipUtils.appendShift(tooltip);
        }
    }

    public static class Stats extends TrinketsStats {
        public double gravityValue = -0.07;
        public boolean isEnable = true;

    }
}