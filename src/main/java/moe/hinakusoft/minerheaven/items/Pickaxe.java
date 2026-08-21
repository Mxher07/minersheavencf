package moe.hinakusoft.minerheaven.items;

import moe.hinakusoft.minerheaven.MinersBlock;
import moe.hinakusoft.minerheaven.MinersHeaven;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.Item.ToolMaterial;

public class Pickaxe extends ItemPickaxe {
   public Pickaxe(ToolMaterial material, String name) {
      super(material);
      this.setCreativeTab(MinersHeaven.modTab);
      this.setUnlocalizedName(name);
   }

   public boolean func_150897_b(Block block) {
      // Platinum-tier or better picks can harvest opal.
      if(block == MinersBlock.Opal || block == MinersBlock.oreOpal) {
         return this.toolMaterial.getHarvestLevel() >= moe.hinakusoft.minerheaven.ToolMaterial.PLATINUM.getHarvestLevel();
      }
      if(block == Blocks.obsidian) {
         return this.toolMaterial.getHarvestLevel() == 3;
      }
      if(block == Blocks.diamond_block || block == Blocks.diamond_ore
            || block == Blocks.emerald_ore || block == Blocks.emerald_block
            || block == Blocks.lapis_block || block == Blocks.lapis_ore
            || block == Blocks.redstone_ore || block == Blocks.lit_redstone_ore) {
         return this.toolMaterial.getHarvestLevel() >= 2;
      }
      if(block == Blocks.gold_block || block == Blocks.gold_ore
            || block == Blocks.iron_block || block == Blocks.iron_ore) {
         return this.toolMaterial.getHarvestLevel() >= 1;
      }
      Material material = block.getMaterial();
      return material == Material.rock || material == Material.iron || material == Material.anvil;
   }

   @SideOnly(Side.CLIENT)
   public void registerIcons(IIconRegister icon) {
      this.itemIcon = icon.registerIcon("miners:" + this.getUnlocalizedName().substring(5));
   }
}
