package moe.hinakusoft.minerheaven;

import moe.hinakusoft.minerheaven.MinersHeaven;
import moe.hinakusoft.minerheaven.world.BlockModPortal;
import moe.hinakusoft.minerheaven.world.BlockPortalFire;
import moe.hinakusoft.minerheaven.world.ItemIgniter;
import moe.hinakusoft.minerheaven.world.MinersOldProvider;
import moe.hinakusoft.minerheaven.world.MinersProvider;
import moe.hinakusoft.minerheaven.world.oldModPortal;
import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.item.Item;
import net.minecraftforge.common.DimensionManager;

public class MinersDimension extends MinersHeaven {
   public static Item PortalIgniter;
   public static BlockModPortal modPortal;
   public static BlockPortalFire portalFire;
   public static oldModPortal oldPortal;
/*
   public static void registerItemAndBlocks() {
      portalFire = (BlockPortalFire)(new BlockPortalFire()).func_149715_a(1.0F).func_149663_c("FirePortal");
      modPortal = (BlockModPortal)(new BlockModPortal()).func_149715_a(1.0F).func_149663_c("ModPortal");
      PortalIgniter = (new ItemIgniter()).func_77637_a(modTab).func_77655_b("portalIgniter");
      oldPortal = (oldModPortal)(new oldModPortal()).func_149715_a(1.0F).func_149663_c("oldPortal");
      GameRegistry.registerBlock(modPortal, modPortal.func_149739_a());
      GameRegistry.registerBlock(portalFire, portalFire.func_149739_a());
      GameRegistry.registerItem(PortalIgniter, PortalIgniter.func_77658_a());
      GameRegistry.registerBlock(oldPortal, oldPortal.func_149739_a());
   }
*/

    public static void registerItemAndBlocks() {
    portalFire = (BlockPortalFire)(new BlockPortalFire())
        .setLightOpacity(1)
        .setUnlocalizedName("FirePortal");
    
    modPortal = (BlockModPortal)(new BlockModPortal())
        .setLightOpacity(1)
        .setUnlocalizedName("ModPortal");
    
    PortalIgniter = (new ItemIgniter())
        .setCreativeTab(modTab)
        .setUnlocalizedName("portalIgniter");
    
    oldPortal = (oldModPortal)(new oldModPortal())
        .setLightOpacity(1)
        .setUnlocalizedName("oldPortal");
    
    GameRegistry.registerBlock(modPortal, modPortal.getUnlocalizedName());
    GameRegistry.registerBlock(portalFire, portalFire.getUnlocalizedName());
    GameRegistry.registerItem(PortalIgniter, PortalIgniter.getUnlocalizedName());
    GameRegistry.registerBlock(oldPortal, oldPortal.getUnlocalizedName());
}

   public static void registerDimension() {
      DimensionManager.registerProviderType(10, MinersProvider.class, true);
      DimensionManager.registerDimension(10, 10);
      DimensionManager.registerProviderType(11, MinersOldProvider.class, true);
      DimensionManager.registerDimension(11, 11);
   }
}
