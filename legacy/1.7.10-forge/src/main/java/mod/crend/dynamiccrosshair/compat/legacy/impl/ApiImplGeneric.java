package mod.crend.dynamiccrosshair.compat.legacy.impl;

import mod.crend.dynamiccrosshair.compat.CompatHandler;
import mod.crend.dynamiccrosshair.compat.legacy.helper.CompatUtil;
import mod.crend.dynamiccrosshair.component.InteractionType;
import mod.crend.dynamiccrosshair.impl.CrosshairContext;
import net.minecraft.item.ItemStack;

import java.util.Locale;

/**
 * Generic fallback for 1.7.10 mods without a dedicated handler: inventory-bearing blocks and common
 * tool/weapon/equipment naming conventions.
 */
public class ApiImplGeneric implements CompatHandler {
    @Override
    public String getNamespace() {
        return "generic";
    }

    @Override
    public boolean isAlwaysInteractableBlock(CrosshairContext ctx) {
        if (ctx.block == null) return false;
        String className = CompatUtil.className(ctx.block);
        String id = CrosshairContext.blockId(ctx.block);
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

    @Override
    public InteractionType computeFromItem(CrosshairContext ctx) {
        ItemStack stack = ctx.stack;
        if (stack == null) return InteractionType.EMPTY;
        String cn = CompatUtil.className(stack.getItem());
        String id = CrosshairContext.itemId(stack);
        if (id.startsWith("minecraft:") || cn.startsWith("net.minecraft.")) {
            return InteractionType.EMPTY;
        }

        if (CompatUtil.isWrench(stack)) {
            return ctx.withBlock ? InteractionType.USE_ITEM_ON_BLOCK : InteractionType.NO_ACTION;
        }
        String name = (CompatUtil.simpleName(stack.getItem()) + " " + id).toLowerCase(Locale.ROOT);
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
