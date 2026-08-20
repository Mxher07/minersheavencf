package moe.hinakusoft.minerheaven;

import cpw.mods.fml.common.IWorldGenerator;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.feature.WorldGenMinable;

public class BlockGenerator implements IWorldGenerator {

   private static class OreVein {
      final Block block;
      final int attempts;
      final int veinSize;
      final int maxY;

      OreVein(Block block, int attempts, int veinSize, int maxY) {
         this.block = block;
         this.attempts = attempts;
         this.veinSize = veinSize;
         this.maxY = maxY;
      }
   }

   /** Ores generated identically in both dimension variants. */
   private static final OreVein[] COMMON_ORES = {
      new OreVein(Blocks.iron_ore, 3, 8, 79),
      new OreVein(Blocks.gold_ore, 3, 6, 79),
      new OreVein(Blocks.coal_ore, 5, 10, 79),
      new OreVein(Blocks.diamond_ore, 3, 4, 79),
      new OreVein(Blocks.redstone_ore, 3, 4, 79),
      new OreVein(Blocks.lapis_ore, 2, 4, 79),
      new OreVein(Blocks.emerald_ore, 1, 4, 14),
      new OreVein(MinersBlock.oreBauxite, 5, 8, 79),
      new OreVein(MinersBlock.oreChromite, 3, 6, 79),
      new OreVein(MinersBlock.oreFluorite, 2, 3, 30),
      new OreVein(MinersBlock.oreLead, 5, 8, 79),
      new OreVein(MinersBlock.oreSilver, 3, 6, 79),
      new OreVein(MinersBlock.oreCopper, 5, 6, 79),
      new OreVein(MinersBlock.oreTin, 5, 6, 79)
   };

   /** Ores generated after the platinum pass in both dimension variants. */
   private static final OreVein[] RARE_ORES = {
      new OreVein(MinersBlock.oreMystery, 3, 9, 79),
      new OreVein(MinersBlock.oreAmethyst, 3, 5, 79),
      new OreVein(MinersBlock.oreJade, 3, 6, 79)
   };

   public void generate(Random random, int chunkX, int chunkZ, World world, IChunkProvider chunkGenerator, IChunkProvider chunkProvider) {
      int dimensionId = world.provider.dimensionId;
      if(dimensionId == 10) {
         this.generateOres(world, random, chunkX * 16, chunkZ * 16, true);
      }

      if(dimensionId == 11) {
         this.generateOres(world, random, chunkX * 16, chunkZ * 16, false);
      }
   }

   /**
    * Generates all ores for one chunk. The only difference between the two
    * dimension variants is that the old one does not spawn opal; opal veins
    * share their coordinates with the platinum veins.
    */
   private void generateOres(World world, Random random, int chunkX, int chunkZ, boolean includeOpal) {
      this.generateVeins(world, random, chunkX, chunkZ, COMMON_ORES);

      for(int i = 0; i < 2; ++i) {
         int x = chunkX + random.nextInt(16);
         int y = random.nextInt(79);
         int z = chunkZ + random.nextInt(16);
         (new WorldGenMinable(MinersBlock.orePlatinum, 5)).generate(world, random, x, y, z);
         if(includeOpal) {
            (new WorldGenMinable(MinersBlock.oreOpal, 5)).generate(world, random, x, y, z);
         }
      }

      this.generateVeins(world, random, chunkX, chunkZ, RARE_ORES);
   }

   private void generateVeins(World world, Random random, int chunkX, int chunkZ, OreVein[] veins) {
      for(int v = 0; v < veins.length; ++v) {
         OreVein vein = veins[v];
         for(int i = 0; i < vein.attempts; ++i) {
            int x = chunkX + random.nextInt(16);
            int y = random.nextInt(vein.maxY);
            int z = chunkZ + random.nextInt(16);
            (new WorldGenMinable(vein.block, vein.veinSize)).generate(world, random, x, y, z);
         }
      }
   }
}
