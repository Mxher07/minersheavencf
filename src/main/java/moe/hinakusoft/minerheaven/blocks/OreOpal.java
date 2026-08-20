package moe.hinakusoft.minerheaven.blocks;

import moe.hinakusoft.minerheaven.MinersItem;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.item.Item;
import net.minecraft.util.IIcon;
import net.minecraft.world.World;

public class OreOpal extends Ore {
   @SideOnly(Side.CLIENT)
   public IIcon iconSpin;

   public OreOpal() {
      super(Material.rock);
      this.setHarvestLevel("PickPlatinum", 3);
   }

   @SideOnly(Side.CLIENT)
   public void registerBlockIcons(IIconRegister icon) {
      this.iconSpin = icon.registerIcon("miners:oreOpal");
   }

   @SideOnly(Side.CLIENT)
   public IIcon getIcon(int side, int meta) {
      return this.iconSpin;
   }

   public Item getItemDropped(int meta, Random random, int fortune) {
      return MinersItem.opal;
   }

   public int quantityDropped(Random random) {
      return random.nextInt(3) + 1;
   }

   @SideOnly(Side.CLIENT)
   public void randomDisplayTick(World world, int x, int y, int z, Random random) {
      double px = (double)((float)x + random.nextFloat());
      double py = (double)((float)y + random.nextFloat());
      double pz = (double)((float)z + random.nextFloat());
      int dirX = random.nextInt(2) * 2 - 1;
      int dirZ = random.nextInt(2) * 2 - 1;
      px = (double)x + 0.5D + 0.25D * (double)dirX;
      pz = (double)z + 0.5D + 0.25D * (double)dirZ;
      double vx = (double)(random.nextFloat() * (float)dirX) / 6.0D;
      double vy = ((double)random.nextFloat() - 0.5D) * 0.125D * 4.0D;
      double vz = (double)(random.nextFloat() * (float)dirZ) / 6.0D;
      world.spawnParticle("fireworksSpark", px, py, pz, vx, vy, vz);
   }
}
