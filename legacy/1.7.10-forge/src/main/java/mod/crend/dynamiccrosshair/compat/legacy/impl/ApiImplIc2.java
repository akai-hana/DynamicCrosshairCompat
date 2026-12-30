package mod.crend.dynamiccrosshair.compat.legacy.impl;

import mod.crend.dynamiccrosshair.compat.CompatHandler;
import mod.crend.dynamiccrosshair.compat.legacy.helper.CompatUtil;
import mod.crend.dynamiccrosshair.component.InteractionType;
import mod.crend.dynamiccrosshair.impl.CrosshairContext;
import net.minecraft.item.ItemStack;

public class ApiImplIc2 implements CompatHandler {
    @Override
    public String getNamespace() {
        return "ic2";
    }

    @Override
    public InteractionType computeFromItem(CrosshairContext ctx) {
        ItemStack stack = ctx.stack;
        if (stack == null) return InteractionType.EMPTY;
        String cn = CompatUtil.className(stack.getItem());
        if (!cn.startsWith("ic2.") || cn.startsWith("ic2.api.")) return InteractionType.EMPTY;
        String sn = CompatUtil.simpleName(stack.getItem());
        if (sn.contains("Wrench") || sn.contains("Treetap")) {
            return ctx.withBlock ? InteractionType.USE_ITEM_ON_BLOCK : InteractionType.NO_ACTION;
        }
        if (sn.contains("MiningLaser") || sn.contains("PlasmaLauncher")) {
            return InteractionType.RANGED_WEAPON;
        }
        if (sn.contains("NanoSaber") || sn.contains("Sword") || sn.contains("Axe")) {
            return InteractionType.MELEE_WEAPON;
        }
        if (sn.contains("Drill") || sn.contains("Chainsaw") || sn.contains("Cutter")
                || sn.contains("Hammer") || sn.contains("LathingTool") || sn.contains("Hoe")
                || sn.contains("WeedingTrowel")) {
            return InteractionType.TOOL;
        }
        if (sn.contains("Sprayer") || sn.contains("Obscurator") || sn.contains("ToolPainter")) {
            return ctx.withBlock ? InteractionType.USE_ITEM_ON_BLOCK : InteractionType.USE_ITEM;
        }
        if (CompatUtil.simpleContains(stack.getItem(), "Scanner", "Meter", "Cropnalyzer",
                "Debugger", "Toolbox", "FrequencyTransmitter", "Remote", "Windmeter")) {
            return InteractionType.USE_ITEM;
        }
        return InteractionType.EMPTY;
    }
}
