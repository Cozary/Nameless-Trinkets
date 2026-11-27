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

public class GhastEyeBase extends TrinketItem<GhastEyeBase.Stats> {
    public static GhastEyeBase INSTANCE;

    public GhastEyeBase() {
        super(new TrinketData("ghast_eye", null, null, Stats.class));

        INSTANCE = this;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay tooltipDisplay, Consumer<Component> tooltip, TooltipFlag flag) {
        Stats config = GhastEyeBase.INSTANCE.getTrinketConfig();
        if (!config.isEnable) {
            TooltipUtils.appendDisabled(tooltip);
            return;
        }

        TooltipUtils.appendLore(tooltip, "tooltip.nameless_trinkets.ghast_eye_lore");
        TooltipUtils.appendSpacer(tooltip);

        if (TooltipUtils.isShiftDown()) {
            TooltipUtils.appendEffect(tooltip, "tooltip.nameless_trinkets.ghast_eye_1", String.valueOf(config.extraHearts));
            TooltipUtils.appendEffect(tooltip, "tooltip.nameless_trinkets.ghast_eye_2");
            TooltipUtils.appendEffect(tooltip, "tooltip.nameless_trinkets.ghast_eye_3");
        } else {
            TooltipUtils.appendShift(tooltip);
        }
    }

    public static class Stats extends TrinketsStats {
        public float extraHearts = 10.0F;
        public int regenerationTime = 150;
        public int regenerationExtraTime = 40;
        public int regenerationLevel = 0;
        public boolean isEnable = true;

    }

}