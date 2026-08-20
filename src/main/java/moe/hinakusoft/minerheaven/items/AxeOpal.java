package moe.hinakusoft.minerheaven.items;

import moe.hinakusoft.minerheaven.items.Axe;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item.ToolMaterial;
import net.minecraft.world.World;

public class AxeOpal extends Axe {
   public AxeOpal(ToolMaterial material, String name) {
      super(material, name);
   }

   @SideOnly(Side.CLIENT)
   public void registerIcons(IIconRegister icon) {
      super.registerIcons(icon);
   }

   public boolean hasEffect(ItemStack par1ItemStack, int pass) {
      return true;
   }

   public boolean onBlockDestroyed(ItemStack stack, World world, Block block, int x, int y, int z, EntityLivingBase breaker) {
      super.onBlockDestroyed(stack, world, block, x, y, z, breaker);
      if(block == Blocks.log || block == Blocks.log2) {
         int rndInt = world.rand.nextInt(100) + 1;
         if(rndInt <= 35) {
            block.dropBlockAsItem(world, x, y, z, 0, 0);
         }
      }

      return true;
   }
}
