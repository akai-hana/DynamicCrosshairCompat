package mod.crend.dynamiccrosshair.compat.legacy.impl;

import mod.crend.dynamiccrosshair.compat.CompatHandler;
import mod.crend.dynamiccrosshair.compat.legacy.helper.CompatUtil;
import mod.crend.dynamiccrosshair.component.InteractionType;
import mod.crend.dynamiccrosshair.impl.CrosshairContext;
import net.minecraft.item.ItemStack;

public class ApiImplHarvestCraft implements CompatHandler {
    @Override
    public String getNamespace() {
        return "harvestcraft";
    }

    @Override
    public boolean isAlwaysInteractableBlock(CrosshairContext ctx) {
        if (ctx.block == null || !CompatUtil.blockClassStartsWith(ctx.block, "com.pam.harvestcraft.")) return false;
        return CompatUtil.isBlockNamed(ctx,
                "BlockPamAnimalTrap", "BlockPamApiary", "BlockPamBeehive", "BlockPamChurn",
                "BlockPamCuttingBoard", "BlockPamFishTrap", "BlockPamGrinder", "BlockPamMarket",
                "BlockPamOven", "BlockPamPot", "BlockPamPresser", "BlockPamQuern", "BlockPamSink");
    }

    @Override
    public InteractionType computeFromItem(CrosshairContext ctx) {
        ItemStack stack = ctx.stack;
        if (stack == null || !CompatUtil.itemClassStartsWith(stack, "com.pam.harvestcraft.")) {
            return InteractionType.EMPTY;
        }
        String sn = CompatUtil.simpleName(stack.getItem());
        if (sn.contains("ItemPamBook")) return InteractionType.USE_ITEM;
        if (sn.contains("ItemPamGarden")) {
            return ctx.withBlock ? InteractionType.PLACE_BLOCK : InteractionType.NO_ACTION;
        }
        if (sn.contains("ItemPamTool")) return InteractionType.TOOL;
        return InteractionType.EMPTY;
    }
}
