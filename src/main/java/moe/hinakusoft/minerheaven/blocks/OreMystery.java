package moe.hinakusoft.minerheaven.blocks;

import moe.hinakusoft.minerheaven.MinersItem;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class OreMystery extends Ore {
   private static final Item[] DROPS = new Item[]{
         Item.getItemFromBlock(Blocks.dirt),
         Items.iron_ingot,
         Items.gold_ingot,
         Items.diamond,
         Items.emerald,
         (new ItemStack(Item.getItemById(351), 1, 4)).getItem(),
         Items.redstone,
         MinersItem.bauxite,
         MinersItem.chromite,
         MinersItem.fluorite,
         MinersItem.lead,
         MinersItem.bronze,
         MinersItem.Isilver,
         MinersItem.platinum,
         MinersItem.gypsum,
         MinersItem.jade,
         MinersItem.amethyst,
         MinersItem.opal
   };

   public OreMystery() {
      super(Material.rock);
   }

   public int quantityDropped(Random random) {
      return random.nextInt(3) + 1;
   }

   public Item getItemDropped(int meta, Random random, int fortune) {
      return DROPS[random.nextInt(DROPS.length)];
   }
}
