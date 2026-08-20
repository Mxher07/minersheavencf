package moe.hinakusoft.minerheaven.world;

import moe.hinakusoft.minerheaven.MinersDimension;
import net.minecraft.block.Block;
import net.minecraft.world.WorldServer;

public class MinersOldTeleporter extends AbstractMinersTeleporter {
   public MinersOldTeleporter(WorldServer world) {
      super(world);
   }

   protected boolean isPortalDimension(int dimensionId) {
      return dimensionId != 1;
   }

   protected Block getPortalBlock() {
      return MinersDimension.oldPortal;
   }
}
