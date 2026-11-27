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

public class ExplosionProofJacketBase extends TrinketItem<ExplosionProofJacketBase.Stats> {
    public static ExplosionProofJacketBase INSTANCE;

    public ExplosionProofJacketBase() {
        super(new TrinketData("explosion_proof_jacket", null, null, Stats.class));

        INSTANCE = this;
    }

    /**
     * At the moment is not available
     */
    /*
    @Override
    public boolean canBeHurtBy(DamageSource damageSource) {
        return !damageSource.is(DamageTypes.EXPLOSION);
    }
    */
    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay tooltipDisplay, Consumer<Component> tooltip, TooltipFlag flag) {
        Stats config = ExplosionProofJacketBase.INSTANCE.getTrinketConfig();
        if (!config.isEnable) {
            TooltipUtils.appendDisabled(tooltip);
            return;
        }

        TooltipUtils.appendLore(tooltip, "tooltip.nameless_trinkets.explosion_proof_jacket_lore");
        TooltipUtils.appendSpacer(tooltip);

        if (TooltipUtils.isShiftDown()) {
            TooltipUtils.appendEffect(tooltip, "tooltip.nameless_trinkets.explosion_proof_jacket_1", String.format("%.1f", config.blastDamagePercentageReduction) + "%");
            TooltipUtils.appendEffect(tooltip, "tooltip.nameless_trinkets.explosion_proof_jacket_2");
        } else {
            TooltipUtils.appendShift(tooltip);
        }
    }

    public static class Stats extends TrinketsStats {
        public float blastDamagePercentageReduction = 30.0F;
        public boolean isEnable = true;

    }

}