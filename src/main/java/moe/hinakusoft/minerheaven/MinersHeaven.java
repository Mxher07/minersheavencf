package moe.hinakusoft.minerheaven;

import cpw.mods.fml.common.Loader;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.Mod.EventHandler;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.block.Block;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraftforge.common.MinecraftForge;
import moe.hinakusoft.minerheaven.utls.EventReciever;
import moe.hinakusoft.minerheaven.utls.LangRegistry;
import moe.hinakusoft.minerheaven.utls.OreDictRegistry;
import moe.hinakusoft.minerheaven.world.biome.BiomeGenMine;

@Mod(
   modid = "miners",
   version = "3.1.3CF",
   name = "Miner\'s Heaven"
)
public class MinersHeaven {
   public static final String MODID = "miners";
   public static final String VERSION = "3.1.3CF";
   public static final String FOLDER = "miners:";

   @SidedProxy(
      clientSide = "moe.hinakusoft.minerheaven.ClientProxy",
      serverSide = "moe.hinakusoft.minerheaven.ServerProxy"
   )
   public static ServerProxy proxy;

   public static Block oreBauxite;
   public static Block oreChromite;
   public static Block oreFluorite;
   public static Block oreLead;
   public static Block oreSilver;
   public static Block oreCopper;
   public static Block oreTin;
   public static Block orePlatinum;
   public static Block oreAmethyst;
   public static Block oreJade;
   public static Block oreOpal;
   public static Block oreMystery;
   public static Block Bauxite;
   public static Block Chromite;
   public static Block Fluorite;
   public static Block Lead;
   public static Block Silver;
   public static Block Bronze;
   public static Block Platinum;
   public static Block Amethyst;
   public static Block Jade;
   public static Block oreGypsum;
   public static Block GypsumBlock;
   public static Block Opal;

   public static CreativeTabs modTab = new TabMinersHeaven("Miner\'s Heaven");
   public static BiomeGenBase MineBiome = new BiomeGenMine(11);
   public static BiomeGenBase MineBiomeOld = new BiomeGenMine.Old(12);
   public static boolean isAPILoaded;

   @EventHandler
   public void preInit(FMLPreInitializationEvent event) {
      isAPILoaded = Loader.isModLoaded("UpdaterAPI");
      MinersBlock.registerBlock();
      MinersItem.registerItems();
      MinersDimension.registerItemAndBlocks();
      MinersDimension.registerDimension();
      MinersArmor.registerArmor();
      ModCraftingManager.addRecipes();
      GameRegistry.registerWorldGenerator(new BlockGenerator(), 0);
      MinecraftForge.EVENT_BUS.register(new EventReciever());
      if(isAPILoaded) {
         new LangRegistry.ThreadCreateLang(event.getModConfigurationDirectory());
      }
   }

   @EventHandler
   public void init(FMLInitializationEvent event) {
      OreDictRegistry.registerAll();
   }
}
