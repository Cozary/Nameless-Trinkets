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

public class LightGlovesBase extends TrinketItem<LightGlovesBase.Stats> {
    public static LightGlovesBase INSTANCE;

    public LightGlovesBase() {
        super(new TrinketData("light_gloves", null, null, Stats.class));

        INSTANCE = this;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay tooltipDisplay, Consumer<Component> tooltip, TooltipFlag flag) {
        Stats config = LightGlovesBase.INSTANCE.getTrinketConfig();
        if (!config.isEnable) {
            TooltipUtils.appendDisabled(tooltip);
            return;
        }

        TooltipUtils.appendLore(tooltip, "tooltip.nameless_trinkets.light_gloves_lore");
        TooltipUtils.appendSpacer(tooltip);

        if (TooltipUtils.isShiftDown()) {
            TooltipUtils.appendEffect(tooltip, "tooltip.nameless_trinkets.light_gloves_1", config.miningSpeedPercentage + "%");
        } else {
            TooltipUtils.appendShift(tooltip);
            tooltip.accept(Component.literal("Suggested By: emu").withStyle(TooltipUtils.HINT));
        }
    }

    public static class Stats extends TrinketsStats {
        public float miningSpeedPercentage = 200.0F;
        public boolean isEnable = true;

    }

}