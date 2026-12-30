package mod.crend.dynamiccrosshair.compat.legacy.impl;

import mod.crend.dynamiccrosshair.compat.CompatHandler;
import mod.crend.dynamiccrosshair.compat.legacy.helper.CompatUtil;
import mod.crend.dynamiccrosshair.component.InteractionType;
import mod.crend.dynamiccrosshair.impl.CrosshairContext;
import net.minecraft.item.ItemStack;

public class ApiImplRailcraft implements CompatHandler {
    @Override
    public String getNamespace() {
        return "railcraft";
    }

    @Override
    public InteractionType computeFromItem(CrosshairContext ctx) {
        ItemStack stack = ctx.stack;
        if (stack == null || !CompatUtil.itemClassStartsWith(stack, "mods.railcraft.")) {
            return InteractionType.EMPTY;
        }
        String sn = CompatUtil.simpleName(stack.getItem());
        if (sn.contains("Crowbar")) {
            return ctx.withBlock ? InteractionType.USE_ITEM_ON_BLOCK : InteractionType.NO_ACTION;
        }
        if (CompatUtil.simpleContains(stack.getItem(), "MagnifyingGlass", "Notepad", "RoutingTable",
                "Ticket", "WhistleTuner", "SignalLabel", "ElectricMeter")) {
            return InteractionType.USE_ITEM;
        }
        if (sn.contains("Firestone")) {
            return ctx.withBlock ? InteractionType.USE_ITEM_ON_BLOCK : InteractionType.USE_ITEM;
        }
        return InteractionType.EMPTY;
    }
}
