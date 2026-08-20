package moe.hinakusoft.minerheaven.blocks;

import moe.hinakusoft.minerheaven.MinersBlock;
import moe.hinakusoft.minerheaven.MinersHeaven;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;

public class Storage extends Block {
   public Storage() {
      super(Material.field_151578_c);
      this.func_149647_a(MinersHeaven.modTab);
      this.func_149711_c(3.0F);
   }

   @SideOnly(Side.CLIENT)
   public void func_149651_a(IIconRegister icon) {
      if(this == MinersBlock.Bauxite || this == MinersBlock.Chromite || this == MinersBlock.Fluorite || this == MinersBlock.Lead || this == MinersBlock.Silver || this == MinersBlock.Platinum || this == MinersBlock.Amethyst || this == MinersBlock.Jade || this == MinersBlock.Bronze || this == MinersBlock.GypsumBlock || this == MinersBlock.Opal) {
         this.field_149761_L = icon.func_94245_a("miners:" + this.func_149739_a().substring(5));
      }

   }
}
