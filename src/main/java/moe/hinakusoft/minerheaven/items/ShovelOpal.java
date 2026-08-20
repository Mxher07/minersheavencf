package moe.hinakusoft.minerheaven.items;

import moe.hinakusoft.minerheaven.items.Shovel;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item.ToolMaterial;

public class ShovelOpal extends Shovel {
   public ShovelOpal(ToolMaterial p_i45353_1_, String name) {
      super(p_i45353_1_, name);
   }

   @SideOnly(Side.CLIENT)
   public void registerIcons(IIconRegister icon) {
      super.registerIcons(icon);
   }

   public boolean hasEffect(ItemStack par1ItemStack, int pass) {
      return true;
   }

   public float getDigSpeed(ItemStack stack, Block block, int meta) {
      return 15.0F;
   }
}
