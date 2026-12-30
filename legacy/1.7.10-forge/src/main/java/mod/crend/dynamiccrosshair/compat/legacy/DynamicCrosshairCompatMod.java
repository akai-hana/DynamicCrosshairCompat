package mod.crend.dynamiccrosshair.compat.legacy;

import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.relauncher.Side;
import mod.crend.dynamiccrosshair.compat.Compatibility;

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
        Compatibility.register(new LegacyCompatHandler());
    }
}
