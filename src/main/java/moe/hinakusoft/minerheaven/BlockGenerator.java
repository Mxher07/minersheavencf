package moe.hinakusoft.minerheaven;

import moe.hinakusoft.minerheaven.MinersBlock;
import cpw.mods.fml.common.IWorldGenerator;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.feature.WorldGenMinable;

public class BlockGenerator implements IWorldGenerator {
/*
   public void generate(Random random, int chunkX, int chunkZ, World world, IChunkProvider chunkGenerator, IChunkProvider chunkProvider) {
      if(world.field_73011_w.field_76574_g == 10) {
         this.generateHeaven(world, random, chunkX * 16, chunkZ * 16);
      }

      if(world.field_73011_w.field_76574_g == 11) {
         this.generateOldHeaven(world, random, chunkX * 16, chunkZ * 16);
      }

   }
*/
    public void generate(Random random, int chunkX, int chunkZ, World world, IChunkProvider chunkGenerator, IChunkProvider chunkProvider) {
    if(world.provider.dimensionId == 10) {
        this.generateHeaven(world, random, chunkX * 16, chunkZ * 16);
    }
    
    if(world.provider.dimensionId == 11) {
        this.generateOldHeaven(world, random, chunkX * 16, chunkZ * 16);
    }
}
    /*
   private void generateHeaven(World world, Random random, int chunkX, int chunkZ) {
      int i;
      int xCoord;
      int yCoord;
      int zCoord;
      for(i = 0; i < 3; ++i) {
         xCoord = chunkX + random.nextInt(16);
         yCoord = random.nextInt(79);
         zCoord = chunkZ + random.nextInt(16);
         (new WorldGenMinable(Blocks.field_150366_p, 8)).func_76484_a(world, random, xCoord, yCoord, zCoord);
      }

      for(i = 0; i < 3; ++i) {
         xCoord = chunkX + random.nextInt(16);
         yCoord = random.nextInt(79);
         zCoord = chunkZ + random.nextInt(16);
         (new WorldGenMinable(Blocks.field_150352_o, 6)).func_76484_a(world, random, xCoord, yCoord, zCoord);
      }

      for(i = 0; i < 5; ++i) {
         xCoord = chunkX + random.nextInt(16);
         yCoord = random.nextInt(79);
         zCoord = chunkZ + random.nextInt(16);
         (new WorldGenMinable(Blocks.field_150365_q, 10)).func_76484_a(world, random, xCoord, yCoord, zCoord);
      }

      for(i = 0; i < 3; ++i) {
         xCoord = chunkX + random.nextInt(16);
         yCoord = random.nextInt(79);
         zCoord = chunkZ + random.nextInt(16);
         (new WorldGenMinable(Blocks.field_150450_ax, 4)).func_76484_a(world, random, xCoord, yCoord, zCoord);
      }

      for(i = 0; i < 3; ++i) {
         xCoord = chunkX + random.nextInt(16);
         yCoord = random.nextInt(79);
         zCoord = chunkZ + random.nextInt(16);
         (new WorldGenMinable(Blocks.field_150369_x, 4)).func_76484_a(world, random, xCoord, yCoord, zCoord);
      }

      for(i = 0; i < 2; ++i) {
         xCoord = chunkX + random.nextInt(16);
         yCoord = random.nextInt(79);
         zCoord = chunkZ + random.nextInt(16);
         (new WorldGenMinable(Blocks.field_150482_ag, 4)).func_76484_a(world, random, xCoord, yCoord, zCoord);
      }

      for(i = 0; i < 1; ++i) {
         xCoord = chunkX + random.nextInt(16);
         yCoord = random.nextInt(14);
         zCoord = chunkZ + random.nextInt(16);
         (new WorldGenMinable(Blocks.field_150412_bA, 4)).func_76484_a(world, random, xCoord, yCoord, zCoord);
      }

      for(i = 0; i < 5; ++i) {
         xCoord = chunkX + random.nextInt(16);
         yCoord = random.nextInt(79);
         zCoord = chunkZ + random.nextInt(16);
         (new WorldGenMinable(MinersBlock.oreBauxite, 8)).func_76484_a(world, random, xCoord, yCoord, zCoord);
      }

      for(i = 0; i < 3; ++i) {
         xCoord = chunkX + random.nextInt(16);
         yCoord = random.nextInt(79);
         zCoord = chunkZ + random.nextInt(16);
         (new WorldGenMinable(MinersBlock.oreChromite, 6)).func_76484_a(world, random, xCoord, yCoord, zCoord);
      }

      for(i = 0; i < 2; ++i) {
         xCoord = chunkX + random.nextInt(16);
         yCoord = random.nextInt(30);
         zCoord = chunkZ + random.nextInt(16);
         (new WorldGenMinable(MinersBlock.oreFluorite, 3)).func_76484_a(world, random, xCoord, yCoord, zCoord);
      }

      for(i = 0; i < 5; ++i) {
         xCoord = chunkX + random.nextInt(16);
         yCoord = random.nextInt(79);
         zCoord = chunkZ + random.nextInt(16);
         (new WorldGenMinable(MinersBlock.oreLead, 8)).func_76484_a(world, random, xCoord, yCoord, zCoord);
      }

      for(i = 0; i < 3; ++i) {
         xCoord = chunkX + random.nextInt(16);
         yCoord = random.nextInt(79);
         zCoord = chunkZ + random.nextInt(16);
         (new WorldGenMinable(MinersBlock.oreSilver, 6)).func_76484_a(world, random, xCoord, yCoord, zCoord);
      }

      for(i = 0; i < 5; ++i) {
         xCoord = chunkX + random.nextInt(16);
         yCoord = random.nextInt(79);
         zCoord = chunkZ + random.nextInt(16);
         (new WorldGenMinable(MinersBlock.oreCopper, 6)).func_76484_a(world, random, xCoord, yCoord, zCoord);
      }

      for(i = 0; i < 5; ++i) {
         xCoord = chunkX + random.nextInt(16);
         yCoord = random.nextInt(79);
         zCoord = chunkZ + random.nextInt(16);
         (new WorldGenMinable(MinersBlock.oreTin, 6)).func_76484_a(world, random, xCoord, yCoord, zCoord);
      }

      for(i = 0; i < 2; ++i) {
         xCoord = chunkX + random.nextInt(16);
         yCoord = random.nextInt(79);
         zCoord = chunkZ + random.nextInt(16);
         (new WorldGenMinable(MinersBlock.orePlatinum, 5)).func_76484_a(world, random, xCoord, yCoord, zCoord);
         (new WorldGenMinable(MinersBlock.oreOpal, 5)).func_76484_a(world, random, xCoord, yCoord, zCoord);
      }

      for(i = 0; i < 3; ++i) {
         xCoord = chunkX + random.nextInt(16);
         yCoord = random.nextInt(79);
         zCoord = chunkZ + random.nextInt(16);
         (new WorldGenMinable(MinersBlock.oreMystery, 9)).func_76484_a(world, random, xCoord, yCoord, zCoord);
      }

      for(i = 0; i < 3; ++i) {
         xCoord = chunkX + random.nextInt(16);
         yCoord = random.nextInt(79);
         zCoord = chunkZ + random.nextInt(16);
         (new WorldGenMinable(MinersBlock.oreAmethyst, 5)).func_76484_a(world, random, xCoord, yCoord, zCoord);
      }

      for(i = 0; i < 3; ++i) {
         xCoord = chunkX + random.nextInt(16);
         yCoord = random.nextInt(79);
         zCoord = chunkZ + random.nextInt(16);
         (new WorldGenMinable(MinersBlock.oreJade, 6)).func_76484_a(world, random, xCoord, yCoord, zCoord);
      }
      

   } */
   
   private void generateHeaven(World world, Random random, int chunkX, int chunkZ) {
    int i, xCoord, yCoord, zCoord;
    
    for(i = 0; i < 3; ++i) {
        xCoord = chunkX + random.nextInt(16);
        yCoord = random.nextInt(79);
        zCoord = chunkZ + random.nextInt(16);
        (new WorldGenMinable(Blocks.iron_ore, 8)).generate(world, random, xCoord, yCoord, zCoord);
    }
    
    for(i = 0; i < 3; ++i) {
        xCoord = chunkX + random.nextInt(16);
        yCoord = random.nextInt(79);
        zCoord = chunkZ + random.nextInt(16);
        (new WorldGenMinable(Blocks.gold_ore, 6)).generate(world, random, xCoord, yCoord, zCoord);
    }
    
    for(i = 0; i < 5; ++i) {
        xCoord = chunkX + random.nextInt(16);
        yCoord = random.nextInt(79);
        zCoord = chunkZ + random.nextInt(16);
        (new WorldGenMinable(Blocks.coal_ore, 10)).generate(world, random, xCoord, yCoord, zCoord);
    }
    
    for(i = 0; i < 3; ++i) {
        xCoord = chunkX + random.nextInt(16);
        yCoord = random.nextInt(79);
        zCoord = chunkZ + random.nextInt(16);
        (new WorldGenMinable(Blocks.diamond_ore, 4)).generate(world, random, xCoord, yCoord, zCoord);
    }
    
    for(i = 0; i < 3; ++i) {
        xCoord = chunkX + random.nextInt(16);
        yCoord = random.nextInt(79);
        zCoord = chunkZ + random.nextInt(16);
        (new WorldGenMinable(Blocks.redstone_ore, 4)).generate(world, random, xCoord, yCoord, zCoord);
    }
    
    for(i = 0; i < 2; ++i) {
        xCoord = chunkX + random.nextInt(16);
        yCoord = random.nextInt(79);
        zCoord = chunkZ + random.nextInt(16);
        (new WorldGenMinable(Blocks.lapis_ore, 4)).generate(world, random, xCoord, yCoord, zCoord);
    }
    
    for(i = 0; i < 1; ++i) {
        xCoord = chunkX + random.nextInt(16);
        yCoord = random.nextInt(14);
        zCoord = chunkZ + random.nextInt(16);
        (new WorldGenMinable(Blocks.emerald_ore, 4)).generate(world, random, xCoord, yCoord, zCoord);
    }
    
    for(i = 0; i < 5; ++i) {
        xCoord = chunkX + random.nextInt(16);
        yCoord = random.nextInt(79);
        zCoord = chunkZ + random.nextInt(16);
        (new WorldGenMinable(MinersBlock.oreBauxite, 8)).generate(world, random, xCoord, yCoord, zCoord);
    }
    
    for(i = 0; i < 3; ++i) {
        xCoord = chunkX + random.nextInt(16);
        yCoord = random.nextInt(79);
        zCoord = chunkZ + random.nextInt(16);
        (new WorldGenMinable(MinersBlock.oreChromite, 6)).generate(world, random, xCoord, yCoord, zCoord);
    }
    
    for(i = 0; i < 2; ++i) {
        xCoord = chunkX + random.nextInt(16);
        yCoord = random.nextInt(30);
        zCoord = chunkZ + random.nextInt(16);
        (new WorldGenMinable(MinersBlock.oreFluorite, 3)).generate(world, random, xCoord, yCoord, zCoord);
    }
    
    for(i = 0; i < 5; ++i) {
        xCoord = chunkX + random.nextInt(16);
        yCoord = random.nextInt(79);
        zCoord = chunkZ + random.nextInt(16);
        (new WorldGenMinable(MinersBlock.oreLead, 8)).generate(world, random, xCoord, yCoord, zCoord);
    }
    
    for(i = 0; i < 3; ++i) {
        xCoord = chunkX + random.nextInt(16);
        yCoord = random.nextInt(79);
        zCoord = chunkZ + random.nextInt(16);
        (new WorldGenMinable(MinersBlock.oreSilver, 6)).generate(world, random, xCoord, yCoord, zCoord);
    }
    
    for(i = 0; i < 5; ++i) {
        xCoord = chunkX + random.nextInt(16);
        yCoord = random.nextInt(79);
        zCoord = chunkZ + random.nextInt(16);
        (new WorldGenMinable(MinersBlock.oreCopper, 6)).generate(world, random, xCoord, yCoord, zCoord);
    }
    
    for(i = 0; i < 5; ++i) {
        xCoord = chunkX + random.nextInt(16);
        yCoord = random.nextInt(79);
        zCoord = chunkZ + random.nextInt(16);
        (new WorldGenMinable(MinersBlock.oreTin, 6)).generate(world, random, xCoord, yCoord, zCoord);
    }
    
    for(i = 0; i < 2; ++i) {
        xCoord = chunkX + random.nextInt(16);
        yCoord = random.nextInt(79);
        zCoord = chunkZ + random.nextInt(16);
        (new WorldGenMinable(MinersBlock.orePlatinum, 5)).generate(world, random, xCoord, yCoord, zCoord);
        (new WorldGenMinable(MinersBlock.oreOpal, 5)).generate(world, random, xCoord, yCoord, zCoord);
    }
    
    for(i = 0; i < 3; ++i) {
        xCoord = chunkX + random.nextInt(16);
        yCoord = random.nextInt(79);
        zCoord = chunkZ + random.nextInt(16);
        (new WorldGenMinable(MinersBlock.oreMystery, 9)).generate(world, random, xCoord, yCoord, zCoord);
    }
    
    for(i = 0; i < 3; ++i) {
        xCoord = chunkX + random.nextInt(16);
        yCoord = random.nextInt(79);
        zCoord = chunkZ + random.nextInt(16);
        (new WorldGenMinable(MinersBlock.oreAmethyst, 5)).generate(world, random, xCoord, yCoord, zCoord);
    }
    
    for(i = 0; i < 3; ++i) {
        xCoord = chunkX + random.nextInt(16);
        yCoord = random.nextInt(79);
        zCoord = chunkZ + random.nextInt(16);
        (new WorldGenMinable(MinersBlock.oreJade, 6)).generate(world, random, xCoord, yCoord, zCoord);
    }
}
    /*
   private void generateOldHeaven(World world, Random random, int chunkX, int chunkZ) {
      int i;
      int xCoord;
      int yCoord;
      int zCoord;
      for(i = 0; i < 3; ++i) {
         xCoord = chunkX + random.nextInt(16);
         yCoord = random.nextInt(79);
         zCoord = chunkZ + random.nextInt(16);
         (new WorldGenMinable(Blocks.field_150366_p, 8)).func_76484_a(world, random, xCoord, yCoord, zCoord);
      }

      for(i = 0; i < 3; ++i) {
         xCoord = chunkX + random.nextInt(16);
         yCoord = random.nextInt(79);
         zCoord = chunkZ + random.nextInt(16);
         (new WorldGenMinable(Blocks.field_150352_o, 6)).func_76484_a(world, random, xCoord, yCoord, zCoord);
      }

      for(i = 0; i < 5; ++i) {
         xCoord = chunkX + random.nextInt(16);
         yCoord = random.nextInt(79);
         zCoord = chunkZ + random.nextInt(16);
         (new WorldGenMinable(Blocks.field_150365_q, 10)).func_76484_a(world, random, xCoord, yCoord, zCoord);
      }

      for(i = 0; i < 3; ++i) {
         xCoord = chunkX + random.nextInt(16);
         yCoord = random.nextInt(79);
         zCoord = chunkZ + random.nextInt(16);
         (new WorldGenMinable(Blocks.field_150450_ax, 4)).func_76484_a(world, random, xCoord, yCoord, zCoord);
      }

      for(i = 0; i < 3; ++i) {
         xCoord = chunkX + random.nextInt(16);
         yCoord = random.nextInt(79);
         zCoord = chunkZ + random.nextInt(16);
         (new WorldGenMinable(Blocks.field_150369_x, 4)).func_76484_a(world, random, xCoord, yCoord, zCoord);
      }

      for(i = 0; i < 2; ++i) {
         xCoord = chunkX + random.nextInt(16);
         yCoord = random.nextInt(79);
         zCoord = chunkZ + random.nextInt(16);
         (new WorldGenMinable(Blocks.field_150482_ag, 4)).func_76484_a(world, random, xCoord, yCoord, zCoord);
      }

      for(i = 0; i < 1; ++i) {
         xCoord = chunkX + random.nextInt(16);
         yCoord = random.nextInt(14);
         zCoord = chunkZ + random.nextInt(16);
         (new WorldGenMinable(Blocks.field_150412_bA, 4)).func_76484_a(world, random, xCoord, yCoord, zCoord);
      }

      for(i = 0; i < 5; ++i) {
         xCoord = chunkX + random.nextInt(16);
         yCoord = random.nextInt(79);
         zCoord = chunkZ + random.nextInt(16);
         (new WorldGenMinable(MinersBlock.oreBauxite, 8)).func_76484_a(world, random, xCoord, yCoord, zCoord);
      }

      for(i = 0; i < 3; ++i) {
         xCoord = chunkX + random.nextInt(16);
         yCoord = random.nextInt(79);
         zCoord = chunkZ + random.nextInt(16);
         (new WorldGenMinable(MinersBlock.oreChromite, 6)).func_76484_a(world, random, xCoord, yCoord, zCoord);
      }

      for(i = 0; i < 2; ++i) {
         xCoord = chunkX + random.nextInt(16);
         yCoord = random.nextInt(30);
         zCoord = chunkZ + random.nextInt(16);
         (new WorldGenMinable(MinersBlock.oreFluorite, 3)).func_76484_a(world, random, xCoord, yCoord, zCoord);
      }

      for(i = 0; i < 5; ++i) {
         xCoord = chunkX + random.nextInt(16);
         yCoord = random.nextInt(79);
         zCoord = chunkZ + random.nextInt(16);
         (new WorldGenMinable(MinersBlock.oreLead, 8)).func_76484_a(world, random, xCoord, yCoord, zCoord);
      }

      for(i = 0; i < 3; ++i) {
         xCoord = chunkX + random.nextInt(16);
         yCoord = random.nextInt(79);
         zCoord = chunkZ + random.nextInt(16);
         (new WorldGenMinable(MinersBlock.oreSilver, 6)).func_76484_a(world, random, xCoord, yCoord, zCoord);
      }

      for(i = 0; i < 5; ++i) {
         xCoord = chunkX + random.nextInt(16);
         yCoord = random.nextInt(79);
         zCoord = chunkZ + random.nextInt(16);
         (new WorldGenMinable(MinersBlock.oreCopper, 6)).func_76484_a(world, random, xCoord, yCoord, zCoord);
      }

      for(i = 0; i < 5; ++i) {
         xCoord = chunkX + random.nextInt(16);
         yCoord = random.nextInt(79);
         zCoord = chunkZ + random.nextInt(16);
         (new WorldGenMinable(MinersBlock.oreTin, 6)).func_76484_a(world, random, xCoord, yCoord, zCoord);
      }

      for(i = 0; i < 2; ++i) {
         xCoord = chunkX + random.nextInt(16);
         yCoord = random.nextInt(79);
         zCoord = chunkZ + random.nextInt(16);
         (new WorldGenMinable(MinersBlock.orePlatinum, 5)).func_76484_a(world, random, xCoord, yCoord, zCoord);
      }

      for(i = 0; i < 3; ++i) {
         xCoord = chunkX + random.nextInt(16);
         yCoord = random.nextInt(79);
         zCoord = chunkZ + random.nextInt(16);
         (new WorldGenMinable(MinersBlock.oreMystery, 9)).func_76484_a(world, random, xCoord, yCoord, zCoord);
      }

      for(i = 0; i < 3; ++i) {
         xCoord = chunkX + random.nextInt(16);
         yCoord = random.nextInt(79);
         zCoord = chunkZ + random.nextInt(16);
         (new WorldGenMinable(MinersBlock.oreAmethyst, 5)).func_76484_a(world, random, xCoord, yCoord, zCoord);
      }

      for(i = 0; i < 3; ++i) {
         xCoord = chunkX + random.nextInt(16);
         yCoord = random.nextInt(79);
         zCoord = chunkZ + random.nextInt(16);
         (new WorldGenMinable(MinersBlock.oreJade, 6)).func_76484_a(world, random, xCoord, yCoord, zCoord);
      }

   }
   */
   
   private void generateOldHeaven(World world, Random random, int chunkX, int chunkZ) {
    int i, xCoord, yCoord, zCoord;
    
    for(i = 0; i < 3; ++i) {
        xCoord = chunkX + random.nextInt(16);
        yCoord = random.nextInt(79);
        zCoord = chunkZ + random.nextInt(16);
        (new WorldGenMinable(Blocks.iron_ore, 8)).generate(world, random, xCoord, yCoord, zCoord);
    }
    
    for(i = 0; i < 3; ++i) {
        xCoord = chunkX + random.nextInt(16);
        yCoord = random.nextInt(79);
        zCoord = chunkZ + random.nextInt(16);
        (new WorldGenMinable(Blocks.gold_ore, 6)).generate(world, random, xCoord, yCoord, zCoord);
    }
    
    for(i = 0; i < 5; ++i) {
        xCoord = chunkX + random.nextInt(16);
        yCoord = random.nextInt(79);
        zCoord = chunkZ + random.nextInt(16);
        (new WorldGenMinable(Blocks.coal_ore, 10)).generate(world, random, xCoord, yCoord, zCoord);
    }
    
    for(i = 0; i < 3; ++i) {
        xCoord = chunkX + random.nextInt(16);
        yCoord = random.nextInt(79);
        zCoord = chunkZ + random.nextInt(16);
        (new WorldGenMinable(Blocks.diamond_ore, 4)).generate(world, random, xCoord, yCoord, zCoord);
    }
    
    for(i = 0; i < 3; ++i) {
        xCoord = chunkX + random.nextInt(16);
        yCoord = random.nextInt(79);
        zCoord = chunkZ + random.nextInt(16);
        (new WorldGenMinable(Blocks.redstone_ore, 4)).generate(world, random, xCoord, yCoord, zCoord);
    }
    
    for(i = 0; i < 2; ++i) {
        xCoord = chunkX + random.nextInt(16);
        yCoord = random.nextInt(79);
        zCoord = chunkZ + random.nextInt(16);
        (new WorldGenMinable(Blocks.lapis_ore, 4)).generate(world, random, xCoord, yCoord, zCoord);
    }
    
    for(i = 0; i < 1; ++i) {
        xCoord = chunkX + random.nextInt(16);
        yCoord = random.nextInt(14);
        zCoord = chunkZ + random.nextInt(16);
        (new WorldGenMinable(Blocks.emerald_ore, 4)).generate(world, random, xCoord, yCoord, zCoord);
    }
    
    for(i = 0; i < 5; ++i) {
        xCoord = chunkX + random.nextInt(16);
        yCoord = random.nextInt(79);
        zCoord = chunkZ + random.nextInt(16);
        (new WorldGenMinable(MinersBlock.oreBauxite, 8)).generate(world, random, xCoord, yCoord, zCoord);
    }
    
    for(i = 0; i < 3; ++i) {
        xCoord = chunkX + random.nextInt(16);
        yCoord = random.nextInt(79);
        zCoord = chunkZ + random.nextInt(16);
        (new WorldGenMinable(MinersBlock.oreChromite, 6)).generate(world, random, xCoord, yCoord, zCoord);
    }
    
    for(i = 0; i < 2; ++i) {
        xCoord = chunkX + random.nextInt(16);
        yCoord = random.nextInt(30);
        zCoord = chunkZ + random.nextInt(16);
        (new WorldGenMinable(MinersBlock.oreFluorite, 3)).generate(world, random, xCoord, yCoord, zCoord);
    }
    
    for(i = 0; i < 5; ++i) {
        xCoord = chunkX + random.nextInt(16);
        yCoord = random.nextInt(79);
        zCoord = chunkZ + random.nextInt(16);
        (new WorldGenMinable(MinersBlock.oreLead, 8)).generate(world, random, xCoord, yCoord, zCoord);
    }
    
    for(i = 0; i < 3; ++i) {
        xCoord = chunkX + random.nextInt(16);
        yCoord = random.nextInt(79);
        zCoord = chunkZ + random.nextInt(16);
        (new WorldGenMinable(MinersBlock.oreSilver, 6)).generate(world, random, xCoord, yCoord, zCoord);
    }
    
    for(i = 0; i < 5; ++i) {
        xCoord = chunkX + random.nextInt(16);
        yCoord = random.nextInt(79);
        zCoord = chunkZ + random.nextInt(16);
        (new WorldGenMinable(MinersBlock.oreCopper, 6)).generate(world, random, xCoord, yCoord, zCoord);
    }
    
    for(i = 0; i < 5; ++i) {
        xCoord = chunkX + random.nextInt(16);
        yCoord = random.nextInt(79);
        zCoord = chunkZ + random.nextInt(16);
        (new WorldGenMinable(MinersBlock.oreTin, 6)).generate(world, random, xCoord, yCoord, zCoord);
    }
    
    for(i = 0; i < 2; ++i) {
        xCoord = chunkX + random.nextInt(16);
        yCoord = random.nextInt(79);
        zCoord = chunkZ + random.nextInt(16);
        (new WorldGenMinable(MinersBlock.orePlatinum, 5)).generate(world, random, xCoord, yCoord, zCoord);
    }
    
    for(i = 0; i < 3; ++i) {
        xCoord = chunkX + random.nextInt(16);
        yCoord = random.nextInt(79);
        zCoord = chunkZ + random.nextInt(16);
        (new WorldGenMinable(MinersBlock.oreMystery, 9)).generate(world, random, xCoord, yCoord, zCoord);
    }
    
    for(i = 0; i < 3; ++i) {
        xCoord = chunkX + random.nextInt(16);
        yCoord = random.nextInt(79);
        zCoord = chunkZ + random.nextInt(16);
        (new WorldGenMinable(MinersBlock.oreAmethyst, 5)).generate(world, random, xCoord, yCoord, zCoord);
    }
    
    for(i = 0; i < 3; ++i) {
        xCoord = chunkX + random.nextInt(16);
        yCoord = random.nextInt(79);
        zCoord = chunkZ + random.nextInt(16);
        (new WorldGenMinable(MinersBlock.oreJade, 6)).generate(world, random, xCoord, yCoord, zCoord);
    }
}

}
