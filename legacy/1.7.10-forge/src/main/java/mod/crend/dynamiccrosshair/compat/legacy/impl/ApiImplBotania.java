package mod.crend.dynamiccrosshair.compat.legacy.impl;

import mod.crend.dynamiccrosshair.compat.CompatHandler;
import mod.crend.dynamiccrosshair.compat.legacy.helper.CompatUtil;
import mod.crend.dynamiccrosshair.component.InteractionType;
import mod.crend.dynamiccrosshair.impl.CrosshairContext;
import net.minecraft.item.ItemStack;

public class ApiImplBotania implements CompatHandler {
    @Override
    public String getNamespace() {
        return "botania";
    }

    @Override
    public boolean isAlwaysInteractableBlock(CrosshairContext ctx) {
        if (ctx.block == null || !CompatUtil.blockClassStartsWith(ctx.block, "vazkii.botania.")) return false;
        return CompatUtil.isBlockNamed(ctx,
                "BlockAltar", "BlockPool", "BlockSpreader", "BlockBrewery", "BlockHourglass",
                "BlockOpenCrate", "BlockCacophonium", "BlockIncensePlate", "BlockSparkChanger",
                "BlockAvatar", "BlockRuneAltar", "BlockTerraPlate", "BlockEnchanter", "BlockDistributor",
                "BlockPrism", "BlockManaVoid", "BlockManaDetector", "BlockTurntable", "BlockBellows",
                "BlockAlchemyCatalyst", "BlockConjurationCatalyst", "BlockForestDrum", "BlockPump",
                "BlockSpawnerClaw", "BlockTinyPlanet", "BlockCocoon", "BlockAlfPortal",
                "BlockCrystalCube", "BlockCrystalFunnel", "BlockCrystalIndex", "BlockCrystalInterceptor",
                "BlockCrystalRetainer", "BlockManaBeacon", "BlockTeruTeruBozu");
    }

    @Override
    public InteractionType computeFromBlock(CrosshairContext ctx) {
        if (ctx.block == null || ctx.stack == null) return InteractionType.EMPTY;
        String sn = CompatUtil.simpleName(ctx.block);
        String itemSn = CompatUtil.simpleName(ctx.stack.getItem());
        if (sn.equals("BlockAltar")) {
            if (CompatUtil.isItemNamed(ctx, "ItemBucket") || itemSn.equals("ItemBucket")
                    || CompatUtil.idContains(ctx, "water_bucket", "lava_bucket")) {
                return InteractionType.USE_ITEM_ON_BLOCK;
            }
        }
        if (sn.equals("BlockPool")) {
            if (CompatUtil.simpleContains(ctx.stack.getItem(), "ManaSpark", "Spark", "Dye")
                    || CompatUtil.idContains(ctx, "dye")) {
                return InteractionType.USE_ITEM_ON_BLOCK;
            }
        }
        if (sn.equals("BlockSpreader")) {
            if (CompatUtil.simpleContains(ctx.stack.getItem(), "Lens", "Wool", "Scaffolding")) {
                return InteractionType.USE_ITEM_ON_BLOCK;
            }
        }
        if (sn.equals("BlockHourglass") && CompatUtil.idContains(ctx, "sand")) {
            return InteractionType.USE_ITEM_ON_BLOCK;
        }
        return InteractionType.EMPTY;
    }

    @Override
    public InteractionType computeFromEntity(CrosshairContext ctx) {
        if (!ctx.withEntity || ctx.entity == null || ctx.stack == null) return InteractionType.EMPTY;
        if (!CompatUtil.isLivingEntity(ctx.entity)) return InteractionType.EMPTY;
        if (CompatUtil.itemClassStartsWith(ctx.stack, "vazkii.botania.")
                && CompatUtil.simpleContains(ctx.stack.getItem(), "Cacophonium")) {
            return InteractionType.USE_ITEM_ON_ENTITY;
        }
        return InteractionType.EMPTY;
    }

    @Override
    public InteractionType computeFromItem(CrosshairContext ctx) {
        ItemStack stack = ctx.stack;
        if (stack == null || !CompatUtil.itemClassStartsWith(stack, "vazkii.botania.")) {
            return InteractionType.EMPTY;
        }
        String cn = CompatUtil.className(stack.getItem());
        String sn = CompatUtil.simpleName(stack.getItem());
        if (cn.contains(".item.equipment.tool")) {
            if (sn.contains("Bow")) return InteractionType.RANGED_WEAPON;
            if (sn.contains("Sword") || sn.contains("Dagger") || sn.contains("Axe")) {
                return InteractionType.MELEE_WEAPON;
            }
            return InteractionType.TOOL;
        }
        if (cn.contains(".item.rod.")) {
            if (sn.contains("Missile") || sn.contains("Tornado")) return InteractionType.USE_ITEM;
            return ctx.withBlock ? InteractionType.USE_ITEM_ON_BLOCK : InteractionType.NO_ACTION;
        }
        if (sn.contains("ManaGun") || sn.contains("Slingshot")) return InteractionType.RANGED_WEAPON;
        if (sn.contains("ThornChakram") || sn.contains("VineBall")) return InteractionType.THROW_ITEM;
        if (sn.contains("TwigWand")) {
            return ctx.withBlock ? InteractionType.USE_ITEM_ON_BLOCK : InteractionType.NO_ACTION;
        }
        if (CompatUtil.simpleContains(stack.getItem(), "CraftingHalo", "Lexicon", "Sextant",
                "ManaTablet", "ManaMirror", "WorldSeed", "GrassHorn", "OpenBucket", "WaterBowl",
                "ObedienceStick", "Fertilizer", "GrassSeeds", "Cacophonium")) {
            return InteractionType.USE_ITEM;
        }
        if (cn.contains(".equipment.bauble.") || cn.contains(".bauble.")
                || CompatUtil.simpleContains(stack.getItem(), "Armor", "Ring", "Amulet", "Belt", "Bauble")) {
            return InteractionType.EQUIP_ITEM;
        }
        return InteractionType.EMPTY;
    }
}
