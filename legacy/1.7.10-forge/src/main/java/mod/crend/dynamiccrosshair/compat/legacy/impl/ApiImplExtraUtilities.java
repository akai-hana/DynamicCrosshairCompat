package mod.crend.dynamiccrosshair.compat.legacy.impl;

import mod.crend.dynamiccrosshair.compat.CompatHandler;
import mod.crend.dynamiccrosshair.compat.legacy.helper.CompatUtil;
import mod.crend.dynamiccrosshair.component.InteractionType;
import mod.crend.dynamiccrosshair.impl.CrosshairContext;
import net.minecraft.item.ItemStack;

public class ApiImplExtraUtilities implements CompatHandler {
    @Override
    public String getNamespace() {
        return "extrautilities";
    }

    @Override
    public boolean isAlwaysInteractableBlock(CrosshairContext ctx) {
        if (ctx.block == null || !CompatUtil.blockClassStartsWith(ctx.block, "com.rwtema.extrautils.")) return false;
        return CompatUtil.isBlockNamed(ctx,
                "BlockDrum", "BlockEnderthermicPump", "BlockFilingCabinet", "BlockPeacefulTable",
                "BlockSoundMuffler", "BlockTimer", "BlockTradingPost", "BlockTrashCan");
    }

    @Override
    public InteractionType computeFromEntity(CrosshairContext ctx) {
        if (!ctx.withEntity || ctx.entity == null || ctx.stack == null) return InteractionType.EMPTY;
        if (!CompatUtil.isLivingEntity(ctx.entity)) return InteractionType.EMPTY;
        if (CompatUtil.simpleContains(ctx.stack.getItem(), "GoldenLasso")
                || CompatUtil.idContains(ctx, "golden_lasso")) {
            return InteractionType.USE_ITEM_ON_ENTITY;
        }
        return InteractionType.EMPTY;
    }

    @Override
    public InteractionType computeFromItem(CrosshairContext ctx) {
        ItemStack stack = ctx.stack;
        if (stack == null || !CompatUtil.itemClassStartsWith(stack, "com.rwtema.extrautils.")) {
            return InteractionType.EMPTY;
        }
        String sn = CompatUtil.simpleName(stack.getItem());
        if (sn.contains("BuildersWand") || sn.contains("WateringCan") || sn.contains("Paintbrush")) {
            return ctx.withBlock ? InteractionType.USE_ITEM_ON_BLOCK : InteractionType.NO_ACTION;
        }
        if (sn.contains("GoldenLasso")) {
            return ctx.withEntity ? InteractionType.USE_ITEM_ON_ENTITY : InteractionType.NO_ACTION;
        }
        if (sn.contains("DestructionPickaxe") || sn.contains("ErosionShovel")
                || sn.contains("TemporalHoe") || sn.contains("PrecisionShears")) {
            return InteractionType.TOOL;
        }
        if (sn.contains("HealingAxe") || sn.contains("EthericSword") || sn.contains("LawSword")
                || sn.contains("SwordSpike")) {
            return InteractionType.MELEE_WEAPON;
        }
        if (sn.contains("DivisionSigil") || sn.contains("Scanner") || sn.contains("GoldenBag")) {
            return InteractionType.USE_ITEM;
        }
        if (sn.contains("AngelRing") || sn.contains("Glove") || sn.contains("SonarGoggles")) {
            return InteractionType.EQUIP_ITEM;
        }
        return InteractionType.EMPTY;
    }
}
