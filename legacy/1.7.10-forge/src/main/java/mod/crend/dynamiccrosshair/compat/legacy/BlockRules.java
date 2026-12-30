package mod.crend.dynamiccrosshair.compat.legacy;

import mod.crend.dynamiccrosshair.component.InteractionType;
import mod.crend.dynamiccrosshair.impl.CrosshairContext;

import java.util.Locale;

final class BlockRules {
    private BlockRules() {
    }

    static boolean isAlwaysInteractable(CrosshairContext ctx) {
        if (ctx.block == null) return false;
        String cn = CompatUtil.className(ctx.block);
        String sn = CompatUtil.simpleName(ctx.block);
        String id = CrosshairContext.blockId(ctx.block).toLowerCase(Locale.ROOT);
        String lowerSn = sn.toLowerCase(Locale.ROOT);

        // Botania: magical blocks with custom right-click behavior.
        if (cn.startsWith("vazkii.botania.")) {
            for (String name : new String[]{
                    "BlockAltar", "BlockPool", "BlockSpreader", "BlockBrewery", "BlockHourglass",
                    "BlockOpenCrate", "BlockCacophonium", "BlockIncensePlate", "BlockSparkChanger",
                    "BlockAvatar", "BlockRuneAltar", "BlockTerraPlate", "BlockEnchanter", "BlockDistributor",
                    "BlockPrism", "BlockManaVoid", "BlockManaDetector", "BlockTurntable", "BlockBellows",
                    "BlockAlchemyCatalyst", "BlockConjurationCatalyst", "BlockForestDrum", "BlockPump",
                    "BlockSpawnerClaw", "BlockTinyPlanet", "BlockCocoon", "BlockAlfPortal",
                    "BlockCrystalCube", "BlockCrystalFunnel", "BlockCrystalIndex", "BlockCrystalInterceptor",
                    "BlockCrystalRetainer", "BlockManaBeacon", "BlockTeruTeruBozu", "BlockOpenCrate"
            }) {
                if (sn.equals(name)) return true;
            }
        }

        // Tinkers' Construct: stations, smeltery controllers and casting blocks.
        if (cn.startsWith("tconstruct.")) {
            for (String name : new String[]{
                    "ToolStationBlock", "ToolForgeBlock", "CraftingStationBlock", "CraftingSlab",
                    "FurnaceSlab", "DryingRack", "SmelteryBlock", "CastingTableBlock",
                    "CastingBasinBlock", "CastingChannelBlock", "PartBuilder", "PatternChest",
                    "StencilTable"
            }) {
                if (sn.equals(name)) return true;
            }
        }

        // Applied Energistics 2: avoid cable buses and decorative blocks.
        if (cn.startsWith("appeng.block.")) {
            for (String name : new String[]{
                    "BlockCraftingMonitor", "BlockMolecularAssembler", "BlockCraftingStorage",
                    "BlockAdvancedCraftingStorage", "BlockSingularityCraftingStorage", "BlockCraftingUnit",
                    "BlockAdvancedCraftingUnit", "BlockGrinder", "BlockCrank", "BlockInscriber",
                    "BlockAdvancedInscriber", "BlockInterface", "BlockCellWorkbench", "BlockCharger",
                    "BlockCondenser", "BlockCrystalGrowthChamber", "BlockPaint", "BlockPatternOptimizationMatrix",
                    "BlockQuartzGrowthAccelerator", "BlockSecurity", "BlockStorageReshuffle",
                    "BlockSuperMEReplenisher", "BlockVibrationChamber", "BlockController", "BlockWireless",
                    "BlockWirelessConnector", "BlockWirelessHub", "BlockEnergyCell", "BlockQuantumLinkChamber",
                    "BlockSpatialIOPort", "BlockSpatialPylon", "BlockSpatialNetworkRelay", "BlockSpatialLinkChamber",
                    "BlockChest", "BlockDrive", "BlockIOPort", "BlockSkyChest"
            }) {
                if (sn.equals(name)) return true;
            }
        }

        // Thaumcraft: only the blocks that actually expose an interaction, not tubes or decorations.
        if (cn.startsWith("thaumcraft.common.blocks.")) {
            for (String name : new String[]{
                    "BlockTable", "BlockAlchemyFurnace", "BlockArcaneFurnace", "BlockChestHungry",
                    "BlockJar", "BlockEssentiaReservoir", "BlockStoneDevice", "BlockMetalDevice",
                    "BlockWoodenDevice", "BlockMirror", "BlockMagicBox", "BlockLifter"
            }) {
                if (sn.equals(name)) return true;
            }
        }

        // Extra Utilities.
        if (cn.startsWith("com.rwtema.extrautils.")) {
            for (String name : new String[]{
                    "BlockDrum", "BlockEnderthermicPump", "BlockFilingCabinet", "BlockPeacefulTable",
                    "BlockSoundMuffler", "BlockTimer", "BlockTradingPost", "BlockTrashCan"
            }) {
                if (sn.equals(name)) return true;
            }
        }

        // Chisel.
        if (sn.equals("BlockAutoChisel") || sn.equals("BlockPresent")) return true;

        // HarvestCraft GTNH.
        if (cn.startsWith("com.pam.harvestcraft.")) {
            for (String name : new String[]{
                    "BlockPamAnimalTrap", "BlockPamApiary", "BlockPamBeehive", "BlockPamChurn",
                    "BlockPamCuttingBoard", "BlockPamFishTrap", "BlockPamGrinder", "BlockPamMarket",
                    "BlockPamOven", "BlockPamPot", "BlockPamPresser", "BlockPamQuern", "BlockPamSink"
            }) {
                if (sn.equals(name)) return true;
            }
        }

        // Storage Drawers.
        if (cn.startsWith("com.jaquadro.minecraft.storagedrawers.")) {
            if (lowerSn.contains("drawers") || lowerSn.contains("controller")
                    || lowerSn.contains("framingtable") || lowerSn.contains("slave")) {
                return !lowerSn.contains("trim");
            }
        }

        // Generic fallback for modded blocks exposing an inventory (machines, chests, barrels...).
        return isModdedInventoryBlock(ctx, cn, id);
    }

    private static boolean isModdedInventoryBlock(CrosshairContext ctx, String className, String id) {
        if (className.startsWith("net.minecraft.") || id.startsWith("minecraft:")) return false;
        if (!CompatUtil.isInventoryTile(ctx)) return false;

        String combined = (className + " " + id + " " + CompatUtil.simpleName(ctx.block))
                .toLowerCase(Locale.ROOT);
        String[] exclusions = {
                "pipe", "duct", "conduit", "cable", "wire", "tube", "beam", "shaft", "gear",
                "multipart", "frame", "scaffold", "track", "rail", "torch", "sign", "plant",
                "crop", "sapling", "flower", "trim", "decor", "glass", "lamp", "light",
                "fence", "wall", "stairs", "slab", "door", "gate", "cover", "facade", "plug",
                "upgrade", "module", "part", "panel", "sheet", "plate", "block_metal", "ore"
        };
        for (String exclusion : exclusions) {
            if (combined.contains(exclusion)) return false;
        }
        return true;
    }

    static InteractionType computeBlockInteraction(CrosshairContext ctx) {
        if (ctx.block == null || ctx.stack == null) return InteractionType.EMPTY;
        String sn = CompatUtil.simpleName(ctx.block);
        String itemSn = CompatUtil.simpleName(ctx.stack.getItem());

        // Botania specific item-on-block interactions.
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
        if (sn.equals("BlockHourglass")) {
            if (CompatUtil.idContains(ctx, "sand")) return InteractionType.USE_ITEM_ON_BLOCK;
        }

        // Tinkers' Construct casting and drying interactions.
        if (sn.equals("DryingRack") || sn.equals("CastingTableBlock") || sn.equals("CastingBasinBlock")) {
            return InteractionType.USE_ITEM_ON_BLOCK;
        }

        // Chisel and Storage Drawers upgrades act on a targeted block.
        if (CompatUtil.simpleContains(ctx.stack.getItem(), "Chisel")) {
            return InteractionType.USE_ITEM_ON_BLOCK;
        }
        if (CompatUtil.className(ctx.block).startsWith("com.jaquadro.minecraft.storagedrawers.")) {
            if (CompatUtil.simpleContains(ctx.stack.getItem(), "Tape", "PersonalKey", "QuantifyKey",
                    "ShroudKey", "Upgrade")) {
                return InteractionType.USE_ITEM_ON_BLOCK;
            }
        }

        return InteractionType.EMPTY;
    }
}
