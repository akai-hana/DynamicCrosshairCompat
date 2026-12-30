package mod.crend.dynamiccrosshair.compat.legacy.impl;

import mod.crend.dynamiccrosshair.compat.CompatHandler;
import mod.crend.dynamiccrosshair.compat.legacy.helper.CompatUtil;
import mod.crend.dynamiccrosshair.component.InteractionType;
import mod.crend.dynamiccrosshair.impl.CrosshairContext;
import net.minecraft.item.ItemStack;

public class ApiImplTinkers implements CompatHandler {
    @Override
    public String getNamespace() {
        return "tconstruct";
    }

    @Override
    public boolean isAlwaysInteractableBlock(CrosshairContext ctx) {
        if (ctx.block == null || !CompatUtil.blockClassStartsWith(ctx.block, "tconstruct.")) return false;
        return CompatUtil.isBlockNamed(ctx,
                "ToolStationBlock", "ToolForgeBlock", "CraftingStationBlock", "CraftingSlab",
                "FurnaceSlab", "DryingRack", "SmelteryBlock", "CastingTableBlock",
                "CastingBasinBlock", "CastingChannelBlock", "PartBuilder", "PatternChest",
                "StencilTable");
    }

    @Override
    public InteractionType computeFromBlock(CrosshairContext ctx) {
        if (ctx.block == null || ctx.stack == null) return InteractionType.EMPTY;
        if (CompatUtil.isBlockNamed(ctx, "DryingRack", "CastingTableBlock", "CastingBasinBlock")) {
            return InteractionType.USE_ITEM_ON_BLOCK;
        }
        return InteractionType.EMPTY;
    }

    @Override
    public InteractionType computeFromItem(CrosshairContext ctx) {
        ItemStack stack = ctx.stack;
        if (stack == null || !CompatUtil.itemClassStartsWith(stack, "tconstruct.")) {
            return InteractionType.EMPTY;
        }
        String cn = CompatUtil.className(stack.getItem());
        String sn = CompatUtil.simpleName(stack.getItem());
        if (CompatUtil.hasType(stack.getItem(), "tconstruct.library.tools.ToolCore")) {
            if (sn.contains("Bow") || sn.contains("Launcher")) return InteractionType.RANGED_WEAPON;
            if (sn.contains("Arrow") || sn.contains("Bolt")) return InteractionType.NO_ACTION;
            if (sn.contains("Chisel")) {
                return ctx.withBlock ? InteractionType.USE_ITEM_ON_BLOCK : InteractionType.NO_ACTION;
            }
            if (sn.contains("Shuriken") || sn.contains("Throwing") || sn.contains("Javelin")) {
                return InteractionType.THROW_ITEM;
            }
            if (CompatUtil.hasType(stack.getItem(), "tconstruct.library.tools.Weapon")) {
                return InteractionType.MELEE_WEAPON;
            }
            return InteractionType.TOOL;
        }
        if (cn.startsWith("tconstruct.items.tools.")) {
            if (sn.contains("Arrow") || sn.contains("Bolt")) return InteractionType.NO_ACTION;
            if (sn.contains("Shuriken") || sn.contains("Throwing") || sn.contains("Javelin")) {
                return InteractionType.THROW_ITEM;
            }
            if (sn.contains("PotionLauncher")) return InteractionType.RANGED_WEAPON;
        }
        if (cn.startsWith("tconstruct.armor.items.")) {
            if (sn.contains("Knapsack")) return InteractionType.USE_ITEM;
            if (sn.contains("DiamondApple") || sn.contains("Jerky")) return InteractionType.EMPTY;
            return InteractionType.EQUIP_ITEM;
        }
        if (cn.startsWith("tconstruct.weaponry.items.")) {
            if (sn.contains("Boneana") || sn.contains("Knife") || sn.contains("Shuriken")) {
                return InteractionType.MELEE_WEAPON;
            }
            if (sn.contains("Arrow") || sn.contains("Bolt")) return InteractionType.NO_ACTION;
            if (sn.contains("Bow") || sn.contains("Crossbow")) return InteractionType.RANGED_WEAPON;
        }
        return InteractionType.EMPTY;
    }
}
