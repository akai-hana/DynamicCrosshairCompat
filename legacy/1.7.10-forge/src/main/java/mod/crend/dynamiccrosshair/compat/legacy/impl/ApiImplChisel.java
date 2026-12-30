package mod.crend.dynamiccrosshair.compat.legacy.impl;

import mod.crend.dynamiccrosshair.compat.CompatHandler;
import mod.crend.dynamiccrosshair.compat.legacy.helper.CompatUtil;
import mod.crend.dynamiccrosshair.component.InteractionType;
import mod.crend.dynamiccrosshair.impl.CrosshairContext;
import net.minecraft.item.ItemStack;

public class ApiImplChisel implements CompatHandler {
    @Override
    public String getNamespace() {
        return "chisel";
    }

    @Override
    public boolean isAlwaysInteractableBlock(CrosshairContext ctx) {
        return ctx.block != null && CompatUtil.isBlockNamed(ctx, "BlockAutoChisel", "BlockPresent");
    }

    @Override
    public InteractionType computeFromBlock(CrosshairContext ctx) {
        if (ctx.block != null && ctx.stack != null
                && CompatUtil.simpleContains(ctx.stack.getItem(), "Chisel")) {
            return InteractionType.USE_ITEM_ON_BLOCK;
        }
        return InteractionType.EMPTY;
    }

    @Override
    public InteractionType computeFromItem(CrosshairContext ctx) {
        ItemStack stack = ctx.stack;
        if (stack == null || !CompatUtil.itemClassStartsWith(stack, "team.chisel.")) {
            return InteractionType.EMPTY;
        }
        String sn = CompatUtil.simpleName(stack.getItem());
        if (sn.contains("ItemChisel") || sn.contains("BallOMoss") || sn.contains("SmashingRock")
                || sn.contains("Upgrade")) {
            return ctx.withBlock ? InteractionType.USE_ITEM_ON_BLOCK : InteractionType.NO_ACTION;
        }
        if (sn.contains("CloudInABottle")) return InteractionType.USE_ITEM;
        return InteractionType.EMPTY;
    }
}
