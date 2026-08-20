package moe.hinakusoft.minerheaven.world;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.util.ChunkCoordinates;
import net.minecraft.util.Direction;
import net.minecraft.util.LongHashMap;
import net.minecraft.util.MathHelper;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.Teleporter;
import net.minecraft.world.WorldServer;

/**
 * Shared implementation of the Miner's Heaven dimension teleporters.
 * A subclass decides which portal block to look for and how arrival is handled.
 */
abstract class AbstractMinersTeleporter extends Teleporter {
   private final WorldServer worldServerInstance;
   private final Random random;
   private final LongHashMap destinationCoordinateCache = new LongHashMap();
   private final List<Long> destinationCoordinateKeys = new ArrayList<Long>();

   public AbstractMinersTeleporter(WorldServer world) {
      super(world);
      this.worldServerInstance = world;
      this.random = new Random(world.getSeed());
   }

   /** Whether entities arriving in the given dimension are routed through portals. */
   protected abstract boolean isPortalDimension(int dimensionId);

   /** The portal block belonging to this teleporter's dimension pair. */
   protected abstract Block getPortalBlock();

   /** Extra Y offset applied when dropping the player onto an arrival platform. */
   protected double getArrivalYOffset() {
      return 0.0D;
   }

   public void placeInPortal(Entity entity, double x, double y, double z, float rotationYaw) {
      if(this.isPortalDimension(this.worldServerInstance.provider.dimensionId)) {
         if(!this.placeInExistingPortal(entity, x, y, z, rotationYaw)) {
            this.makePortal(entity);
            this.placeInExistingPortal(entity, x, y, z, rotationYaw);
         }
      } else if(this.placeInExistingPortal(entity, x, y, z, rotationYaw)) {
         // Arriving back in the overworld next to an existing portal:
         // make sure the player lands on a safe platform.
         this.buildArrivalPlatform(entity);
      }
   }

   public boolean placeInExistingPortal(Entity entity, double x, double y, double z, float rotationYaw) {
      short searchRadius = 128;
      double bestDistance = -1.0D;
      int bestX = 0;
      int bestY = 0;
      int bestZ = 0;
      int originX = MathHelper.floor_double(entity.posX);
      int originZ = MathHelper.floor_double(entity.posZ);
      long chunkKey = ChunkCoordIntPair.chunkXZ2Int(originX, originZ);
      boolean isNewPosition = true;
      double distX;
      int portalX;
      int portalZ;
      double distZ;
      if(this.destinationCoordinateCache.containsItem(chunkKey)) {
         PortalPosition position = (PortalPosition)this.destinationCoordinateCache.getValueByKey(chunkKey);
         bestDistance = 0.0D;
         bestX = position.posX;
         bestY = position.posY;
         bestZ = position.posZ;
         position.lastUpdateTime = this.worldServerInstance.getTotalWorldTime();
         isNewPosition = false;
      } else {
         Block portalBlock = this.getPortalBlock();
         for(portalX = originX - searchRadius; portalX <= originX + searchRadius; ++portalX) {
            distX = (double)portalX + 0.5D - entity.posX;

            for(portalZ = originZ - searchRadius; portalZ <= originZ + searchRadius; ++portalZ) {
               distZ = (double)portalZ + 0.5D - entity.posZ;

               for(int scanY = this.worldServerInstance.getActualHeight() - 1; scanY >= 0; --scanY) {
                  if(this.worldServerInstance.getBlock(portalX, scanY, portalZ) == portalBlock) {
                     while(this.worldServerInstance.getBlock(portalX, scanY - 1, portalZ) == portalBlock) {
                        --scanY;
                     }

                     double distY = (double)scanY + 0.5D - entity.posY;
                     double distance = distX * distX + distY * distY + distZ * distZ;
                     if(bestDistance < 0.0D || distance < bestDistance) {
                        bestDistance = distance;
                        bestX = portalX;
                        bestY = scanY;
                        bestZ = portalZ;
                     }
                  }
               }
            }
         }
      }

      if(bestDistance >= 0.0D) {
         if(isNewPosition) {
            this.destinationCoordinateCache.add(chunkKey, new PortalPosition(bestX, bestY, bestZ, this.worldServerInstance.getTotalWorldTime()));
            this.destinationCoordinateKeys.add(Long.valueOf(chunkKey));
         }

         double destX = (double)bestX + 0.5D;
         double destY = (double)bestY + 0.5D;
         double destZ = (double)bestZ + 0.5D;
         Block portalBlock = this.getPortalBlock();
         int facing = -1;
         if(this.worldServerInstance.getBlock(bestX - 1, bestY, bestZ) == portalBlock) {
            facing = 2;
         }

         if(this.worldServerInstance.getBlock(bestX + 1, bestY, bestZ) == portalBlock) {
            facing = 0;
         }

         if(this.worldServerInstance.getBlock(bestX, bestY, bestZ - 1) == portalBlock) {
            facing = 3;
         }

         if(this.worldServerInstance.getBlock(bestX, bestY, bestZ + 1) == portalBlock) {
            facing = 1;
         }

         int travelDirection = entity.getTeleportDirection();
         if(facing > -1) {
            int rotatedFacing = Direction.rotateLeft[facing];
            int offsetX = Direction.offsetX[facing];
            int offsetZ = Direction.offsetZ[facing];
            int rotatedOffsetX = Direction.offsetX[rotatedFacing];
            int rotatedOffsetZ = Direction.offsetZ[rotatedFacing];
            boolean blockedSideA = !this.worldServerInstance.isAirBlock(bestX + offsetX + rotatedOffsetX, bestY, bestZ + offsetZ + rotatedOffsetZ) || !this.worldServerInstance.isAirBlock(bestX + offsetX + rotatedOffsetX, bestY + 1, bestZ + offsetZ + rotatedOffsetZ);
            boolean blockedSideB = !this.worldServerInstance.isAirBlock(bestX + offsetX, bestY, bestZ + offsetZ) || !this.worldServerInstance.isAirBlock(bestX + offsetX, bestY + 1, bestZ + offsetZ);
            if(blockedSideA && blockedSideB) {
               facing = Direction.rotateOpposite[facing];
               rotatedFacing = Direction.rotateOpposite[rotatedFacing];
               offsetX = Direction.offsetX[facing];
               offsetZ = Direction.offsetZ[facing];
               rotatedOffsetX = Direction.offsetX[rotatedFacing];
               rotatedOffsetZ = Direction.offsetZ[rotatedFacing];
               portalX = bestX - rotatedOffsetX;
               destX -= (double)rotatedOffsetX;
               portalZ = bestZ - rotatedOffsetZ;
               destZ -= (double)rotatedOffsetZ;
               blockedSideA = !this.worldServerInstance.isAirBlock(portalX + offsetX + rotatedOffsetX, bestY, portalZ + offsetZ + rotatedOffsetZ) || !this.worldServerInstance.isAirBlock(portalX + offsetX + rotatedOffsetX, bestY + 1, portalZ + offsetZ + rotatedOffsetZ);
               blockedSideB = !this.worldServerInstance.isAirBlock(portalX + offsetX, bestY, portalZ + offsetZ) || !this.worldServerInstance.isAirBlock(portalX + offsetX, bestY + 1, portalZ + offsetZ);
            }

            float offsetAlongPortal = 0.5F;
            float offsetAcrossPortal = 0.5F;
            if(!blockedSideA && blockedSideB) {
               offsetAlongPortal = 1.0F;
            } else if(blockedSideA && !blockedSideB) {
               offsetAlongPortal = 0.0F;
            } else if(blockedSideA && blockedSideB) {
               offsetAcrossPortal = 0.0F;
            }

            destX += (double)((float)rotatedOffsetX * offsetAlongPortal + offsetAcrossPortal * (float)offsetX);
            destZ += (double)((float)rotatedOffsetZ * offsetAlongPortal + offsetAcrossPortal * (float)offsetZ);
            float motionFactorX = 0.0F;
            float motionFactorZ = 0.0F;
            float motionCrossX = 0.0F;
            float motionCrossZ = 0.0F;
            if(facing == travelDirection) {
               motionFactorX = 1.0F;
               motionFactorZ = 1.0F;
            } else if(facing == Direction.rotateOpposite[travelDirection]) {
               motionFactorX = -1.0F;
               motionFactorZ = -1.0F;
            } else if(facing == Direction.rotateRight[travelDirection]) {
               motionCrossX = 1.0F;
               motionCrossZ = -1.0F;
            } else {
               motionCrossX = -1.0F;
               motionCrossZ = 1.0F;
            }

            double motionX = entity.motionX;
            double motionZ = entity.motionZ;
            entity.motionX = motionX * (double)motionFactorX + motionZ * (double)motionCrossZ;
            entity.motionZ = motionX * (double)motionCrossX + motionZ * (double)motionFactorZ;
            entity.rotationYaw = rotationYaw - (float)(travelDirection * 90) + (float)(facing * 90);
         } else {
            entity.motionX = entity.motionY = entity.motionZ = 0.0D;
         }

         entity.setLocationAndAngles(destX, destY, destZ, entity.rotationYaw, entity.rotationPitch);
         return true;
      } else {
         return false;
      }
   }

   public boolean makePortal(Entity entity) {
      byte searchRange = 16;
      double bestDistance = -1.0D;
      int originX = MathHelper.floor_double(entity.posX);
      int originY = MathHelper.floor_double(entity.posY);
      int originZ = MathHelper.floor_double(entity.posZ);
      int portalX = originX;
      int portalY = originY;
      int portalZ = originZ;
      int orientation = 0;
      int startOrientation = this.random.nextInt(4);

      int x;
      double distX;
      double distZ;
      int z;
      int y;
      int variant;
      int variantX;
      int variantZ;
      int boundsX;
      int boundsY;
      int boundsZ;
      double distY;
      double distance;
      int surfaceX;
      for(x = originX - searchRange; x <= originX + searchRange; ++x) {
         distX = (double)x + 0.5D - entity.posX;

         for(z = originZ - searchRange; z <= originZ + searchRange; ++z) {
            distZ = (double)z + 0.5D - entity.posZ;

            label294:
            for(y = this.worldServerInstance.getActualHeight() - 1; y >= 0; --y) {
               if(this.worldServerInstance.isAirBlock(x, y, z)) {
                  while(y > 0 && this.worldServerInstance.isAirBlock(x, y - 1, z)) {
                     --y;
                  }

                  for(variant = startOrientation; variant < startOrientation + 4; ++variant) {
                     variantX = variant % 2;
                     variantZ = 1 - variantX;
                     if(variant % 4 >= 2) {
                        variantX = -variantX;
                        variantZ = -variantZ;
                     }

                     for(surfaceX = 0; surfaceX < 3; ++surfaceX) {
                        for(boundsX = 0; boundsX < 4; ++boundsX) {
                           for(boundsY = -1; boundsY < 4; ++boundsY) {
                              boundsZ = x + (boundsX - 1) * variantX + surfaceX * variantZ;
                              int checkY = y + boundsY;
                              int checkZ = z + (boundsX - 1) * variantZ - surfaceX * variantX;
                              if(boundsY < 0 && !this.worldServerInstance.getBlock(boundsZ, checkY, checkZ).getMaterial().isSolid() || boundsY >= 0 && !this.worldServerInstance.isAirBlock(boundsZ, checkY, checkZ)) {
                                 continue label294;
                              }
                           }
                        }
                     }

                     distY = (double)y + 0.5D - entity.posY;
                     distance = distX * distX + distY * distY + distZ * distZ;
                     if(bestDistance < 0.0D || distance < bestDistance) {
                        bestDistance = distance;
                        portalX = x;
                        portalY = y;
                        portalZ = z;
                        orientation = variant % 4;
                     }
                  }
               }
            }
         }
      }

      if(bestDistance < 0.0D) {
         for(x = originX - searchRange; x <= originX + searchRange; ++x) {
            distX = (double)x + 0.5D - entity.posX;

            for(z = originZ - searchRange; z <= originZ + searchRange; ++z) {
               distZ = (double)z + 0.5D - entity.posZ;

               label232:
               for(y = this.worldServerInstance.getActualHeight() - 1; y >= 0; --y) {
                  if(this.worldServerInstance.isAirBlock(x, y, z)) {
                     while(y > 0 && this.worldServerInstance.isAirBlock(x, y - 1, z)) {
                        --y;
                     }

                     for(variant = startOrientation; variant < startOrientation + 2; ++variant) {
                        variantX = variant % 2;
                        variantZ = 1 - variantX;

                        for(surfaceX = 0; surfaceX < 4; ++surfaceX) {
                           for(boundsX = -1; boundsX < 4; ++boundsX) {
                              boundsY = x + (surfaceX - 1) * variantX;
                              boundsZ = y + boundsX;
                              int checkZ = z + (surfaceX - 1) * variantZ;
                              if(boundsX < 0 && !this.worldServerInstance.getBlock(boundsY, boundsZ, checkZ).getMaterial().isSolid() || boundsX >= 0 && !this.worldServerInstance.isAirBlock(boundsY, boundsZ, checkZ)) {
                                 continue label232;
                              }
                           }
                        }

                        distY = (double)y + 0.5D - entity.posY;
                        distance = distX * distX + distY * distY + distZ * distZ;
                        if(bestDistance < 0.0D || distance < bestDistance) {
                           bestDistance = distance;
                           portalX = x;
                           portalY = y;
                           portalZ = z;
                           orientation = variant % 2;
                        }
                     }
                  }
               }
            }
         }
      }

      int frameX = portalX;
      int frameY = portalY;
      int frameZ = portalZ;
      int stepX = orientation % 2;
      int stepZ = 1 - stepX;
      if(orientation % 4 >= 2) {
         stepX = -stepX;
         stepZ = -stepZ;
      }

      boolean isFrame;
      if(bestDistance < 0.0D) {
         if(frameY < 70) {
            frameY = 70;
         }

         if(frameY > this.worldServerInstance.getActualHeight() - 10) {
            frameY = this.worldServerInstance.getActualHeight() - 10;
         }

         // Clear space around the planned portal.
         for(y = -1; y <= 1; ++y) {
            for(variant = 1; variant < 3; ++variant) {
               for(variantX = -1; variantX < 3; ++variantX) {
                  variantZ = frameX + (variant - 1) * stepX + y * stepZ;
                  boundsX = frameY + variantX;
                  boundsY = frameZ + (variant - 1) * stepZ - y * stepX;
                  isFrame = variantX < 0;
                  this.worldServerInstance.setBlock(variantZ, boundsX, boundsY, isFrame ? Blocks.quartz_block : Blocks.air);
               }
            }
         }
      }

      // Build the 4x5 portal frame with quartz and fill the inside with portal blocks.
      for(y = 0; y < 4; ++y) {
         for(variant = 0; variant < 4; ++variant) {
            for(variantX = -1; variantX < 4; ++variantX) {
               variantZ = frameX + (variant - 1) * stepX;
               boundsX = frameY + variantX;
               boundsY = frameZ + (variant - 1) * stepZ;
               isFrame = variant == 0 || variant == 3 || variantX == -1 || variantX == 3;
               this.worldServerInstance.setBlock(variantZ, boundsX, boundsY, isFrame ? Blocks.quartz_block : this.getPortalBlock(), 0, 2);
            }
         }

         for(variant = 0; variant < 4; ++variant) {
            for(variantX = -1; variantX < 4; ++variantX) {
               variantZ = frameX + (variant - 1) * stepX;
               boundsX = frameY + variantX;
               boundsY = frameZ + (variant - 1) * stepZ;
               this.worldServerInstance.notifyBlocksOfNeighborChange(variantZ, boundsX, boundsY, this.worldServerInstance.getBlock(variantZ, boundsX, boundsY));
            }
         }
      }

      return true;
   }

   private void buildArrivalPlatform(Entity entity) {
      int originX = MathHelper.floor_double(entity.posX);
      int originY = MathHelper.floor_double(entity.posY) - 1;
      int originZ = MathHelper.floor_double(entity.posZ);

      for(int dx = -2; dx <= 2; ++dx) {
         for(int dz = -2; dz <= 2; ++dz) {
            for(int dy = -1; dy < 3; ++dy) {
               boolean isFloor = dy < 0;
               this.worldServerInstance.setBlock(originX + dx, originY + dy, originZ + dz, isFloor ? Blocks.quartz_block : Blocks.air);
            }
         }
      }

      entity.setLocationAndAngles((double)originX, (double)originY + this.getArrivalYOffset(), (double)originZ, entity.rotationYaw, 0.0F);
      entity.motionX = entity.motionY = entity.motionZ = 0.0D;
   }

   public void removeStalePortalLocations(long totalTime) {
      if(totalTime % 100L == 0L) {
         Iterator<Long> iterator = this.destinationCoordinateKeys.iterator();
         long cutoff = totalTime - 600L;

         while(iterator.hasNext()) {
            Long key = iterator.next();
            PortalPosition position = (PortalPosition)this.destinationCoordinateCache.getValueByKey(key.longValue());
            if(position == null || position.lastUpdateTime < cutoff) {
               iterator.remove();
               this.destinationCoordinateCache.remove(key.longValue());
            }
         }
      }
   }

   public static class PortalPosition extends ChunkCoordinates {
      public long lastUpdateTime;

      public PortalPosition(int x, int y, int z, long updateTime) {
         super(x, y, z);
         this.lastUpdateTime = updateTime;
      }
   }
}
