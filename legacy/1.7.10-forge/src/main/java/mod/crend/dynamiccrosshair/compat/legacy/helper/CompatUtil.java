package mod.crend.dynamiccrosshair.compat.legacy.helper;

import mod.crend.dynamiccrosshair.impl.CrosshairContext;
import net.minecraft.block.Block;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;

import java.util.Locale;

/**
 * Reflection-free helpers for matching 1.7.10 mod content by class, interface, registry id and tile entity.
 */
public final class CompatUtil {
    private CompatUtil() {
    }

    public static String className(Object object) {
        return object == null ? "" : object.getClass().getName();
    }

    public static String simpleName(Object object) {
        return object == null ? "" : object.getClass().getSimpleName();
    }

    public static String lowerSimpleName(Object object) {
        return simpleName(object).toLowerCase(Locale.ROOT);
    }

    public static boolean hasType(Object object, String... typeNames) {
        if (object == null || typeNames == null) return false;
        return hasType(object.getClass(), typeNames);
    }

    private static boolean hasType(Class<?> type, String... typeNames) {
        while (type != null) {
            for (String name : typeNames) {
                if (type.getName().equals(name)) return true;
            }
            for (Class<?> implemented : type.getInterfaces()) {
                if (hasType(implemented, typeNames)) return true;
            }
            type = type.getSuperclass();
        }
        return false;
    }

    public static boolean implementsAny(Object object, String... interfaceNames) {
        if (object == null || interfaceNames == null) return false;
        return implementsAny(object.getClass(), interfaceNames);
    }

    private static boolean implementsAny(Class<?> type, String... interfaceNames) {
        while (type != null) {
            for (Class<?> implemented : type.getInterfaces()) {
                for (String name : interfaceNames) {
                    if (implemented.getName().equals(name)) return true;
                }
                if (implementsAny(implemented, interfaceNames)) return true;
            }
            type = type.getSuperclass();
        }
        return false;
    }

    public static boolean isWrench(ItemStack stack) {
        if (stack == null) return false;
        if (implementsAny(stack.getItem(),
                "buildcraft.api.tools.IToolWrench",
                "cofh.api.item.IToolHammer",
                "appeng.api.implementations.items.IAEWrench",
                "appeng.api.implementations.items.INetworkToolItem")) {
            return true;
        }
        String simple = lowerSimpleName(stack.getItem());
        return simple.contains("wrench") || simple.contains("crowbar");
    }

    public static boolean isInventoryTile(CrosshairContext ctx) {
        if (ctx.world == null || ctx.block == null) return false;
        TileEntity tile = ctx.world.getTileEntity(ctx.x, ctx.y, ctx.z);
        return tile instanceof IInventory;
    }

    public static boolean isBlockNamed(CrosshairContext ctx, String... names) {
        if (ctx.block == null) return false;
        String simple = simpleName(ctx.block);
        for (String name : names) {
            if (simple.equals(name)) return true;
        }
        return false;
    }

    public static boolean isItemNamed(CrosshairContext ctx, String... names) {
        if (ctx.stack == null) return false;
        String simple = simpleName(ctx.stack.getItem());
        for (String name : names) {
            if (simple.equals(name)) return true;
        }
        return false;
    }

    public static boolean simpleContains(Object object, String... parts) {
        String simple = lowerSimpleName(object);
        for (String part : parts) {
            if (simple.contains(part.toLowerCase(Locale.ROOT))) return true;
        }
        return false;
    }

    public static boolean idContains(CrosshairContext ctx, String... parts) {
        if (ctx.stack == null) return false;
        String id = CrosshairContext.itemId(ctx.stack).toLowerCase(Locale.ROOT);
        for (String part : parts) {
            if (id.contains(part.toLowerCase(Locale.ROOT))) return true;
        }
        return false;
    }

    public static boolean blockIdContains(CrosshairContext ctx, String... parts) {
        if (ctx.block == null) return false;
        String id = CrosshairContext.blockId(ctx.block).toLowerCase(Locale.ROOT);
        for (String part : parts) {
            if (id.contains(part.toLowerCase(Locale.ROOT))) return true;
        }
        return false;
    }

    public static boolean blockClassStartsWith(Block block, String prefix) {
        return block != null && block.getClass().getName().startsWith(prefix);
    }

    public static boolean itemClassStartsWith(ItemStack stack, String prefix) {
        return stack != null && stack.getItem().getClass().getName().startsWith(prefix);
    }

    public static boolean isLivingEntity(Object entity) {
        return entity instanceof net.minecraft.entity.EntityLivingBase;
    }
}
