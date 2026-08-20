package moe.hinakusoft.minerheaven.world;

import cpw.mods.fml.common.eventhandler.Event.Result;
import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockFalling;
import net.minecraft.block.material.Material;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.init.Blocks;
import net.minecraft.util.IProgressUpdate;
import net.minecraft.world.ChunkPosition;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.MapGenBase;
import net.minecraft.world.gen.MapGenCavesHell;
import net.minecraft.world.gen.NoiseGenerator;
import net.minecraft.world.gen.NoiseGeneratorOctaves;
import net.minecraft.world.gen.feature.WorldGenFlowers;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.terraingen.TerrainGen;
import net.minecraftforge.event.terraingen.ChunkProviderEvent.InitNoiseField;
import net.minecraftforge.event.terraingen.ChunkProviderEvent.ReplaceBiomeBlocks;
import net.minecraftforge.event.terraingen.DecorateBiomeEvent.Post;
import net.minecraftforge.event.terraingen.InitMapGenEvent.EventType;
import net.minecraftforge.event.terraingen.PopulateChunkEvent.Pre;

public class ChunkProviderMiners implements IChunkProvider {
   private Random hellRNG;
   private NoiseGeneratorOctaves netherNoiseGen1;
   private NoiseGeneratorOctaves netherNoiseGen2;
   private NoiseGeneratorOctaves netherNoiseGen3;
   private NoiseGeneratorOctaves slowsandGravelNoiseGen;
   private NoiseGeneratorOctaves netherrackExculsivityNoiseGen;
   public NoiseGeneratorOctaves netherNoiseGen6;
   public NoiseGeneratorOctaves netherNoiseGen7;
   private World worldObj;
   private double[] noiseField;
   private double[] slowsandNoise = new double[256];
   private double[] gravelNoise = new double[256];
   private double[] netherrackExclusivityNoise = new double[256];
   private MapGenBase netherCaveGenerator = new MapGenCavesHell();
   double[] noiseData1;
   double[] noiseData2;
   double[] noiseData3;
   double[] noiseData4;
   double[] noiseData5;

   public ChunkProviderMiners(World par1World, long par2) {
      this.netherCaveGenerator = TerrainGen.getModdedMapGen(this.netherCaveGenerator, EventType.NETHER_CAVE);
      this.worldObj = par1World;
      this.hellRNG = new Random(par2);
      this.netherNoiseGen1 = new NoiseGeneratorOctaves(this.hellRNG, 16);
      this.netherNoiseGen2 = new NoiseGeneratorOctaves(this.hellRNG, 16);
      this.netherNoiseGen3 = new NoiseGeneratorOctaves(this.hellRNG, 8);
      this.slowsandGravelNoiseGen = new NoiseGeneratorOctaves(this.hellRNG, 4);
      this.netherrackExculsivityNoiseGen = new NoiseGeneratorOctaves(this.hellRNG, 4);
      this.netherNoiseGen6 = new NoiseGeneratorOctaves(this.hellRNG, 10);
      this.netherNoiseGen7 = new NoiseGeneratorOctaves(this.hellRNG, 16);
      NoiseGenerator[] noiseGens = new NoiseGenerator[]{this.netherNoiseGen1, this.netherNoiseGen2, this.netherNoiseGen3, this.slowsandGravelNoiseGen, this.netherrackExculsivityNoiseGen, this.netherNoiseGen6, this.netherNoiseGen7};
      noiseGens = TerrainGen.getModdedNoiseGenerators(par1World, this.hellRNG, noiseGens);
      this.netherNoiseGen1 = (NoiseGeneratorOctaves)noiseGens[0];
      this.netherNoiseGen2 = (NoiseGeneratorOctaves)noiseGens[1];
      this.netherNoiseGen3 = (NoiseGeneratorOctaves)noiseGens[2];
      this.slowsandGravelNoiseGen = (NoiseGeneratorOctaves)noiseGens[3];
      this.netherrackExculsivityNoiseGen = (NoiseGeneratorOctaves)noiseGens[4];
      this.netherNoiseGen6 = (NoiseGeneratorOctaves)noiseGens[5];
      this.netherNoiseGen7 = (NoiseGeneratorOctaves)noiseGens[6];
   }

   public void generateTerrain(int chunkX, int chunkZ, Block[] blocks) {
      byte b0 = 4;
      byte b1 = 32;
      int k = b0 + 1;
      byte b2 = 17;
      int l = b0 + 1;
      this.noiseField = this.initializeNoiseField(this.noiseField, chunkX * b0, 0, chunkZ * b0, k, b2, l);

      for(int i1 = 0; i1 < b0; ++i1) {
         for(int j1 = 0; j1 < b0; ++j1) {
            for(int k1 = 0; k1 < 16; ++k1) {
               double d0 = 0.125D;
               double d1 = this.noiseField[((i1 + 0) * l + j1 + 0) * b2 + k1 + 0];
               double d2 = this.noiseField[((i1 + 0) * l + j1 + 1) * b2 + k1 + 0];
               double d3 = this.noiseField[((i1 + 1) * l + j1 + 0) * b2 + k1 + 0];
               double d4 = this.noiseField[((i1 + 1) * l + j1 + 1) * b2 + k1 + 0];
               double d5 = (this.noiseField[((i1 + 0) * l + j1 + 0) * b2 + k1 + 1] - d1) * d0;
               double d6 = (this.noiseField[((i1 + 0) * l + j1 + 1) * b2 + k1 + 1] - d2) * d0;
               double d7 = (this.noiseField[((i1 + 1) * l + j1 + 0) * b2 + k1 + 1] - d3) * d0;
               double d8 = (this.noiseField[((i1 + 1) * l + j1 + 1) * b2 + k1 + 1] - d4) * d0;

               for(int l1 = 0; l1 < 8; ++l1) {
                  double d9 = 0.25D;
                  double d10 = d1;
                  double d11 = d2;
                  double d12 = (d3 - d1) * d9;
                  double d13 = (d4 - d2) * d9;

                  for(int i2 = 0; i2 < 4; ++i2) {
                     int j2 = i2 + i1 * 4 << 11 | 0 + j1 * 4 << 7 | k1 * 8 + l1;
                     short short1 = 128;
                     double d14 = 0.25D;
                     double d15 = d10;
                     double d16 = (d11 - d10) * d14;

                     for(int k2 = 0; k2 < 4; ++k2) {
                        Block block = null;
                        if(k1 * 8 + l1 < b1) {
                           block = Blocks.air;
                        }

                        if(d15 > 0.0D) {
                           block = Blocks.stone;
                        }

                        blocks[j2] = block;
                        j2 += short1;
                        d15 += d16;
                     }

                     d10 += d12;
                     d11 += d13;
                  }

                  d1 += d5;
                  d2 += d6;
                  d3 += d7;
                  d4 += d8;
               }
            }
         }
      }

   }

   public void replaceBiomeBlocks(int chunkX, int chunkZ, Block[] blocks) {
      ReplaceBiomeBlocks event = new ReplaceBiomeBlocks(this, chunkX, chunkZ, blocks, (BiomeGenBase[])null);
      MinecraftForge.EVENT_BUS.post(event);
      if(event.getResult() != Result.DENY) {
         byte b0 = 64;
         double d0 = 0.03125D;
         this.slowsandNoise = this.slowsandGravelNoiseGen.generateNoiseOctaves(this.slowsandNoise, chunkX * 16, chunkZ * 16, 0, 16, 16, 1, d0, d0, 1.0D);
         this.gravelNoise = this.slowsandGravelNoiseGen.generateNoiseOctaves(this.gravelNoise, chunkX * 16, 109, chunkZ * 16, 16, 1, 16, d0, 1.0D, d0);
         this.netherrackExclusivityNoise = this.netherrackExculsivityNoiseGen.generateNoiseOctaves(this.netherrackExclusivityNoise, chunkX * 16, chunkZ * 16, 0, 16, 16, 1, d0 * 2.0D, d0 * 2.0D, d0 * 2.0D);

         for(int k = 0; k < 16; ++k) {
            for(int l = 0; l < 16; ++l) {
               boolean flag = this.slowsandNoise[k + l * 16] + this.hellRNG.nextDouble() * 0.2D > 0.0D;
               boolean flag1 = this.gravelNoise[k + l * 16] + this.hellRNG.nextDouble() * 0.2D > 0.0D;
               int i1 = (int)(this.netherrackExclusivityNoise[k + l * 16] / 3.0D + 3.0D + this.hellRNG.nextDouble() * 0.25D);
               int j1 = -1;
               Block block = Blocks.stone;
               Block block1 = Blocks.stone;

               for(int k1 = 127; k1 >= 0; --k1) {
                  int l1 = (l * 16 + k) * 128 + k1;
                  if(k1 < 127 - this.hellRNG.nextInt(5) && k1 > 0 + this.hellRNG.nextInt(5)) {
                     Block block2 = blocks[l1];
                     if(block2 != null && block2.getMaterial() != Material.air) {
                        if(block2 == Blocks.stone) {
                           if(j1 == -1) {
                              if(i1 <= 0) {
                                 block = null;
                                 block1 = Blocks.stone;
                              } else if(k1 >= b0 - 4 && k1 <= b0 + 1) {
                                 block = Blocks.stone;
                                 block1 = Blocks.stone;
                                 if(flag1) {
                                    block = Blocks.dirt;
                                    block1 = Blocks.stone;
                                 }

                                 if(flag) {
                                    block = Blocks.stone;
                                    block1 = Blocks.stone;
                                 }
                              }

                              if(k1 < b0 && (block == null || block.getMaterial() == Material.air)) {
                                 block = Blocks.air;
                              }

                              j1 = i1;
                              if(k1 >= b0 - 1) {
                                 blocks[l1] = block;
                              } else {
                                 blocks[l1] = block1;
                              }
                           } else if(j1 > 0) {
                              --j1;
                              blocks[l1] = block1;
                           }
                        }
                     } else {
                        j1 = -1;
                     }
                  } else {
                     blocks[l1] = Blocks.bedrock;
                  }
               }
            }
         }

      }
   }

   public Chunk loadChunk(int par1, int par2) {
      return this.provideChunk(par1, par2);
   }

   public Chunk provideChunk(int par1, int par2) {
      this.hellRNG.setSeed((long)par1 * 341873128712L + (long)par2 * 132897987541L);
      Block[] ablock = new Block[32768];
      this.generateTerrain(par1, par2, ablock);
      this.replaceBiomeBlocks(par1, par2, ablock);
      this.netherCaveGenerator.func_151539_a(this, this.worldObj, par1, par2, ablock);
      Chunk chunk = new Chunk(this.worldObj, ablock, par1, par2);
      BiomeGenBase[] abiomegenbase = this.worldObj.getWorldChunkManager().loadBlockGeneratorData((BiomeGenBase[])null, par1 * 16, par2 * 16, 16, 16);
      byte[] abyte = chunk.getBiomeArray();

      for(int k = 0; k < abyte.length; ++k) {
         abyte[k] = (byte)abiomegenbase[k].biomeID;
      }

      chunk.resetRelightChecks();
      return chunk;
   }

   private double[] initializeNoiseField(double[] par1ArrayOfDouble, int par2, int par3, int par4, int par5, int par6, int par7) {
      InitNoiseField event = new InitNoiseField(this, par1ArrayOfDouble, par2, par3, par4, par5, par6, par7);
      MinecraftForge.EVENT_BUS.post(event);
      if(event.getResult() == Result.DENY) {
         return event.noisefield;
      } else {
         if(par1ArrayOfDouble == null) {
            par1ArrayOfDouble = new double[par5 * par6 * par7];
         }

         double d0 = 684.412D;
         double d1 = 2053.236D;
         this.noiseData4 = this.netherNoiseGen6.generateNoiseOctaves(this.noiseData4, par2, par3, par4, par5, 1, par7, 1.0D, 0.0D, 1.0D);
         this.noiseData5 = this.netherNoiseGen7.generateNoiseOctaves(this.noiseData5, par2, par3, par4, par5, 1, par7, 100.0D, 0.0D, 100.0D);
         this.noiseData1 = this.netherNoiseGen3.generateNoiseOctaves(this.noiseData1, par2, par3, par4, par5, par6, par7, d0 / 80.0D, d1 / 60.0D, d0 / 80.0D);
         this.noiseData2 = this.netherNoiseGen1.generateNoiseOctaves(this.noiseData2, par2, par3, par4, par5, par6, par7, d0, d1, d0);
         this.noiseData3 = this.netherNoiseGen2.generateNoiseOctaves(this.noiseData3, par2, par3, par4, par5, par6, par7, d0, d1, d0);
         int k1 = 0;
         int l1 = 0;
         double[] adouble1 = new double[par6];

         int i2;
         for(i2 = 0; i2 < par6; ++i2) {
            adouble1[i2] = Math.cos((double)i2 * 3.141592653589793D * 6.0D / (double)par6) * 2.0D;
            double d2 = (double)i2;
            if(i2 > par6 / 2) {
               d2 = (double)(par6 - 1 - i2);
            }

            if(d2 < 4.0D) {
               d2 = 4.0D - d2;
               adouble1[i2] -= d2 * d2 * d2 * 10.0D;
            }
         }

         for(i2 = 0; i2 < par5; ++i2) {
            for(int var37 = 0; var37 < par7; ++var37) {
               double d3 = (this.noiseData4[l1] + 256.0D) / 512.0D;
               if(d3 > 1.0D) {
                  d3 = 1.0D;
               }

               double d4 = 0.0D;
               double d5 = this.noiseData5[l1] / 8000.0D;
               if(d5 < 0.0D) {
                  d5 = -d5;
               }

               d5 = d5 * 3.0D - 3.0D;
               if(d5 < 0.0D) {
                  d5 /= 2.0D;
                  if(d5 < -1.0D) {
                     d5 = -1.0D;
                  }

                  d5 /= 1.4D;
                  d5 /= 2.0D;
                  d3 = 0.0D;
               } else {
                  if(d5 > 1.0D) {
                     d5 = 1.0D;
                  }

                  d5 /= 6.0D;
               }

               d3 += 0.5D;
               d5 = d5 * (double)par6 / 16.0D;
               ++l1;

               for(int j2 = 0; j2 < par6; ++j2) {
                  double d6 = 0.0D;
                  double d7 = adouble1[j2];
                  double d8 = this.noiseData2[k1] / 512.0D;
                  double d9 = this.noiseData3[k1] / 512.0D;
                  double d10 = (this.noiseData1[k1] / 10.0D + 1.0D) / 2.0D;
                  if(d10 < 0.0D) {
                     d6 = d8;
                  } else if(d10 > 1.0D) {
                     d6 = d9;
                  } else {
                     d6 = d8 + (d9 - d8) * d10;
                  }

                  d6 -= d7;
                  double d11;
                  if(j2 > par6 - 4) {
                     d11 = (double)((float)(j2 - (par6 - 4)) / 3.0F);
                     d6 = d6 * (1.0D - d11) + -10.0D * d11;
                  }

                  if((double)j2 < d4) {
                     d11 = (d4 - (double)j2) / 4.0D;
                     if(d11 < 0.0D) {
                        d11 = 0.0D;
                     }

                     if(d11 > 1.0D) {
                        d11 = 1.0D;
                     }

                     d6 = d6 * (1.0D - d11) + -10.0D * d11;
                  }

                  par1ArrayOfDouble[k1] = d6;
                  ++k1;
               }
            }
         }

         return par1ArrayOfDouble;
      }
   }

   public boolean chunkExists(int par1, int par2) {
      return true;
   }

   public void populate(IChunkProvider par1IChunkProvider, int par2, int par3) {
      BlockFalling.fallInstantly = true;
      MinecraftForge.EVENT_BUS.post(new Pre(par1IChunkProvider, this.worldObj, this.hellRNG, par2, par3, false));
      int k = par2 * 16;
      int l = par3 * 16;
      int i1 = this.hellRNG.nextInt(this.hellRNG.nextInt(10) + 1) + 1;
      boolean doGen = TerrainGen.decorate(this.worldObj, this.hellRNG, k, l, net.minecraftforge.event.terraingen.DecorateBiomeEvent.Decorate.EventType.SHROOM);
      int j1;
      int k1;
      int l1;
      if(doGen && this.hellRNG.nextInt(1) == 0) {
         j1 = k + this.hellRNG.nextInt(16) + 8;
         k1 = this.hellRNG.nextInt(128);
         l1 = l + this.hellRNG.nextInt(16) + 8;
         (new WorldGenFlowers(Blocks.brown_mushroom)).generate(this.worldObj, this.hellRNG, j1, k1, l1);
      }

      if(doGen && this.hellRNG.nextInt(1) == 0) {
         j1 = k + this.hellRNG.nextInt(16) + 8;
         k1 = this.hellRNG.nextInt(128);
         l1 = l + this.hellRNG.nextInt(16) + 8;
         (new WorldGenFlowers(Blocks.red_mushroom)).generate(this.worldObj, this.hellRNG, j1, k1, l1);
      }

      MinecraftForge.EVENT_BUS.post(new Post(this.worldObj, this.hellRNG, k, l));
      MinecraftForge.EVENT_BUS.post(new net.minecraftforge.event.terraingen.PopulateChunkEvent.Post(par1IChunkProvider, this.worldObj, this.hellRNG, par2, par3, false));
      BlockFalling.fallInstantly = false;
   }

   public boolean saveChunks(boolean par1, IProgressUpdate par2IProgressUpdate) {
      return true;
   }

   public void saveExtraData() {
   }

   public boolean unloadQueuedChunks() {
      return false;
   }

   public boolean canSave() {
      return true;
   }

   public String makeString() {
      return "MinersRandomLevelSource";
   }

   public List getPossibleCreatures(EnumCreatureType par1EnumCreatureType, int par2, int par3, int par4) {
      BiomeGenBase biomegenbase = this.worldObj.getBiomeGenForCoords(par2, par4);
      return biomegenbase.getSpawnableList(par1EnumCreatureType);
   }

   public ChunkPosition func_147416_a(World world, String structureName, int x, int y, int z) {
      return null;
   }

   public int getLoadedChunkCount() {
      return 0;
   }

   public void recreateStructures(int par1, int par2) {
   }
}
