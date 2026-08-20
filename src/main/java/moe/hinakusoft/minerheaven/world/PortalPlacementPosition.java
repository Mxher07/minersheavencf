package moe.hinakusoft.minerheaven.world;

import moe.hinakusoft.minerheaven.world.DimensionTeleporter;
import net.minecraft.util.ChunkCoordinates;

public class PortalPlacementPosition extends ChunkCoordinates {
   public long field_85087_d;
   final DimensionTeleporter field_85088_e;

   public PortalPlacementPosition(DimensionTeleporter dimensionTeleporter, int par2, int par3, int par4, long par5) {
      super(par2, par3, par4);
      this.field_85088_e = dimensionTeleporter;
      this.field_85087_d = par5;
   }
}
