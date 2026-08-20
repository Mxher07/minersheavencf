package moe.hinakusoft.minerheaven.utls;

import cpw.mods.fml.common.registry.GameRegistry;
import java.io.File;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.block.Block;

public class LangRegistry {
   private static ArrayList<String> blocknames = new ArrayList();
/*
   public static void registerBlock(Block block, String name) {
      GameRegistry.registerBlock(block, block.func_149739_a());
      blocknames.add(block.func_149739_a() + "=" + name);
   }
*/
    public static void registerBlock(Block block, String name) {
   GameRegistry.registerBlock(block, block.getUnlocalizedName());
   blocknames.add(block.getUnlocalizedName() + "=" + name);
}

   public static class ThreadCreateLang extends Thread {
      public ThreadCreateLang(File file) {
         if(!file.exists()) {
            file.mkdir();
         }

         File langFile = new File(file, "tempLang.txt");
         PrintStream out = null;

         try {
            out = new PrintStream(langFile);
            Iterator i$ = LangRegistry.blocknames.iterator();

            while(i$.hasNext()) {
               String e = (String)i$.next();
               out.println(e);
            }

            out.close();
         } catch (Exception var7) {
            var7.printStackTrace();
         }

      }
   }
}
