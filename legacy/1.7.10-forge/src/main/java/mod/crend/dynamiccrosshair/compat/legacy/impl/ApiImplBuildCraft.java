package mod.crend.dynamiccrosshair.compat.legacy.impl;

import mod.crend.dynamiccrosshair.compat.CompatHandler;
import mod.crend.dynamiccrosshair.compat.legacy.helper.CompatUtil;
import mod.crend.dynamiccrosshair.component.InteractionType;
import mod.crend.dynamiccrosshair.impl.CrosshairContext;
import net.minecraft.item.ItemStack;

public class ApiImplBuildCraft implements CompatHandler {
    @Override
    public String getNamespace() {
        return "buildcraft";
    }

    @Override
    public InteractionType computeFromItem(CrosshairContext ctx) {
        ItemStack stack = ctx.stack;
        if (stack == null || !CompatUtil.itemClassStartsWith(stack, "buildcraft.")) {
            return InteractionType.EMPTY;
        }
        String sn = CompatUtil.simpleName(stack.getItem());
        if (sn.contains("Wrench") || sn.contains("Paintbrush")) {
            return ctx.withBlock ? InteractionType.USE_ITEM_ON_BLOCK : InteractionType.NO_ACTION;
        }
        if (sn.contains("Blueprint") || sn.contains("Template") || sn.contains("ConstructionMarker")
                || sn.contains("GateCopier") || sn.contains("MapLocation") || sn.contains("ItemList")) {
            return ctx.withBlock ? InteractionType.USE_ITEM_ON_BLOCK : InteractionType.USE_ITEM;
        }
        if (sn.contains("Tablet") || sn.contains("RedstoneBoard") || sn.contains("Robot")) {
            return InteractionType.USE_ITEM;
        }
        return InteractionType.EMPTY;
    }
}
