package mod.crend.dynamiccrosshair.compat.legacy.impl;

import mod.crend.dynamiccrosshair.compat.CompatHandler;
import mod.crend.dynamiccrosshair.compat.legacy.helper.CompatUtil;
import mod.crend.dynamiccrosshair.component.InteractionType;
import mod.crend.dynamiccrosshair.impl.CrosshairContext;
import net.minecraft.item.ItemStack;

public class ApiImplEnderIO implements CompatHandler {
    @Override
    public String getNamespace() {
        return "enderio";
    }

    @Override
    public InteractionType computeFromEntity(CrosshairContext ctx) {
        if (!ctx.withEntity || ctx.entity == null || ctx.stack == null) return InteractionType.EMPTY;
        if (!CompatUtil.isLivingEntity(ctx.entity)) return InteractionType.EMPTY;
        if (CompatUtil.itemClassStartsWith(ctx.stack, "crazypants.enderio.")
                && CompatUtil.simpleContains(ctx.stack.getItem(), "SoulVessel")) {
            return InteractionType.USE_ITEM_ON_ENTITY;
        }
        return InteractionType.EMPTY;
    }

    @Override
    public InteractionType computeFromItem(CrosshairContext ctx) {
        ItemStack stack = ctx.stack;
        if (stack == null || !CompatUtil.itemClassStartsWith(stack, "crazypants.enderio.")) {
            return InteractionType.EMPTY;
        }
        String sn = CompatUtil.simpleName(stack.getItem());
        if (sn.contains("YetaWrench") || sn.contains("ConduitProbe")) {
            return ctx.withBlock ? InteractionType.USE_ITEM_ON_BLOCK : InteractionType.NO_ACTION;
        }
        if (sn.contains("SoulVessel")) {
            return ctx.withEntity ? InteractionType.USE_ITEM_ON_ENTITY : InteractionType.USE_ITEM;
        }
        if (sn.contains("Magnet")) return InteractionType.USE_ITEM;
        if (sn.contains("GliderWing") || sn.contains("Armor")) return InteractionType.EQUIP_ITEM;
        return InteractionType.EMPTY;
    }
}
