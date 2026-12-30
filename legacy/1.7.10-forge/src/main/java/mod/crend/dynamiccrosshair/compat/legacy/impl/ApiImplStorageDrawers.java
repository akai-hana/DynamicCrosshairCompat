package mod.crend.dynamiccrosshair.compat.legacy.impl;

import mod.crend.dynamiccrosshair.compat.CompatHandler;
import mod.crend.dynamiccrosshair.compat.legacy.helper.CompatUtil;
import mod.crend.dynamiccrosshair.component.InteractionType;
import mod.crend.dynamiccrosshair.impl.CrosshairContext;
import net.minecraft.item.ItemStack;

public class ApiImplStorageDrawers implements CompatHandler {
    @Override
    public String getNamespace() {
        return "storagedrawers";
    }

    @Override
    public boolean isAlwaysInteractableBlock(CrosshairContext ctx) {
        if (ctx.block == null || !CompatUtil.blockClassStartsWith(ctx.block, "com.jaquadro.minecraft.storagedrawers.")) {
            return false;
        }
        String lowerSn = CompatUtil.lowerSimpleName(ctx.block);
        if (lowerSn.contains("trim")) return false;
        return lowerSn.contains("drawers") || lowerSn.contains("controller")
                || lowerSn.contains("framingtable") || lowerSn.contains("slave");
    }

    @Override
    public InteractionType computeFromBlock(CrosshairContext ctx) {
        if (ctx.block == null || ctx.stack == null) return InteractionType.EMPTY;
        if (CompatUtil.blockClassStartsWith(ctx.block, "com.jaquadro.minecraft.storagedrawers.")
                && CompatUtil.simpleContains(ctx.stack.getItem(), "Tape", "PersonalKey", "QuantifyKey",
                "ShroudKey", "Upgrade")) {
            return InteractionType.USE_ITEM_ON_BLOCK;
        }
        return InteractionType.EMPTY;
    }

    @Override
    public InteractionType computeFromItem(CrosshairContext ctx) {
        ItemStack stack = ctx.stack;
        if (stack == null || !CompatUtil.itemClassStartsWith(stack, "com.jaquadro.minecraft.storagedrawers.")) {
            return InteractionType.EMPTY;
        }
        if (CompatUtil.simpleContains(stack.getItem(), "ItemTape", "PersonalKey", "QuantifyKey",
                "ShroudKey", "Upgrade")) {
            return ctx.withBlock ? InteractionType.USE_ITEM_ON_BLOCK : InteractionType.NO_ACTION;
        }
        return InteractionType.EMPTY;
    }
}
