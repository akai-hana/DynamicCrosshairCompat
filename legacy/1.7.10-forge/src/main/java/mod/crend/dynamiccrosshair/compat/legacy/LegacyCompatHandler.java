package mod.crend.dynamiccrosshair.compat.legacy;

import mod.crend.dynamiccrosshair.compat.CompatHandler;
import mod.crend.dynamiccrosshair.component.InteractionType;
import mod.crend.dynamiccrosshair.impl.CrosshairContext;

/**
 * Bridges 1.7.10 mod compatibility rules into the public Dynamic Crosshair compat API.
 */
public class LegacyCompatHandler implements CompatHandler {
    @Override
    public boolean isAlwaysInteractableBlock(CrosshairContext context) {
        return BlockRules.isAlwaysInteractable(context);
    }

    @Override
    public InteractionType computeBlockInteraction(CrosshairContext context) {
        return BlockRules.computeBlockInteraction(context);
    }

    @Override
    public InteractionType computeEntityInteraction(CrosshairContext context) {
        return EntityRules.computeEntityInteraction(context);
    }

    @Override
    public InteractionType computeItemInteraction(CrosshairContext context) {
        return ItemRules.computeItemInteraction(context);
    }
}
