package moe.hinakusoft.minerheaven.utls;

import moe.hinakusoft.minerheaven.MinersBlock;
import moe.hinakusoft.minerheaven.MinersItem;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraftforge.oredict.OreDictionary;

/**
 * Central OreDictionary registration for every ore-related thing the mod adds:
 * ores, storage blocks, ingots and dusts. Called from the mod's init stage,
 * after all blocks and items have been registered.
 */
public class OreDictRegistry {

   public static void registerAll() {
      registerOres();
      registerBlocks();
      registerIngots();
      registerDusts();
   }

   private static void registerOres() {
      register("oreBauxite", MinersBlock.oreBauxite);
      register("oreChromite", MinersBlock.oreChromite);
      register("oreFluorite", MinersBlock.oreFluorite);
      register("oreLead", MinersBlock.oreLead);
      register("oreSilver", MinersBlock.oreSilver);
      register("oreCopper", MinersBlock.oreCopper);
      register("oreTin", MinersBlock.oreTin);
      register("orePlatinum", MinersBlock.orePlatinum);
      register("oreAmethyst", MinersBlock.oreAmethyst);
      register("oreJade", MinersBlock.oreJade);
      register("oreOpal", MinersBlock.oreOpal);
      register("oreMystery", MinersBlock.oreMystery);
      register("oreGypsum", MinersBlock.oreGypsum);
   }

   private static void registerBlocks() {
      register("blockBauxite", MinersBlock.Bauxite);
      register("blockChromite", MinersBlock.Chromite);
      register("blockFluorite", MinersBlock.Fluorite);
      register("blockLead", MinersBlock.Lead);
      register("blockSilver", MinersBlock.Silver);
      register("blockBronze", MinersBlock.Bronze);
      register("blockPlatinum", MinersBlock.Platinum);
      register("blockAmethyst", MinersBlock.Amethyst);
      register("blockJade", MinersBlock.Jade);
      register("blockGypsum", MinersBlock.GypsumBlock);
      register("blockOpal", MinersBlock.Opal);
   }

   private static void registerIngots() {
      register("ingotBauxite", MinersItem.bauxite);
      register("ingotChromite", MinersItem.chromite);
      register("ingotFluorite", MinersItem.fluorite);
      register("ingotLead", MinersItem.lead);
      register("ingotSilver", MinersItem.Isilver);
      register("ingotBronze", MinersItem.bronze);
      register("ingotPlatinum", MinersItem.platinum);
      register("ingotGypsum", MinersItem.gypsum);
      register("ingotAmethyst", MinersItem.amethyst);
      register("ingotJade", MinersItem.jade);
      register("gemOpal", MinersItem.opal);
   }

   private static void registerDusts() {
      register("dustCopper", MinersItem.copperdust);
      register("dustTin", MinersItem.tindust);
      register("dustBronze", MinersItem.bronzedust);
   }

   private static void register(String name, Block block) {
      if(block != null) {
         OreDictionary.registerOre(name, block);
      }
   }

   private static void register(String name, Item item) {
      if(item != null) {
         OreDictionary.registerOre(name, item);
      }
   }
}
