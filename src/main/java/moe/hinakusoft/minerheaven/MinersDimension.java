package moe.hinakusoft.minerheaven;

import moe.hinakusoft.minerheaven.MinersHeaven;
import moe.hinakusoft.minerheaven.world.BlockModPortal;
import moe.hinakusoft.minerheaven.world.BlockPortalFire;
import moe.hinakusoft.minerheaven.world.ItemIgniter;
import moe.hinakusoft.minerheaven.world.MinersOldProvider;
import moe.hinakusoft.minerheaven.world.MinersProvider;
import moe.hinakusoft.minerheaven.world.OldModPortal;
import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.item.Item;
import net.minecraftforge.common.DimensionManager;

public class MinersDimension extends MinersHeaven {
   public static Item PortalIgniter;
   public static BlockModPortal modPortal;
   public static BlockPortalFire portalFire;
   public static OldModPortal oldPortal;

    public static void registerItemAndBlocks() {
    portalFire = (BlockPortalFire)(new BlockPortalFire())
        .setLightLevel(1.0F)
        .setBlockName("FirePortal");
    
    modPortal = (BlockModPortal)(new BlockModPortal())
        .setLightLevel(1.0F)
        .setBlockName("ModPortal");
    
    PortalIgniter = (new ItemIgniter())
        .setCreativeTab(modTab)
        .setUnlocalizedName("portalIgniter");
    
    oldPortal = (OldModPortal)(new OldModPortal())
        .setLightLevel(1.0F)
        .setBlockName("oldPortal");
    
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
