package mod.crend.dynamiccrosshair.compat.legacy;

import mod.crend.dynamiccrosshair.component.InteractionType;
import mod.crend.dynamiccrosshair.impl.CrosshairContext;

final class EntityRules {
    private EntityRules() {
    }

    static InteractionType computeEntityInteraction(CrosshairContext ctx) {
        if (!ctx.withEntity || ctx.entity == null || ctx.stack == null) return InteractionType.EMPTY;
        if (!CompatUtil.isLivingEntity(ctx.entity)) return InteractionType.EMPTY;

        String cn = CompatUtil.className(ctx.stack.getItem());
        String simple = CompatUtil.simpleName(ctx.stack.getItem());

        // Mob-capturing tools from supported mods.
        if (simple.contains("GoldenLasso") || simple.contains("MobSoul")
                || simple.contains("SoulVessel") || simple.contains("Lasso")) {
            return InteractionType.USE_ITEM_ON_ENTITY;
        }
        if (cn.startsWith("vazkii.botania.") && simple.contains("Cacophonium")) {
            return InteractionType.USE_ITEM_ON_ENTITY;
        }
        if (simple.contains("Pipette")) {
            return InteractionType.USE_ITEM_ON_ENTITY;
        }
        return InteractionType.EMPTY;
    }
}
