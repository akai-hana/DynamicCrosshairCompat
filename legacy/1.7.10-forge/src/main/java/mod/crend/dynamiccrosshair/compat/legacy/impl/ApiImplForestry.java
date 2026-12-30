package mod.crend.dynamiccrosshair.compat.legacy.impl;

import mod.crend.dynamiccrosshair.compat.CompatHandler;
import mod.crend.dynamiccrosshair.compat.legacy.helper.CompatUtil;
import mod.crend.dynamiccrosshair.component.InteractionType;
import mod.crend.dynamiccrosshair.impl.CrosshairContext;
import net.minecraft.item.ItemStack;

public class ApiImplForestry implements CompatHandler {
    @Override
    public String getNamespace() {
        return "forestry";
    }

    @Override
    public InteractionType computeFromEntity(CrosshairContext ctx) {
        if (!ctx.withEntity || ctx.entity == null || ctx.stack == null) return InteractionType.EMPTY;
        if (!CompatUtil.isLivingEntity(ctx.entity)) return InteractionType.EMPTY;
        if (CompatUtil.itemClassStartsWith(ctx.stack, "forestry.")
                && CompatUtil.simpleContains(ctx.stack.getItem(), "Pipette")) {
            return InteractionType.USE_ITEM_ON_ENTITY;
        }
        return InteractionType.EMPTY;
    }

    @Override
    public InteractionType computeFromItem(CrosshairContext ctx) {
        ItemStack stack = ctx.stack;
        if (stack == null || !CompatUtil.itemClassStartsWith(stack, "forestry.")) {
            return InteractionType.EMPTY;
        }
        String sn = CompatUtil.simpleName(stack.getItem());
        if (sn.contains("Wrench") || sn.contains("Grafter") || sn.contains("Scoop")
                || sn.contains("SolderingIron") || sn.contains("Pipette")) {
            if (sn.contains("Pipette") && ctx.withEntity) return InteractionType.USE_ITEM_ON_ENTITY;
            return ctx.withBlock ? InteractionType.USE_ITEM_ON_BLOCK : InteractionType.NO_ACTION;
        }
        if (sn.contains("Treealyzer") || sn.contains("Flutterlyzer") || sn.contains("Analyzer")) {
            return InteractionType.USE_ITEM;
        }
        if (sn.contains("Backpack")) return InteractionType.EQUIP_ITEM;
        return InteractionType.EMPTY;
    }
}
