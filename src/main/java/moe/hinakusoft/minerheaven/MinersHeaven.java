package moe.hinakusoft.minerheaven;

import moe.hinakusoft.minerheaven.BlockGenerator;
import moe.hinakusoft.minerheaven.MinersArmor;
import moe.hinakusoft.minerheaven.MinersBlock;
import moe.hinakusoft.minerheaven.MinersDimension;
import moe.hinakusoft.minerheaven.MinersItem;
import moe.hinakusoft.minerheaven.ModCraftingManager;
import moe.hinakusoft.minerheaven.ServerProxy;
import moe.hinakusoft.minerheaven.TabMinersHeaven;
import moe.hinakusoft.minerheaven.utls.EventReciever;
import moe.hinakusoft.minerheaven.utls.LangRegistry;
import moe.hinakusoft.minerheaven.world.biome.BiomeGenMine;
import cpw.mods.fml.common.Loader;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.Mod.EventHandler;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.registry.GameRegistry;
import java.io.File;
import java.io.PrintStream;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.ChatComponentText;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraftforge.common.MinecraftForge;

@Mod(
   modid = "miners",
   version = "v3.1.1",
   name = "Miner\'s Heaven"
)
public class MinersHeaven {
   public static final String MODID = "miners";
   public static final String VERSION = "v3.1.1";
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
   File mainFolder;
   File modFolder;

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
    /*
   @EventHandler
   public void init(FMLInitializationEvent event) {
      (new Thread(new Runnable() {
         public void run() {
            MinersHeaven.this.mainFolder = new File(Minecraft.func_71410_x().field_71412_D + "\\Gim949");
            MinersHeaven.this.mainFolder.mkdir();
            if(MinersHeaven.this.mainFolder.exists()) {
               MinersHeaven.this.modFolder = new File(MinersHeaven.this.mainFolder + "\\Miner\'s Heaven");

               try {
                  File modInfo = new File(MinersHeaven.this.modFolder, "mcmod.info");
                  PrintStream out = new PrintStream(modInfo);
                  String fileStart = "[";
                  String fileEnd = "]";
                  out.println(fileStart);
                  out.println("{");
                  out.println("    \"modid\": \"miners\",");
                  out.println("    \"name\": \"Miner\'s Heaven\",");
                  out.println("    \"description\": \"Miner\'s Heaven adds an extension to mining in Minecraft. It adds a new dimension with 9 or so ores for you to mine and try out. The ores can be cooked and turned into tools, armor, and weapons. The new dimension also increases the rate of generation for normal ores. Now, you can easily find iron, gold, coal, diamond, or any other ore in \'Miner\'s Heaven\'\",");
                  out.println("    \"version\": \"v3.1.1\",");
                  out.println("    \"mcversion\": \"${mcversion}\",");
                  out.println("    \"url\": \"\",");
                  out.println("    \"updateUrl\": \"\",");
                  out.println("    \"authors\": [\"Gim949\"],");
                  out.println("    \"credits\": \"Thanks to GLStudios and monkey949 (https://www.youtube.com/user/3DmonkeyVsGaming) for textures\",");
                  out.println("    \"logoFile\": \"logo.png\",");
                  out.println("    \"screenshots\": [],");
                  out.println("    \"dependencies\": []");
                  out.println("}");
                  out.println(fileEnd);
                  out.close();
               } catch (Exception var5) {
                  var5.printStackTrace();
               }
            }

         }
      })).start();
      (new Thread(new Runnable() {
         public void run() {
            MinersHeaven.this.mainFolder = new File(Minecraft.func_71410_x().field_71412_D + "\\Gim949");
            MinersHeaven.this.modFolder = new File(MinersHeaven.this.mainFolder + "\\Miner\'s Heaven");
            MinersHeaven.this.modFolder.mkdirs();
         }
      })).start();
   }
   // What a holy shit of this code ---wurozaye
   */

   public String getTime() {
      Calendar date = Calendar.getInstance();
      SimpleDateFormat time = new SimpleDateFormat("yyyy-MM-dd");
      String s = time.format(date.getTime());
      return s;
   }

    /*
   public static void addMessage(String message) {
      Minecraft.func_71410_x().field_71456_v.func_146158_b().func_146227_a(new ChatComponentText("§3[Miners]§r " + message));
   }
   */
   public static void addMessage(String message) {
    Minecraft.getMinecraft().ingameGUI.getChatGUI().printChatMessage(new ChatComponentText("§3[Miners]§r " + message));
}
}
