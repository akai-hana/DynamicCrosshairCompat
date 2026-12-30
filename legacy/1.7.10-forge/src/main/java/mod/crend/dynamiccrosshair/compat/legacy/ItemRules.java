package mod.crend.dynamiccrosshair.compat.legacy;

import mod.crend.dynamiccrosshair.component.InteractionType;
import mod.crend.dynamiccrosshair.impl.CrosshairContext;
import net.minecraft.item.ItemStack;

import java.util.Locale;

final class ItemRules {
    private ItemRules() {
    }

    static InteractionType computeItemInteraction(CrosshairContext ctx) {
        ItemStack stack = ctx.stack;
        if (stack == null) return InteractionType.EMPTY;

        String cn = CompatUtil.className(stack.getItem());
        String sn = CompatUtil.simpleName(stack.getItem());
        String id = CrosshairContext.itemId(stack);
        String lowerId = id.toLowerCase(Locale.ROOT);

        InteractionType result = null;

        if (cn.startsWith("tconstruct.")) {
            result = tinkers(ctx, cn, sn);
        } else if (cn.startsWith("vazkii.botania.")) {
            result = botania(ctx, cn, sn);
        } else if (cn.startsWith("appeng.")) {
            result = ae2(ctx, cn, sn);
        } else if (cn.startsWith("thaumcraft.")) {
            result = thaumcraft(ctx, cn, sn);
        } else if (cn.startsWith("com.rwtema.extrautils.")) {
            result = extraUtilities(ctx, cn, sn);
        } else if (cn.startsWith("buildcraft.")) {
            result = buildcraft(ctx, cn, sn);
        } else if (cn.startsWith("ic2.")) {
            result = ic2(ctx, cn, sn);
        } else if (cn.startsWith("mods.railcraft.")) {
            result = railcraft(ctx, cn, sn);
        } else if (cn.startsWith("forestry.")) {
            result = forestry(ctx, cn, sn);
        } else if (cn.startsWith("crazypants.enderio.")) {
            result = enderIO(ctx, cn, sn);
        } else if (cn.startsWith("com.brandon3055.draconicevolution.")) {
            result = draconicEvolution(ctx, cn, sn);
        } else if (cn.startsWith("team.chisel.")) {
            result = chisel(ctx, cn, sn);
        } else if (cn.startsWith("com.pam.harvestcraft.")) {
            result = harvestCraft(ctx, cn, sn);
        } else if (cn.startsWith("com.jaquadro.minecraft.storagedrawers.")) {
            result = storageDrawers(ctx, cn, sn);
        }

        if (result != null && result != InteractionType.EMPTY) return result;

        if (!id.startsWith("minecraft:") && !cn.startsWith("net.minecraft.")) {
            return genericModded(ctx, cn, sn, lowerId);
        }
        return InteractionType.EMPTY;
    }

    private static InteractionType tinkers(CrosshairContext ctx, String cn, String sn) {
        if (CompatUtil.hasType(ctx.stack.getItem(), "tconstruct.library.tools.ToolCore")) {
            if (sn.contains("Bow") || sn.contains("Launcher")) return InteractionType.RANGED_WEAPON;
            if (sn.contains("Arrow") || sn.contains("Bolt")) return InteractionType.NO_ACTION;
            if (sn.contains("Chisel")) {
                return ctx.withBlock ? InteractionType.USE_ITEM_ON_BLOCK : InteractionType.NO_ACTION;
            }
            if (sn.contains("Shuriken") || sn.contains("Throwing") || sn.contains("Javelin")) {
                return InteractionType.THROW_ITEM;
            }
            if (CompatUtil.hasType(ctx.stack.getItem(), "tconstruct.library.tools.Weapon")) {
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

    private static InteractionType botania(CrosshairContext ctx, String cn, String sn) {
        if (cn.contains(".item.equipment.tool")) {
            if (sn.contains("Bow")) return InteractionType.RANGED_WEAPON;
            if (sn.contains("Sword") || sn.contains("Dagger")) return InteractionType.MELEE_WEAPON;
            if (sn.contains("Axe")) return InteractionType.MELEE_WEAPON;
            if (sn.contains("Pick") || sn.contains("Shovel") || sn.contains("Shears")) {
                return InteractionType.TOOL;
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
        if (sn.contains("CraftingHalo") || sn.contains("Lexicon") || sn.contains("Sextant")
                || sn.contains("ManaTablet") || sn.contains("ManaMirror") || sn.contains("WorldSeed")
                || sn.contains("GrassHorn") || sn.contains("OpenBucket") || sn.contains("WaterBowl")
                || sn.contains("ObedienceStick") || sn.contains("Fertilizer") || sn.contains("GrassSeeds")
                || sn.contains("Cacophonium")) {
            return InteractionType.USE_ITEM;
        }
        if (cn.contains(".equipment.bauble.") || cn.contains(".bauble.")
                || sn.contains("Armor") || sn.contains("Ring") || sn.contains("Amulet")
                || sn.contains("Belt") || sn.contains("Bauble")) {
            return InteractionType.EQUIP_ITEM;
        }
        return InteractionType.EMPTY;
    }

    private static InteractionType ae2(CrosshairContext ctx, String cn, String sn) {
        if (!cn.startsWith("appeng.items.tools")) return InteractionType.EMPTY;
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
        if (sn.contains("PortableCell") || sn.contains("Wireless") || sn.contains("MemoryCard")
                || sn.contains("Visualiser") || sn.contains("BiometricCard") || sn.contains("Colorizer")
                || sn.contains("PriorityCard")) {
            return InteractionType.USE_ITEM;
        }
        return InteractionType.EMPTY;
    }

    private static InteractionType thaumcraft(CrosshairContext ctx, String cn, String sn) {
        if (!cn.startsWith("thaumcraft.common.items")) return InteractionType.EMPTY;
        if (sn.contains("WandCasting")) {
            return ctx.withBlock ? InteractionType.USE_ITEM_ON_BLOCK : InteractionType.USE_ITEM;
        }
        if (sn.contains("FocusPouch") || sn.contains("Thaumonomicon") || sn.contains("Thaumometer")
                || sn.contains("HandMirror") || sn.contains("SanityChecker") || sn.contains("ResearchNotes")
                || sn.contains("Inkwell")) {
            return InteractionType.USE_ITEM;
        }
        if (sn.contains("Resonator")) {
            return ctx.withBlock ? InteractionType.USE_ITEM_ON_BLOCK : InteractionType.NO_ACTION;
        }
        if (sn.contains("PrimalCrusher")) return InteractionType.TOOL;
        if (sn.contains("BowBone") || sn.contains("ItemBow")) return InteractionType.RANGED_WEAPON;
        if (sn.contains("PrimalArrow")) return InteractionType.NO_ACTION;
        if (sn.contains("Sword") || sn.contains("CrimsonSword")) return InteractionType.MELEE_WEAPON;
        if (sn.contains("Axe")) return InteractionType.MELEE_WEAPON;
        if (sn.contains("Pickaxe") || sn.contains("Shovel") || sn.contains("Hoe")) {
            return InteractionType.TOOL;
        }
        if (sn.contains("WandCap") || sn.contains("WandRod")) return InteractionType.NO_ACTION;
        if (sn.contains("Goggles") || sn.contains("BootsTraveller") || sn.contains("HoverHarness")
                || sn.contains("Armor") || sn.contains("Amulet") || sn.contains("Ring")
                || sn.contains("Belt") || sn.contains("Charm")) {
            return InteractionType.EQUIP_ITEM;
        }
        if (cn.contains(".baubles.")) return InteractionType.EQUIP_ITEM;
        return InteractionType.EMPTY;
    }

    private static InteractionType extraUtilities(CrosshairContext ctx, String cn, String sn) {
        if (!cn.startsWith("com.rwtema.extrautils.")) return InteractionType.EMPTY;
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

    private static InteractionType buildcraft(CrosshairContext ctx, String cn, String sn) {
        if (!cn.startsWith("buildcraft.")) return InteractionType.EMPTY;
        if (sn.contains("Wrench") || sn.contains("Paintbrush")) {
            return ctx.withBlock ? InteractionType.USE_ITEM_ON_BLOCK : InteractionType.NO_ACTION;
        }
        if (sn.contains("Blueprint") || sn.contains("Template") || sn.contains("ConstructionMarker")
                || sn.contains("GateCopier") || sn.contains("MapLocation") || sn.contains("ItemList")) {
            return ctx.withBlock ? InteractionType.USE_ITEM_ON_BLOCK : InteractionType.USE_ITEM;
        }
        if (sn.contains("Tablet") || sn.contains("RedstoneBoard") || sn.contains("Robot")) {
            return InteractionType.USE_ITEM;
        }
        return InteractionType.EMPTY;
    }

    private static InteractionType ic2(CrosshairContext ctx, String cn, String sn) {
        if (!cn.startsWith("ic2.") || cn.startsWith("ic2.api.")) return InteractionType.EMPTY;
        if (sn.contains("Wrench") || sn.contains("Treetap")) {
            return ctx.withBlock ? InteractionType.USE_ITEM_ON_BLOCK : InteractionType.NO_ACTION;
        }
        if (sn.contains("MiningLaser") || sn.contains("PlasmaLauncher")) {
            return InteractionType.RANGED_WEAPON;
        }
        if (sn.contains("NanoSaber") || sn.contains("Sword")) return InteractionType.MELEE_WEAPON;
        if (sn.contains("Axe")) return InteractionType.MELEE_WEAPON;
        if (sn.contains("Drill") || sn.contains("Chainsaw") || sn.contains("Cutter")
                || sn.contains("Hammer") || sn.contains("LathingTool") || sn.contains("Hoe")
                || sn.contains("WeedingTrowel")) {
            return InteractionType.TOOL;
        }
        if (sn.contains("Sprayer") || sn.contains("Obscurator") || sn.contains("ToolPainter")) {
            return ctx.withBlock ? InteractionType.USE_ITEM_ON_BLOCK : InteractionType.USE_ITEM;
        }
        if (sn.contains("Scanner") || sn.contains("Meter") || sn.contains("Cropnalyzer")
                || sn.contains("Debugger") || sn.contains("Toolbox") || sn.contains("FrequencyTransmitter")
                || sn.contains("Remote") || sn.contains("Windmeter")) {
            return InteractionType.USE_ITEM;
        }
        return InteractionType.EMPTY;
    }

    private static InteractionType railcraft(CrosshairContext ctx, String cn, String sn) {
        if (!cn.startsWith("mods.railcraft.")) return InteractionType.EMPTY;
        if (sn.contains("Crowbar")) {
            return ctx.withBlock ? InteractionType.USE_ITEM_ON_BLOCK : InteractionType.NO_ACTION;
        }
        if (sn.contains("MagnifyingGlass") || sn.contains("Notepad") || sn.contains("RoutingTable")
                || sn.contains("Ticket") || sn.contains("WhistleTuner") || sn.contains("SignalLabel")
                || sn.contains("ElectricMeter")) {
            return InteractionType.USE_ITEM;
        }
        if (sn.contains("Firestone")) {
            return ctx.withBlock ? InteractionType.USE_ITEM_ON_BLOCK : InteractionType.USE_ITEM;
        }
        return InteractionType.EMPTY;
    }

    private static InteractionType forestry(CrosshairContext ctx, String cn, String sn) {
        if (!cn.startsWith("forestry.")) return InteractionType.EMPTY;
        if (sn.contains("Wrench") || sn.contains("Grafter") || sn.contains("Scoop")
                || sn.contains("SolderingIron") || sn.contains("Pipette")) {
            if (sn.contains("Pipette") && ctx.withEntity) return InteractionType.USE_ITEM_ON_ENTITY;
            return ctx.withBlock ? InteractionType.USE_ITEM_ON_BLOCK : InteractionType.NO_ACTION;
        }
        if (sn.contains("Treealyzer") || sn.contains("Flutterlyzer") || sn.contains("Analyzer")) {
            return InteractionType.USE_ITEM;
        }
        if (sn.contains("Backpack")) return InteractionType.EQUIP_ITEM;
        return InteractionType.EMPTY;
    }

    private static InteractionType enderIO(CrosshairContext ctx, String cn, String sn) {
        if (!cn.startsWith("crazypants.enderio.")) return InteractionType.EMPTY;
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

    private static InteractionType draconicEvolution(CrosshairContext ctx, String cn, String sn) {
        if (!cn.startsWith("com.brandon3055.draconicevolution.")) return InteractionType.EMPTY;
        if (sn.contains("Wrench")) {
            return ctx.withBlock ? InteractionType.USE_ITEM_ON_BLOCK : InteractionType.NO_ACTION;
        }
        if (sn.contains("Staff") || sn.contains("MassCannon")) return InteractionType.RANGED_WEAPON;
        if (sn.contains("Bow")) return InteractionType.RANGED_WEAPON;
        if (sn.contains("Sword") || sn.contains("Axe")) return InteractionType.MELEE_WEAPON;
        if (sn.contains("Pickaxe") || sn.contains("Shovel") || sn.contains("Hoe")) {
            return InteractionType.TOOL;
        }
        if (sn.contains("SafetyMatch")) {
            return ctx.withBlock ? InteractionType.USE_ITEM_ON_BLOCK : InteractionType.NO_ACTION;
        }
        if (sn.contains("Magnet") || sn.contains("Teleporter") || sn.contains("InfoTablet")
                || sn.contains("Key") || sn.contains("FluxCapacitor")) {
            return InteractionType.USE_ITEM;
        }
        if (sn.contains("MobSoul")) {
            return ctx.withEntity ? InteractionType.USE_ITEM_ON_ENTITY : InteractionType.NO_ACTION;
        }
        if (sn.contains("Armor")) return InteractionType.EQUIP_ITEM;
        return InteractionType.EMPTY;
    }

    private static InteractionType chisel(CrosshairContext ctx, String cn, String sn) {
        if (!cn.startsWith("team.chisel.")) return InteractionType.EMPTY;
        if (sn.contains("ItemChisel") || sn.contains("BallOMoss") || sn.contains("SmashingRock")
                || sn.contains("Upgrade")) {
            return ctx.withBlock ? InteractionType.USE_ITEM_ON_BLOCK : InteractionType.NO_ACTION;
        }
        if (sn.contains("CloudInABottle")) return InteractionType.USE_ITEM;
        return InteractionType.EMPTY;
    }

    private static InteractionType harvestCraft(CrosshairContext ctx, String cn, String sn) {
        if (!cn.startsWith("com.pam.harvestcraft.")) return InteractionType.EMPTY;
        if (sn.contains("ItemPamBook")) return InteractionType.USE_ITEM;
        if (sn.contains("ItemPamGarden")) {
            return ctx.withBlock ? InteractionType.PLACE_BLOCK : InteractionType.NO_ACTION;
        }
        if (sn.contains("ItemPamTool")) return InteractionType.TOOL;
        return InteractionType.EMPTY;
    }

    private static InteractionType storageDrawers(CrosshairContext ctx, String cn, String sn) {
        if (!cn.startsWith("com.jaquadro.minecraft.storagedrawers.")) return InteractionType.EMPTY;
        if (sn.contains("ItemTape") || sn.contains("PersonalKey") || sn.contains("QuantifyKey")
                || sn.contains("ShroudKey") || sn.contains("Upgrade")) {
            return ctx.withBlock ? InteractionType.USE_ITEM_ON_BLOCK : InteractionType.NO_ACTION;
        }
        return InteractionType.EMPTY;
    }

    private static InteractionType genericModded(CrosshairContext ctx, String cn, String sn, String id) {
        if (CompatUtil.isWrench(ctx.stack)) {
            return ctx.withBlock ? InteractionType.USE_ITEM_ON_BLOCK : InteractionType.NO_ACTION;
        }
        String name = (sn + " " + id).toLowerCase(Locale.ROOT);
        if (containsAny(name, "shuriken", "chakram", "grenade", "dart", "javelin",
                "throwing", "tomahawk", "boomerang", "molotov")) {
            return InteractionType.THROW_ITEM;
        }
        if (containsAny(name, "bow", "crossbow", "launcher", "gun", "cannon", "blaster",
                "pistol", "rifle")) {
            return InteractionType.RANGED_WEAPON;
        }
        if (containsAny(name, "pickaxe", "shovel", "spade", "hoe", "drill", "chainsaw",
                "saw", "hammer", "excavator")) {
            return InteractionType.TOOL;
        }
        if (containsAny(name, "sword", "blade", "katana", "saber", "dagger", "battleaxe",
                "cleaver", "scythe", "spear", "halberd", "mace") || name.contains("axe")) {
            if (name.contains("lumberaxe") || name.contains("battleaxe")) return InteractionType.TOOL;
            return InteractionType.MELEE_WEAPON;
        }
        if (containsAny(name, "helmet", "chestplate", "leggings", "boots", "goggles",
                "armor", "backpack", "glove", "ring", "amulet", "belt", "bauble")) {
            return InteractionType.EQUIP_ITEM;
        }
        if (containsAny(name, "book", "tablet", "mirror", "scanner", "meter", "analyzer",
                "debugger", "toolbox", "lexicon", "notepad", "remote", "gps")) {
            return InteractionType.USE_ITEM;
        }
        if (containsAny(name, "wateringcan", "wand", "brush", "paintbrush", "tape")) {
            return ctx.withBlock ? InteractionType.USE_ITEM_ON_BLOCK : InteractionType.NO_ACTION;
        }
        if (containsAny(name, "lasso", "soulvessel", "mobsoul")) {
            return ctx.withEntity ? InteractionType.USE_ITEM_ON_ENTITY : InteractionType.NO_ACTION;
        }
        return InteractionType.EMPTY;
    }

    private static boolean containsAny(String haystack, String... needles) {
        for (String needle : needles) {
            if (haystack.contains(needle)) return true;
        }
        return false;
    }
}
