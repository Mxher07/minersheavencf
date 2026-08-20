package moe.hinakusoft.minerheaven.world;

import moe.hinakusoft.minerheaven.MinersDimension;
import net.minecraft.block.Block;
import net.minecraft.world.WorldServer;

public class MinersTeleporter extends AbstractMinersTeleporter {
   public MinersTeleporter(WorldServer world) {
      super(world);
   }

   protected boolean isPortalDimension(int dimensionId) {
      return dimensionId == 10;
   }

   protected Block getPortalBlock() {
      return MinersDimension.modPortal;
   }

   protected double getArrivalYOffset() {
      return 1.0D;
   }
}
