package com.cozary.nameless_trinkets.items.trinkets;

import com.cozary.nameless_trinkets.items.subTrinket.TrinketData;
import com.cozary.nameless_trinkets.items.subTrinket.TrinketItem;
import com.cozary.nameless_trinkets.items.subTrinket.TrinketsStats;
import com.cozary.nameless_trinkets.utils.TooltipUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;

import java.util.function.Consumer;

public class WoodenStickBase extends TrinketItem<WoodenStickBase.Stats> {
    public static WoodenStickBase INSTANCE;

    public WoodenStickBase() {
        super(new TrinketData("wooden_stick", null, null, Stats.class));

        INSTANCE = this;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay tooltipDisplay, Consumer<Component> tooltip, TooltipFlag flag) {
        Stats config = WoodenStickBase.INSTANCE.getTrinketConfig();
        if (!config.isEnable) {
            TooltipUtils.appendDisabled(tooltip);
            return;
        }

        TooltipUtils.appendLore(tooltip, "tooltip.nameless_trinkets.wooden_stick_lore");
        TooltipUtils.appendSpacer(tooltip);

        if (TooltipUtils.isShiftDown()) {
            TooltipUtils.appendEffect(tooltip, "tooltip.nameless_trinkets.wooden_stick_1");
            TooltipUtils.appendEffect(tooltip, "tooltip.nameless_trinkets.wooden_stick_2", config.cooldown / 20.0f);
        } else {
            TooltipUtils.appendShift(tooltip);
        }
    }

    public static class Stats extends TrinketsStats {
        public float cooldown = 200;
        public boolean isEnable = true;

    }

}