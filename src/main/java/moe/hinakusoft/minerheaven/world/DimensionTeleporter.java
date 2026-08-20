package moe.hinakusoft.minerheaven.world;

import moe.hinakusoft.minerheaven.MinersDimension;
import moe.hinakusoft.minerheaven.world.PortalPlacementPosition;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.util.Direction;
import net.minecraft.util.LongHashMap;
import net.minecraft.util.MathHelper;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.Teleporter;
import net.minecraft.world.WorldServer;
import net.minecraft.world.Teleporter.PortalPosition;

public class DimensionTeleporter extends Teleporter {
   private final WorldServer worldServerInstance;
   private final Random random;
   private final LongHashMap destinationCoordinateCache = new LongHashMap();
   private final List destinationCoordinateKeys = new ArrayList();

   public DimensionTeleporter(WorldServer par1WorldServer) {
      super(par1WorldServer);
      this.worldServerInstance = par1WorldServer;
      this.random = new Random(par1WorldServer.func_72905_C());
   }

   public void func_77185_a(Entity par1Entity, double par2, double par4, double par6, float par8) {
      if(this.worldServerInstance.field_73011_w.field_76574_g != 1) {
         if(!this.func_77184_b(par1Entity, par2, par4, par6, par8)) {
            this.func_85188_a(par1Entity);
            this.func_77184_b(par1Entity, par2, par4, par6, par8);
         }
      } else {
         int i = MathHelper.func_76128_c(par1Entity.field_70165_t);
         int j = MathHelper.func_76128_c(par1Entity.field_70163_u) - 1;
         int k = MathHelper.func_76128_c(par1Entity.field_70161_v);
         byte b0 = 1;
         byte b1 = 0;

         for(int l = -2; l <= 2; ++l) {
            for(int i1 = -2; i1 <= 2; ++i1) {
               for(int j1 = -1; j1 < 3; ++j1) {
                  int k1 = i + i1 * b0 + l * b1;
                  int l1 = j + j1;
                  int i2 = k + i1 * b1 - l * b0;
                  boolean flag = j1 < 0;
                  this.worldServerInstance.func_147449_b(k1, l1, i2, (Block)((Block)(flag?Blocks.field_150371_ca:Integer.valueOf(0))));
               }
            }
         }

         par1Entity.func_70012_b((double)i, (double)j, (double)k, par1Entity.field_70177_z, 0.0F);
         par1Entity.field_70159_w = par1Entity.field_70181_x = par1Entity.field_70179_y = 0.0D;
      }

   }

   public boolean func_77184_b(Entity par1Entity, double par2, double par4, double par6, float par8) {
      short short1 = 128;
      double d3 = -1.0D;
      int i = 0;
      int j = 0;
      int k = 0;
      int l = MathHelper.func_76128_c(par1Entity.field_70165_t);
      int i1 = MathHelper.func_76128_c(par1Entity.field_70161_v);
      long j1 = ChunkCoordIntPair.func_77272_a(l, i1);
      boolean flag = true;
      double d4;
      int k1;
      int i2;
      double var46;
      if(this.destinationCoordinateCache.func_76161_b(j1)) {
         PortalPosition portalposition = (PortalPosition)this.destinationCoordinateCache.func_76164_a(j1);
         d3 = 0.0D;
         i = portalposition.field_71574_a;
         j = portalposition.field_71572_b;
         k = portalposition.field_71573_c;
         portalposition.field_85087_d = this.worldServerInstance.func_82737_E();
         flag = false;
      } else {
         for(k1 = l - short1; k1 <= l + short1; ++k1) {
            var46 = (double)k1 + 0.5D - par1Entity.field_70165_t;

            for(int l1 = i1 - short1; l1 <= i1 + short1; ++l1) {
               double d6 = (double)l1 + 0.5D - par1Entity.field_70161_v;

               for(i2 = this.worldServerInstance.func_72940_L() - 1; i2 >= 0; --i2) {
                  if(this.worldServerInstance.func_147439_a(k1, i2, l1) == MinersDimension.modPortal) {
                     while(this.worldServerInstance.func_147439_a(k1, i2 - 1, l1) == MinersDimension.modPortal) {
                        --i2;
                     }

                     d4 = (double)i2 + 0.5D - par1Entity.field_70163_u;
                     double d7 = var46 * var46 + d4 * d4 + d6 * d6;
                     if(d3 < 0.0D || d7 < d3) {
                        d3 = d7;
                        i = k1;
                        j = i2;
                        k = l1;
                     }
                  }
               }
            }
         }
      }

      if(d3 >= 0.0D) {
         if(flag) {
            this.destinationCoordinateCache.func_76163_a(j1, new PortalPlacementPosition(this, i, j, k, this.worldServerInstance.func_82737_E()));
            this.destinationCoordinateKeys.add(Long.valueOf(j1));
         }

         var46 = (double)i + 0.5D;
         double var47 = (double)j + 0.5D;
         d4 = (double)k + 0.5D;
         int j2 = -1;
         if(this.worldServerInstance.func_147439_a(i - 1, j, k) == MinersDimension.modPortal) {
            j2 = 2;
         }

         if(this.worldServerInstance.func_147439_a(i + 1, j, k) == MinersDimension.modPortal) {
            j2 = 0;
         }

         if(this.worldServerInstance.func_147439_a(i, j, k - 1) == MinersDimension.modPortal) {
            j2 = 3;
         }

         if(this.worldServerInstance.func_147439_a(i, j, k + 1) == MinersDimension.modPortal) {
            j2 = 1;
         }

         i2 = par1Entity.func_82148_at();
         if(j2 > -1) {
            int var48 = Direction.field_71578_g[j2];
            int i3 = Direction.field_71583_a[j2];
            int j3 = Direction.field_71581_b[j2];
            int k3 = Direction.field_71583_a[var48];
            int l3 = Direction.field_71581_b[var48];
            boolean flag1 = !this.worldServerInstance.func_147437_c(i + i3 + k3, j, k + j3 + l3) || !this.worldServerInstance.func_147437_c(i + i3 + k3, j + 1, k + j3 + l3);
            boolean flag2 = !this.worldServerInstance.func_147437_c(i + i3, j, k + j3) || !this.worldServerInstance.func_147437_c(i + i3, j + 1, k + j3);
            if(flag1 && flag2) {
               j2 = Direction.field_71580_e[j2];
               var48 = Direction.field_71580_e[var48];
               i3 = Direction.field_71583_a[j2];
               j3 = Direction.field_71581_b[j2];
               k3 = Direction.field_71583_a[var48];
               l3 = Direction.field_71581_b[var48];
               k1 = i - k3;
               var46 -= (double)k3;
               int i4 = k - l3;
               d4 -= (double)l3;
               flag1 = !this.worldServerInstance.func_147437_c(k1 + i3 + k3, j, i4 + j3 + l3) || !this.worldServerInstance.func_147437_c(k1 + i3 + k3, j + 1, i4 + j3 + l3);
               flag2 = !this.worldServerInstance.func_147437_c(k1 + i3, j, i4 + j3) || !this.worldServerInstance.func_147437_c(k1 + i3, j + 1, i4 + j3);
            }

            float var49 = 0.5F;
            float f2 = 0.5F;
            if(!flag1 && flag2) {
               var49 = 1.0F;
            } else if(flag1 && !flag2) {
               var49 = 0.0F;
            } else if(flag1 && flag2) {
               f2 = 0.0F;
            }

            var46 += (double)((float)k3 * var49 + f2 * (float)i3);
            d4 += (double)((float)l3 * var49 + f2 * (float)j3);
            float f3 = 0.0F;
            float f4 = 0.0F;
            float f5 = 0.0F;
            float f6 = 0.0F;
            if(j2 == i2) {
               f3 = 1.0F;
               f4 = 1.0F;
            } else if(j2 == Direction.field_71580_e[i2]) {
               f3 = -1.0F;
               f4 = -1.0F;
            } else if(j2 == Direction.field_71577_f[i2]) {
               f5 = 1.0F;
               f6 = -1.0F;
            } else {
               f5 = -1.0F;
               f6 = 1.0F;
            }

            double d10 = par1Entity.field_70159_w;
            double d11 = par1Entity.field_70179_y;
            par1Entity.field_70159_w = d10 * (double)f3 + d11 * (double)f6;
            par1Entity.field_70179_y = d10 * (double)f5 + d11 * (double)f4;
            par1Entity.field_70177_z = par8 - (float)(i2 * 90) + (float)(j2 * 90);
         } else {
            par1Entity.field_70159_w = par1Entity.field_70181_x = par1Entity.field_70179_y = 0.0D;
         }

         par1Entity.func_70012_b(var46, var47, d4, par1Entity.field_70177_z, par1Entity.field_70125_A);
         return true;
      } else {
         return false;
      }
   }

   public boolean func_85188_a(Entity par1Entity) {
      byte b0 = 16;
      double d0 = -1.0D;
      int i = MathHelper.func_76128_c(par1Entity.field_70165_t);
      int j = MathHelper.func_76128_c(par1Entity.field_70163_u);
      int k = MathHelper.func_76128_c(par1Entity.field_70161_v);
      int l = i;
      int i1 = j;
      int j1 = k;
      int k1 = 0;
      int l1 = this.random.nextInt(4);

      int i2;
      double d1;
      double d2;
      int j2;
      int k2;
      int l2;
      int i3;
      int j3;
      int k3;
      int l3;
      int i4;
      int j4;
      int k4;
      double d3;
      double d4;
      int l4;
      for(i2 = i - b0; i2 <= i + b0; ++i2) {
         d1 = (double)i2 + 0.5D - par1Entity.field_70165_t;

         for(j2 = k - b0; j2 <= k + b0; ++j2) {
            d2 = (double)j2 + 0.5D - par1Entity.field_70161_v;

            label294:
            for(k2 = this.worldServerInstance.func_72940_L() - 1; k2 >= 0; --k2) {
               if(this.worldServerInstance.func_147437_c(i2, k2, j2)) {
                  while(k2 > 0 && this.worldServerInstance.func_147437_c(i2, k2 - 1, j2)) {
                     --k2;
                  }

                  for(i3 = l1; i3 < l1 + 4; ++i3) {
                     l2 = i3 % 2;
                     k3 = 1 - l2;
                     if(i3 % 4 >= 2) {
                        l2 = -l2;
                        k3 = -k3;
                     }

                     for(j3 = 0; j3 < 3; ++j3) {
                        for(i4 = 0; i4 < 4; ++i4) {
                           for(l3 = -1; l3 < 4; ++l3) {
                              k4 = i2 + (i4 - 1) * l2 + j3 * k3;
                              j4 = k2 + l3;
                              l4 = j2 + (i4 - 1) * k3 - j3 * l2;
                              if(l3 < 0 && !this.worldServerInstance.func_147439_a(k4, j4, l4).func_149688_o().func_76220_a() || l3 >= 0 && !this.worldServerInstance.func_147437_c(k4, j4, l4)) {
                                 continue label294;
                              }
                           }
                        }
                     }

                     d4 = (double)k2 + 0.5D - par1Entity.field_70163_u;
                     d3 = d1 * d1 + d4 * d4 + d2 * d2;
                     if(d0 < 0.0D || d3 < d0) {
                        d0 = d3;
                        l = i2;
                        i1 = k2;
                        j1 = j2;
                        k1 = i3 % 4;
                     }
                  }
               }
            }
         }
      }

      if(d0 < 0.0D) {
         for(i2 = i - b0; i2 <= i + b0; ++i2) {
            d1 = (double)i2 + 0.5D - par1Entity.field_70165_t;

            for(j2 = k - b0; j2 <= k + b0; ++j2) {
               d2 = (double)j2 + 0.5D - par1Entity.field_70161_v;

               label232:
               for(k2 = this.worldServerInstance.func_72940_L() - 1; k2 >= 0; --k2) {
                  if(this.worldServerInstance.func_147437_c(i2, k2, j2)) {
                     while(k2 > 0 && this.worldServerInstance.func_147437_c(i2, k2 - 1, j2)) {
                        --k2;
                     }

                     for(i3 = l1; i3 < l1 + 2; ++i3) {
                        l2 = i3 % 2;
                        k3 = 1 - l2;

                        for(j3 = 0; j3 < 4; ++j3) {
                           for(i4 = -1; i4 < 4; ++i4) {
                              l3 = i2 + (j3 - 1) * l2;
                              k4 = k2 + i4;
                              j4 = j2 + (j3 - 1) * k3;
                              if(i4 < 0 && !this.worldServerInstance.func_147439_a(l3, k4, j4).func_149688_o().func_76220_a() || i4 >= 0 && !this.worldServerInstance.func_147437_c(l3, k4, j4)) {
                                 continue label232;
                              }
                           }
                        }

                        d4 = (double)k2 + 0.5D - par1Entity.field_70163_u;
                        d3 = d1 * d1 + d4 * d4 + d2 * d2;
                        if(d0 < 0.0D || d3 < d0) {
                           d0 = d3;
                           l = i2;
                           i1 = k2;
                           j1 = j2;
                           k1 = i3 % 2;
                        }
                     }
                  }
               }
            }
         }
      }

      l4 = l;
      int j5 = i1;
      j2 = j1;
      int k5 = k1 % 2;
      int l5 = 1 - k5;
      if(k1 % 4 >= 2) {
         k5 = -k5;
         l5 = -l5;
      }

      boolean flag;
      if(d0 < 0.0D) {
         if(i1 < 70) {
            i1 = 70;
         }

         if(i1 > this.worldServerInstance.func_72940_L() - 10) {
            i1 = this.worldServerInstance.func_72940_L() - 10;
         }

         j5 = i1;

         for(k2 = -1; k2 <= 1; ++k2) {
            for(i3 = 1; i3 < 3; ++i3) {
               for(l2 = -1; l2 < 3; ++l2) {
                  k3 = l4 + (i3 - 1) * k5 + k2 * l5;
                  j3 = j5 + l2;
                  i4 = j2 + (i3 - 1) * l5 - k2 * k5;
                  flag = l2 < 0;
                  this.worldServerInstance.func_147449_b(k3, j3, i4, (Block)(flag?Blocks.field_150371_ca:MinersDimension.modPortal));
               }
            }
         }
      }

      for(k2 = 0; k2 < 4; ++k2) {
         for(i3 = 0; i3 < 4; ++i3) {
            for(l2 = -1; l2 < 4; ++l2) {
               k3 = l4 + (i3 - 1) * k5;
               j3 = j5 + l2;
               i4 = j2 + (i3 - 1) * l5;
               flag = i3 == 0 || i3 == 3 || l2 == -1 || l2 == 3;
               this.worldServerInstance.func_147465_d(k3, j3, i4, (Block)(flag?Blocks.field_150371_ca:MinersDimension.modPortal), 0, 2);
            }
         }

         for(i3 = 0; i3 < 4; ++i3) {
            for(l2 = -1; l2 < 4; ++l2) {
               k3 = l4 + (i3 - 1) * k5;
               j3 = j5 + l2;
               i4 = j2 + (i3 - 1) * l5;
               this.worldServerInstance.func_147459_d(k3, j3, i4, this.worldServerInstance.func_147439_a(k3, j3, i4));
            }
         }
      }

      return true;
   }

   public void func_85189_a(long par1) {
      if(par1 % 100L == 0L) {
         Iterator iterator = this.destinationCoordinateKeys.iterator();
         long j = par1 - 600L;

         while(true) {
            Long olong;
            PortalPosition portalposition;
            do {
               if(!iterator.hasNext()) {
                  return;
               }

               olong = (Long)iterator.next();
               portalposition = (PortalPosition)this.destinationCoordinateCache.func_76164_a(olong.longValue());
            } while(portalposition != null && portalposition.field_85087_d >= j);

            iterator.remove();
            this.destinationCoordinateCache.func_76159_d(olong.longValue());
         }
      }
   }
}
