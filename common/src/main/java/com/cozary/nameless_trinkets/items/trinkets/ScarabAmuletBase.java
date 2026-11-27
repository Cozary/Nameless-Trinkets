package com.cozary.nameless_trinkets.items.trinkets;

import com.cozary.nameless_trinkets.utils.TooltipUtils;
import com.cozary.nameless_trinkets.items.subTrinket.TrinketData;
import com.cozary.nameless_trinkets.items.subTrinket.TrinketItem;
import com.cozary.nameless_trinkets.items.subTrinket.TrinketsStats;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;

import java.util.function.Consumer;

public class ScarabAmuletBase extends TrinketItem<ScarabAmuletBase.Stats> {
    public static ScarabAmuletBase INSTANCE;

    public ScarabAmuletBase() {
        super(new TrinketData("scarab_amulet", null, null, Stats.class));

        INSTANCE = this;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay tooltipDisplay, Consumer<Component> tooltip, TooltipFlag flag) {
        Stats config = ScarabAmuletBase.INSTANCE.getTrinketConfig();
        if (!config.isEnable) {
            TooltipUtils.appendDisabled(tooltip);
            return;
        }

        TooltipUtils.appendLore(tooltip, "tooltip.nameless_trinkets.scarab_amulet_lore");
        TooltipUtils.appendSpacer(tooltip);

        if (TooltipUtils.isShiftDown()) {
            TooltipUtils.appendEffect(tooltip, "tooltip.nameless_trinkets.scarab_amulet_1", config.speedMultiplierPercentage + "%");
            TooltipUtils.appendEffect(tooltip, "tooltip.nameless_trinkets.scarab_amulet_2");
        } else {
            TooltipUtils.appendShift(tooltip);
            tooltip.accept(Component.literal("Suggested By: AzrouStone").withStyle(TooltipUtils.HINT));
        }
    }

    protected BlockPos getBlockPosBelowThatAffectsMyMovement(LivingEntity player) {
        return new BlockPos(player.getBlockX(), player.getBlockY() - 1, player.getBlockZ());
    }

    public static class Stats extends TrinketsStats {
        public float speedMultiplierPercentage = 110.0f;
        public boolean isEnable = true;

    }

}