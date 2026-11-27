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

public class PocketLightningRodBase extends TrinketItem<PocketLightningRodBase.Stats> {
    public static PocketLightningRodBase INSTANCE;

    public PocketLightningRodBase() {
        super(new TrinketData("pocket_lightning_rod", null, null, Stats.class));

        INSTANCE = this;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay tooltipDisplay, Consumer<Component> tooltip, TooltipFlag flag) {
        if (!trinketConfig.isEnable) {
            TooltipUtils.appendDisabled(tooltip);
            return;
        }

        TooltipUtils.appendLore(tooltip, "tooltip.nameless_trinkets.pocket_lightning_rod_lore");
        TooltipUtils.appendSpacer(tooltip);

        if (TooltipUtils.isShiftDown()) {
            TooltipUtils.appendEffect(tooltip, "tooltip.nameless_trinkets.pocket_lightning_rod_1");
        } else {
            TooltipUtils.appendShift(tooltip);
        }
    }

    public static class Stats extends TrinketsStats {
        public int thunders = 100;
        public boolean isEnable = true;

    }

}