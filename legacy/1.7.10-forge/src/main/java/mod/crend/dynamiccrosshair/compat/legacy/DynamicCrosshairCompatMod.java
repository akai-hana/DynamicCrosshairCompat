package mod.crend.dynamiccrosshair.compat.legacy;

import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.relauncher.Side;
import mod.crend.dynamiccrosshair.compat.Compatibility;
import mod.crend.dynamiccrosshair.compat.legacy.impl.ApiImplAe2;
import mod.crend.dynamiccrosshair.compat.legacy.impl.ApiImplBotania;
import mod.crend.dynamiccrosshair.compat.legacy.impl.ApiImplBuildCraft;
import mod.crend.dynamiccrosshair.compat.legacy.impl.ApiImplChisel;
import mod.crend.dynamiccrosshair.compat.legacy.impl.ApiImplDraconicEvolution;
import mod.crend.dynamiccrosshair.compat.legacy.impl.ApiImplEnderIO;
import mod.crend.dynamiccrosshair.compat.legacy.impl.ApiImplExtraUtilities;
import mod.crend.dynamiccrosshair.compat.legacy.impl.ApiImplForestry;
import mod.crend.dynamiccrosshair.compat.legacy.impl.ApiImplHarvestCraft;
import mod.crend.dynamiccrosshair.compat.legacy.impl.ApiImplIc2;
import mod.crend.dynamiccrosshair.compat.legacy.impl.ApiImplRailcraft;
import mod.crend.dynamiccrosshair.compat.legacy.impl.ApiImplStorageDrawers;
import mod.crend.dynamiccrosshair.compat.legacy.impl.ApiImplThaumcraft;
import mod.crend.dynamiccrosshair.compat.legacy.impl.ApiImplTinkers;
import mod.crend.dynamiccrosshair.compat.legacy.impl.ApiImplGeneric;

@Mod(modid = DynamicCrosshairCompatMod.MODID, name = "Dynamic Crosshair Compat",
        version = DynamicCrosshairCompatMod.VERSION, acceptedMinecraftVersions = "[1.7.10]",
        dependencies = "required-after:dynamiccrosshair", acceptableRemoteVersions = "*")
public class DynamicCrosshairCompatMod {
    public static final String MODID = "dynamiccrosshaircompat";
    public static final String VERSION = "4.4";

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        if (FMLCommonHandler.instance().getSide() != Side.CLIENT) {
            return;
        }
        Compatibility.register(new ApiImplTinkers());
        Compatibility.register(new ApiImplBotania());
        Compatibility.register(new ApiImplAe2());
        Compatibility.register(new ApiImplThaumcraft());
        Compatibility.register(new ApiImplExtraUtilities());
        Compatibility.register(new ApiImplBuildCraft());
        Compatibility.register(new ApiImplIc2());
        Compatibility.register(new ApiImplRailcraft());
        Compatibility.register(new ApiImplForestry());
        Compatibility.register(new ApiImplEnderIO());
        Compatibility.register(new ApiImplDraconicEvolution());
        Compatibility.register(new ApiImplChisel());
        Compatibility.register(new ApiImplHarvestCraft());
        Compatibility.register(new ApiImplStorageDrawers());
        Compatibility.register(new ApiImplGeneric());
    }
}
