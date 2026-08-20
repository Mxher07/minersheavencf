package moe.hinakusoft.minerheaven.items;

import moe.hinakusoft.minerheaven.MinersBlock;
import moe.hinakusoft.minerheaven.MinersHeaven;
import moe.hinakusoft.minerheaven.MinersItem;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.Item.ToolMaterial;

public class Pickaxe extends ItemPickaxe {
   public Pickaxe(ToolMaterial p_i45347_1_, String name) {
      super(p_i45347_1_);
      this.func_77637_a(MinersHeaven.modTab);
      this.func_77655_b(name);
   }

   public boolean func_150897_b(Block p_150897_1_) {
      return p_150897_1_ == Blocks.field_150343_Z?this.field_77862_b.func_77996_d() == 3:(p_150897_1_ != MinersBlock.Opal && p_150897_1_ != MinersBlock.oreOpal?(p_150897_1_ != Blocks.field_150484_ah && p_150897_1_ != Blocks.field_150482_ag?(p_150897_1_ != Blocks.field_150412_bA && p_150897_1_ != Blocks.field_150475_bE?(p_150897_1_ != Blocks.field_150340_R && p_150897_1_ != Blocks.field_150352_o?(p_150897_1_ != Blocks.field_150339_S && p_150897_1_ != Blocks.field_150366_p?(p_150897_1_ != Blocks.field_150368_y && p_150897_1_ != Blocks.field_150369_x?(p_150897_1_ != Blocks.field_150450_ax && p_150897_1_ != Blocks.field_150439_ay?(p_150897_1_.func_149688_o() == Material.field_151576_e?true:(p_150897_1_.func_149688_o() == Material.field_151573_f?true:p_150897_1_.func_149688_o() == Material.field_151574_g)):this.field_77862_b.func_77996_d() >= 2):this.field_77862_b.func_77996_d() >= 2):this.field_77862_b.func_77996_d() >= 1):this.field_77862_b.func_77996_d() >= 1):this.field_77862_b.func_77996_d() >= 2):this.field_77862_b.func_77996_d() >= 2):this == MinersItem.Pplatinum);
   }

   @SideOnly(Side.CLIENT)
   public void func_94581_a(IIconRegister icon) {
      this.field_77791_bV = icon.func_94245_a("miners:" + this.func_77658_a().substring(5));
   }
}
