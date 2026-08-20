package moe.hinakusoft.minerheaven.blocks;

import moe.hinakusoft.minerheaven.MinersBlock;
import moe.hinakusoft.minerheaven.MinersHeaven;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;

public class Ore extends Block {
   public Ore(Material material) {
      super(material);
      this.setHardness(4.0F);
      this.setCreativeTab(MinersHeaven.modTab);
   }

   @SideOnly(Side.CLIENT)
   public void registerBlockIcons(IIconRegister icon) {
      if(this == MinersBlock.oreBauxite || this == MinersBlock.oreChromite || this == MinersBlock.oreLead || this == MinersBlock.oreSilver || this == MinersBlock.oreCopper || this == MinersBlock.oreTin || this == MinersBlock.orePlatinum || this == MinersBlock.oreFluorite || this == MinersBlock.oreAmethyst || this == MinersBlock.oreJade || this == MinersBlock.oreGypsum || this == MinersBlock.oreMystery) {
         this.blockIcon = icon.registerIcon("miners:" + this.getUnlocalizedName().substring(5));
      }
   }
}
