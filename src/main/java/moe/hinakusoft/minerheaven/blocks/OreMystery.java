package moe.hinakusoft.minerheaven.blocks;

import moe.hinakusoft.minerheaven.MinersItem;
import moe.hinakusoft.minerheaven.blocks.Ore;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;


public class OreMystery extends Ore {
/*
   public OreMystery() {
      super(Material.field_151576_e);
   }

   public int func_149745_a(Random p_149745_1_) {
      return (new Random()).nextInt(3) + 1;
   }

   public Item func_149650_a(int p_149650_1_, Random p_149650_2_, int p_149650_3_) {
      Item[] drops = new Item[]{Item.func_150898_a(Blocks.field_150347_e), Items.field_151044_h, Items.field_151042_j, Items.field_151043_k, Items.field_151137_ax, (new ItemStack(Item.func_150899_d(351), 1, 4)).func_77973_b(), Items.field_151045_i, MinersItem.bauxite, MinersItem.chromite, MinersItem.fluorite, MinersItem.lead, MinersItem.bronze, MinersItem.Isilver, MinersItem.platinum, MinersItem.gypsum, MinersItem.jade, MinersItem.amethyst, MinersItem.opal};
      return drops[(new Random()).nextInt(drops.length - 1) + 0];
   }
   
   */
   
   public class OreMystery extends Ore {
   public OreMystery() {
      super(Material.rock);
   }

   public int quantityDropped(Random p_149745_1_) {
      return (new Random()).nextInt(3) + 1;
   }

public Item getItemDropped(int meta, Random random, int fortune) {
   Item[] drops = new Item[]{Item.getItemFromBlock(Blocks.dirt), Items.iron_ingot, Items.gold_ingot, Items.diamond, Items.emerald, (new ItemStack(Item.getItemById(351), 1, 4)).getItem(), Items.redstone, MinersItem.bauxite, MinersItem.chromite, MinersItem.fluorite, MinersItem.lead, MinersItem.bronze, MinersItem.Isilver, MinersItem.platinum, MinersItem.gypsum, MinersItem.jade, MinersItem.amethyst, MinersItem.opal};
   return drops[(new Random()).nextInt(drops.length - 1) + 0];
}
}

}
