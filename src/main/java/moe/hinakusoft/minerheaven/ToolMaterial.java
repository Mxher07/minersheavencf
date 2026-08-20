package moe.hinakusoft.minerheaven;

import net.minecraftforge.common.util.EnumHelper;

public class ToolMaterial {
   private static int Enchant = 30;
   public static net.minecraft.item.Item.ToolMaterial BAUXITE = EnumHelper.addToolMaterial("BAUXITE", 1, 300, 4.0F, 1.0F, Enchant);
   public static net.minecraft.item.Item.ToolMaterial CHROMITE = EnumHelper.addToolMaterial("CHROMITE", 2, 500, 6.0F, 2.0F, Enchant);
   public static net.minecraft.item.Item.ToolMaterial FLUORITE = EnumHelper.addToolMaterial("FLUORITE", 2, 1110, 12.0F, 2.0F, Enchant);
   public static net.minecraft.item.Item.ToolMaterial BRONZE = EnumHelper.addToolMaterial("BRONZE", 1, 350, 4.0F, 1.0F, Enchant);
   public static net.minecraft.item.Item.ToolMaterial SILVER = EnumHelper.addToolMaterial("SILVER", 2, 450, 4.0F, 2.0F, Enchant);
   public static net.minecraft.item.Item.ToolMaterial AMETHYST = EnumHelper.addToolMaterial("AMETHYST", 2, 900, 6.0F, 2.0F, Enchant);
   public static net.minecraft.item.Item.ToolMaterial PLATINUM = EnumHelper.addToolMaterial("PLATINUM", 3, 1600, 6.0F, 3.0F, Enchant);
   public static net.minecraft.item.Item.ToolMaterial OPAL = EnumHelper.addToolMaterial("OPAL", 3, 4000, 24.0F, 3.0F, Enchant);
}
