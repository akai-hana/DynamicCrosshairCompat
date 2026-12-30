package mod.crend.dynamiccrosshair.compat.legacy.impl;

import mod.crend.dynamiccrosshair.compat.CompatHandler;
import mod.crend.dynamiccrosshair.compat.legacy.helper.CompatUtil;
import mod.crend.dynamiccrosshair.component.InteractionType;
import mod.crend.dynamiccrosshair.impl.CrosshairContext;
import net.minecraft.item.ItemStack;

public class ApiImplAe2 implements CompatHandler {
    @Override
    public String getNamespace() {
        return "ae2";
    }

    @Override
    public boolean isAlwaysInteractableBlock(CrosshairContext ctx) {
        if (ctx.block == null || !CompatUtil.blockClassStartsWith(ctx.block, "appeng.block.")) return false;
        return CompatUtil.isBlockNamed(ctx,
                "BlockCraftingMonitor", "BlockMolecularAssembler", "BlockCraftingStorage",
                "BlockAdvancedCraftingStorage", "BlockSingularityCraftingStorage", "BlockCraftingUnit",
                "BlockAdvancedCraftingUnit", "BlockGrinder", "BlockCrank", "BlockInscriber",
                "BlockAdvancedInscriber", "BlockInterface", "BlockCellWorkbench", "BlockCharger",
                "BlockCondenser", "BlockCrystalGrowthChamber", "BlockPaint", "BlockPatternOptimizationMatrix",
                "BlockQuartzGrowthAccelerator", "BlockSecurity", "BlockStorageReshuffle",
                "BlockSuperMEReplenisher", "BlockVibrationChamber", "BlockController", "BlockWireless",
                "BlockWirelessConnector", "BlockWirelessHub", "BlockEnergyCell", "BlockQuantumLinkChamber",
                "BlockSpatialIOPort", "BlockSpatialPylon", "BlockSpatialNetworkRelay", "BlockSpatialLinkChamber",
                "BlockChest", "BlockDrive", "BlockIOPort", "BlockSkyChest");
    }

    @Override
    public InteractionType computeFromItem(CrosshairContext ctx) {
        ItemStack stack = ctx.stack;
        if (stack == null || !CompatUtil.itemClassStartsWith(stack, "appeng.items.tools")) {
            return InteractionType.EMPTY;
        }
        String sn = CompatUtil.simpleName(stack.getItem());
        if (sn.contains("Wrench") || sn.contains("NetworkTool") || sn.contains("CuttingKnife")) {
            return ctx.withBlock ? InteractionType.USE_ITEM_ON_BLOCK : InteractionType.NO_ACTION;
        }
        if (sn.contains("Sword") || sn.contains("Axe")) return InteractionType.MELEE_WEAPON;
        if (sn.contains("Pickaxe") || sn.contains("Spade") || sn.contains("Shovel")
                || sn.contains("Hoe") || sn.contains("Pick")) {
            return InteractionType.TOOL;
        }
        if (sn.contains("ChargedStaff") || sn.contains("MassCannon")) {
            return InteractionType.RANGED_WEAPON;
        }
        if (sn.contains("EntropyManipulator") || sn.contains("ColorApplicator")) {
            return ctx.withBlock ? InteractionType.USE_ITEM_ON_BLOCK : InteractionType.USE_ITEM;
        }
        if (CompatUtil.simpleContains(stack.getItem(), "PortableCell", "Wireless", "MemoryCard",
                "Visualiser", "BiometricCard", "Colorizer", "PriorityCard")) {
            return InteractionType.USE_ITEM;
        }
        return InteractionType.EMPTY;
    }
}
