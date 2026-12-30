package mod.crend.dynamiccrosshair.compat.legacy.impl;

import mod.crend.dynamiccrosshair.compat.CompatHandler;
import mod.crend.dynamiccrosshair.compat.legacy.helper.CompatUtil;
import mod.crend.dynamiccrosshair.component.InteractionType;
import mod.crend.dynamiccrosshair.impl.CrosshairContext;
import net.minecraft.item.ItemStack;

public class ApiImplThaumcraft implements CompatHandler {
    @Override
    public String getNamespace() {
        return "thaumcraft";
    }

    @Override
    public boolean isAlwaysInteractableBlock(CrosshairContext ctx) {
        if (ctx.block == null || !CompatUtil.blockClassStartsWith(ctx.block, "thaumcraft.common.blocks.")) return false;
        return CompatUtil.isBlockNamed(ctx,
                "BlockTable", "BlockAlchemyFurnace", "BlockArcaneFurnace", "BlockChestHungry",
                "BlockJar", "BlockEssentiaReservoir", "BlockStoneDevice", "BlockMetalDevice",
                "BlockWoodenDevice", "BlockMirror", "BlockMagicBox", "BlockLifter");
    }

    @Override
    public InteractionType computeFromItem(CrosshairContext ctx) {
        ItemStack stack = ctx.stack;
        if (stack == null || !CompatUtil.itemClassStartsWith(stack, "thaumcraft.common.items")) {
            return InteractionType.EMPTY;
        }
        String cn = CompatUtil.className(stack.getItem());
        String sn = CompatUtil.simpleName(stack.getItem());
        if (sn.contains("WandCasting")) {
            return ctx.withBlock ? InteractionType.USE_ITEM_ON_BLOCK : InteractionType.USE_ITEM;
        }
        if (CompatUtil.simpleContains(stack.getItem(), "FocusPouch", "Thaumonomicon", "Thaumometer",
                "HandMirror", "SanityChecker", "ResearchNotes", "Inkwell")) {
            return InteractionType.USE_ITEM;
        }
        if (sn.contains("Resonator")) {
            return ctx.withBlock ? InteractionType.USE_ITEM_ON_BLOCK : InteractionType.NO_ACTION;
        }
        if (sn.contains("PrimalCrusher")) return InteractionType.TOOL;
        if (sn.contains("BowBone") || sn.contains("ItemBow")) return InteractionType.RANGED_WEAPON;
        if (sn.contains("PrimalArrow")) return InteractionType.NO_ACTION;
        if (sn.contains("Sword") || sn.contains("CrimsonSword") || sn.contains("Axe")) {
            return InteractionType.MELEE_WEAPON;
        }
        if (sn.contains("Pickaxe") || sn.contains("Shovel") || sn.contains("Hoe")) {
            return InteractionType.TOOL;
        }
        if (sn.contains("WandCap") || sn.contains("WandRod")) return InteractionType.NO_ACTION;
        if (sn.contains("Goggles") || sn.contains("BootsTraveller") || sn.contains("HoverHarness")
                || sn.contains("Armor") || sn.contains("Amulet") || sn.contains("Ring")
                || sn.contains("Belt") || sn.contains("Charm") || cn.contains(".baubles.")) {
            return InteractionType.EQUIP_ITEM;
        }
        return InteractionType.EMPTY;
    }
}
