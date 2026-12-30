package mod.crend.dynamiccrosshair.compat.legacy.impl;

import mod.crend.dynamiccrosshair.compat.CompatHandler;
import mod.crend.dynamiccrosshair.compat.legacy.helper.CompatUtil;
import mod.crend.dynamiccrosshair.component.InteractionType;
import mod.crend.dynamiccrosshair.impl.CrosshairContext;
import net.minecraft.item.ItemStack;

public class ApiImplDraconicEvolution implements CompatHandler {
    @Override
    public String getNamespace() {
        return "draconicevolution";
    }

    @Override
    public InteractionType computeFromEntity(CrosshairContext ctx) {
        if (!ctx.withEntity || ctx.entity == null || ctx.stack == null) return InteractionType.EMPTY;
        if (!CompatUtil.isLivingEntity(ctx.entity)) return InteractionType.EMPTY;
        if (CompatUtil.itemClassStartsWith(ctx.stack, "com.brandon3055.draconicevolution.")
                && CompatUtil.simpleContains(ctx.stack.getItem(), "MobSoul")) {
            return InteractionType.USE_ITEM_ON_ENTITY;
        }
        return InteractionType.EMPTY;
    }

    @Override
    public InteractionType computeFromItem(CrosshairContext ctx) {
        ItemStack stack = ctx.stack;
        if (stack == null || !CompatUtil.itemClassStartsWith(stack, "com.brandon3055.draconicevolution.")) {
            return InteractionType.EMPTY;
        }
        String sn = CompatUtil.simpleName(stack.getItem());
        if (sn.contains("Wrench")) {
            return ctx.withBlock ? InteractionType.USE_ITEM_ON_BLOCK : InteractionType.NO_ACTION;
        }
        if (sn.contains("Staff") || sn.contains("MassCannon") || sn.contains("Bow")) {
            return InteractionType.RANGED_WEAPON;
        }
        if (sn.contains("Sword") || sn.contains("Axe")) return InteractionType.MELEE_WEAPON;
        if (sn.contains("Pickaxe") || sn.contains("Shovel") || sn.contains("Hoe")) {
            return InteractionType.TOOL;
        }
        if (sn.contains("SafetyMatch")) {
            return ctx.withBlock ? InteractionType.USE_ITEM_ON_BLOCK : InteractionType.NO_ACTION;
        }
        if (CompatUtil.simpleContains(stack.getItem(), "Magnet", "Teleporter", "InfoTablet",
                "Key", "FluxCapacitor")) {
            return InteractionType.USE_ITEM;
        }
        if (sn.contains("MobSoul")) {
            return ctx.withEntity ? InteractionType.USE_ITEM_ON_ENTITY : InteractionType.NO_ACTION;
        }
        if (sn.contains("Armor")) return InteractionType.EQUIP_ITEM;
        return InteractionType.EMPTY;
    }
}
