package moe.hinakusoft.minerheaven;

import moe.hinakusoft.minerheaven.MinersArmor;
import moe.hinakusoft.minerheaven.MinersBlock;
import moe.hinakusoft.minerheaven.MinersDimension;
import moe.hinakusoft.minerheaven.MinersItem;
import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

public class ModCraftingManager {
   private static GameRegistry gr;

    /*
   public static void addRecipes() {
      GameRegistry var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersDimension.PortalIgniter, 1), new Object[]{"   ", " C ", "AEA", Character.valueOf('C'), Items.field_151045_i, Character.valueOf('E'), Items.field_151033_d, Character.valueOf('A'), Items.field_151042_j});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersBlock.GypsumBlock), new Object[]{"CCC", "CCC", "CCC", Character.valueOf('C'), MinersItem.gypsum});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersBlock.Bauxite), new Object[]{"CCC", "CCC", "CCC", Character.valueOf('C'), MinersItem.bauxite});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersBlock.Fluorite), new Object[]{"CCC", "CCC", "CCC", Character.valueOf('C'), MinersItem.fluorite});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersBlock.Lead), new Object[]{"CCC", "CCC", "CCC", Character.valueOf('C'), MinersItem.lead});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersBlock.Silver), new Object[]{"CCC", "CCC", "CCC", Character.valueOf('C'), MinersItem.Isilver});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersBlock.Bronze), new Object[]{"CCC", "CCC", "CCC", Character.valueOf('C'), MinersItem.bronze});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersBlock.Chromite), new Object[]{"CCC", "CCC", "CCC", Character.valueOf('C'), MinersItem.chromite});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersBlock.Platinum), new Object[]{"CCC", "CCC", "CCC", Character.valueOf('C'), MinersItem.platinum});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersBlock.Amethyst), new Object[]{"CCC", "CCC", "CCC", Character.valueOf('C'), MinersItem.amethyst});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersBlock.Jade), new Object[]{"CCC", "CCC", "CCC", Character.valueOf('C'), MinersItem.jade});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersBlock.Opal), new Object[]{"CCC", "CCC", "CCC", Character.valueOf('C'), MinersItem.opal});
      var10000 = gr;
      GameRegistry.addShapelessRecipe(new ItemStack(MinersItem.gypsum, 9), new Object[]{MinersBlock.GypsumBlock});
      var10000 = gr;
      GameRegistry.addShapelessRecipe(new ItemStack(MinersItem.bauxite, 9), new Object[]{MinersBlock.Bauxite});
      var10000 = gr;
      GameRegistry.addShapelessRecipe(new ItemStack(MinersItem.chromite, 9), new Object[]{MinersBlock.Chromite});
      var10000 = gr;
      GameRegistry.addShapelessRecipe(new ItemStack(MinersItem.fluorite, 9), new Object[]{MinersBlock.Fluorite});
      var10000 = gr;
      GameRegistry.addShapelessRecipe(new ItemStack(MinersItem.lead, 9), new Object[]{MinersBlock.Lead});
      var10000 = gr;
      GameRegistry.addShapelessRecipe(new ItemStack(MinersItem.Isilver, 9), new Object[]{MinersBlock.Silver});
      var10000 = gr;
      GameRegistry.addShapelessRecipe(new ItemStack(MinersItem.bronze, 9), new Object[]{MinersBlock.Bronze});
      var10000 = gr;
      GameRegistry.addShapelessRecipe(new ItemStack(MinersItem.platinum, 9), new Object[]{MinersBlock.Platinum});
      var10000 = gr;
      GameRegistry.addShapelessRecipe(new ItemStack(MinersItem.amethyst, 9), new Object[]{MinersBlock.Amethyst});
      var10000 = gr;
      GameRegistry.addShapelessRecipe(new ItemStack(MinersItem.jade, 9), new Object[]{MinersBlock.Jade});
      var10000 = gr;
      GameRegistry.addShapelessRecipe(new ItemStack(MinersItem.opal, 9), new Object[]{MinersBlock.Opal});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.bronzedust, 1), new Object[]{" CE", Character.valueOf('C'), MinersItem.tindust, Character.valueOf('E'), MinersItem.copperdust});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Sbauxite, 1), new Object[]{" C ", " C ", " E ", Character.valueOf('C'), MinersItem.bauxite, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Schromite, 1), new Object[]{" C ", " C ", " E ", Character.valueOf('C'), MinersItem.chromite, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Sfluorite, 1), new Object[]{" C ", " C ", " E ", Character.valueOf('C'), MinersItem.fluorite, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Slead, 1), new Object[]{" C ", " C ", " E ", Character.valueOf('C'), MinersItem.lead, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Ssilver, 1), new Object[]{" C ", " C ", " E ", Character.valueOf('C'), MinersItem.Isilver, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Sbronze, 1), new Object[]{" C ", " C ", " E ", Character.valueOf('C'), MinersItem.bronze, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Splatinum, 1), new Object[]{" C ", " C ", " E ", Character.valueOf('C'), MinersItem.platinum, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Samethyst, 1), new Object[]{" C ", " C ", " E ", Character.valueOf('C'), MinersItem.amethyst, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Sjade, 1), new Object[]{" C ", " C ", " E ", Character.valueOf('C'), MinersItem.jade, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Sopal, 1), new Object[]{" C ", " C ", " E ", Character.valueOf('C'), MinersItem.opal, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Pbauxite, 1), new Object[]{"CCC", " E ", " E ", Character.valueOf('C'), MinersItem.bauxite, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Pchromite, 1), new Object[]{"CCC", " E ", " E ", Character.valueOf('C'), MinersItem.chromite, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Pfluorite, 1), new Object[]{"CCC", " E ", " E ", Character.valueOf('C'), MinersItem.fluorite, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Plead, 1), new Object[]{"CCC", " E ", " E ", Character.valueOf('C'), MinersItem.lead, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Psilver, 1), new Object[]{"CCC", " E ", " E ", Character.valueOf('C'), MinersItem.Isilver, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Pbronze, 1), new Object[]{"CCC", " E ", " E ", Character.valueOf('C'), MinersItem.bronze, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Pplatinum, 1), new Object[]{"CCC", " E ", " E ", Character.valueOf('C'), MinersItem.platinum, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Pamethyst, 1), new Object[]{"CCC", " E ", " E ", Character.valueOf('C'), MinersItem.amethyst, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Pjade, 1), new Object[]{"CCC", " E ", " E ", Character.valueOf('C'), MinersItem.jade, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Popal, 1), new Object[]{"CCC", " E ", " E ", Character.valueOf('C'), MinersItem.opal, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Shbauxite, 1), new Object[]{" C ", " E ", " E ", Character.valueOf('C'), MinersItem.bauxite, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Shchromite, 1), new Object[]{" C ", " E ", " E ", Character.valueOf('C'), MinersItem.chromite, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Shfluorite, 1), new Object[]{" C ", " E ", " E ", Character.valueOf('C'), MinersItem.fluorite, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Shlead, 1), new Object[]{" C ", " E ", " E ", Character.valueOf('C'), MinersItem.lead, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Shsilver, 1), new Object[]{" C ", " E ", " E ", Character.valueOf('C'), MinersItem.Isilver, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Shbronze, 1), new Object[]{" C ", " E ", " E ", Character.valueOf('C'), MinersItem.bronze, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Shplatinum, 1), new Object[]{" C ", " E ", " E ", Character.valueOf('C'), MinersItem.platinum, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Shamethyst, 1), new Object[]{" C ", " E ", " E ", Character.valueOf('C'), MinersItem.amethyst, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Shjade, 1), new Object[]{" C ", " E ", " E ", Character.valueOf('C'), MinersItem.jade, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Shopal, 1), new Object[]{" C ", " E ", " E ", Character.valueOf('C'), MinersItem.opal, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Abauxite, 1), new Object[]{"CC ", "CE ", " E ", Character.valueOf('C'), MinersItem.bauxite, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Achromite, 1), new Object[]{"CC ", "CE ", " E ", Character.valueOf('C'), MinersItem.chromite, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Afluorite, 1), new Object[]{"CC ", "CE ", " E ", Character.valueOf('C'), MinersItem.fluorite, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Alead, 1), new Object[]{"CC ", "CE ", " E ", Character.valueOf('C'), MinersItem.lead, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Asilver, 1), new Object[]{"CC ", "CE ", " E ", Character.valueOf('C'), MinersItem.Isilver, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Abronze, 1), new Object[]{"CC ", "CE ", " E ", Character.valueOf('C'), MinersItem.bronze, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Aplatinum, 1), new Object[]{"CC ", "CE ", " E ", Character.valueOf('C'), MinersItem.platinum, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Aamethyst, 1), new Object[]{"CC ", "CE ", " E ", Character.valueOf('C'), MinersItem.amethyst, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Ajade, 1), new Object[]{"CC ", "CE ", " E ", Character.valueOf('C'), MinersItem.jade, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Aopal, 1), new Object[]{"CC ", "CE ", " E ", Character.valueOf('C'), MinersItem.opal, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Hbauxite, 1), new Object[]{"CC ", " E ", " E ", Character.valueOf('C'), MinersItem.bauxite, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Hchromite, 1), new Object[]{"CC ", " E ", " E ", Character.valueOf('C'), MinersItem.chromite, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Hfluorite, 1), new Object[]{"CC ", " E ", " E ", Character.valueOf('C'), MinersItem.fluorite, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Hlead, 1), new Object[]{"CC ", " E ", " E ", Character.valueOf('C'), MinersItem.lead, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Hsilver, 1), new Object[]{"CC ", " E ", " E ", Character.valueOf('C'), MinersItem.Isilver, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Hbronze, 1), new Object[]{"CC ", " E ", " E ", Character.valueOf('C'), MinersItem.bronze, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Hplatinum, 1), new Object[]{"CC ", " E ", " E ", Character.valueOf('C'), MinersItem.platinum, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Hamethyst, 1), new Object[]{"CC ", " E ", " E ", Character.valueOf('C'), MinersItem.amethyst, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Hjade, 1), new Object[]{"CC ", " E ", " E ", Character.valueOf('C'), MinersItem.jade, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersItem.Hopal, 1), new Object[]{"CC ", " E ", " E ", Character.valueOf('C'), MinersItem.opal, Character.valueOf('E'), Items.field_151055_y});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.BauxiteHead), new Object[]{"CCC", "C C", "   ", Character.valueOf('C'), MinersItem.bauxite});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.BauxiteHead), new Object[]{"   ", "CCC", "C C", Character.valueOf('C'), MinersItem.bauxite});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.BauxitePlate), new Object[]{"C C", "CCC", "CCC", Character.valueOf('C'), MinersItem.bauxite});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.BauxiteLegs), new Object[]{"CCC", "C C", "C C", Character.valueOf('C'), MinersItem.bauxite});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.BauxiteBoots), new Object[]{"   ", "C C", "C C", Character.valueOf('C'), MinersItem.bauxite});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.ChromiteHead), new Object[]{"CCC", "C C", "   ", Character.valueOf('C'), MinersItem.chromite});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.ChromiteHead), new Object[]{"   ", "CCC", "C C", Character.valueOf('C'), MinersItem.chromite});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.ChromitePlate), new Object[]{"C C", "CCC", "CCC", Character.valueOf('C'), MinersItem.chromite});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.ChromiteLegs), new Object[]{"CCC", "C C", "C C", Character.valueOf('C'), MinersItem.chromite});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.ChromiteBoots), new Object[]{"   ", "C C", "C C", Character.valueOf('C'), MinersItem.chromite});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.FluoriteHead), new Object[]{"CCC", "C C", "   ", Character.valueOf('C'), MinersItem.fluorite});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.FluoriteHead), new Object[]{"   ", "CCC", "C C", Character.valueOf('C'), MinersItem.fluorite});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.FluoritePlate), new Object[]{"C C", "CCC", "CCC", Character.valueOf('C'), MinersItem.fluorite});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.FluoriteLegs), new Object[]{"CCC", "C C", "C C", Character.valueOf('C'), MinersItem.fluorite});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.FluoriteBoots), new Object[]{"   ", "C C", "C C", Character.valueOf('C'), MinersItem.fluorite});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.LeadHead), new Object[]{"CCC", "C C", "   ", Character.valueOf('C'), MinersItem.lead});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.LeadHead), new Object[]{"   ", "CCC", "C C", Character.valueOf('C'), MinersItem.lead});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.LeadPlate), new Object[]{"C C", "CCC", "CCC", Character.valueOf('C'), MinersItem.lead});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.LeadLegs), new Object[]{"CCC", "C C", "C C", Character.valueOf('C'), MinersItem.lead});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.LeadBoots), new Object[]{"   ", "C C", "C C", Character.valueOf('C'), MinersItem.lead});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.BronzeHead), new Object[]{"CCC", "C C", "   ", Character.valueOf('C'), MinersItem.bronze});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.BronzeHead), new Object[]{"   ", "CCC", "C C", Character.valueOf('C'), MinersItem.bronze});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.BronzePlate), new Object[]{"C C", "CCC", "CCC", Character.valueOf('C'), MinersItem.bronze});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.BronzeLegs), new Object[]{"CCC", "C C", "C C", Character.valueOf('C'), MinersItem.bronze});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.BronzeBoots), new Object[]{"   ", "C C", "C C", Character.valueOf('C'), MinersItem.bronze});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.SilverHead), new Object[]{"CCC", "C C", "   ", Character.valueOf('C'), MinersItem.Isilver});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.SilverHead), new Object[]{"   ", "CCC", "C C", Character.valueOf('C'), MinersItem.Isilver});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.SilverPlate), new Object[]{"C C", "CCC", "CCC", Character.valueOf('C'), MinersItem.Isilver});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.SilverLegs), new Object[]{"CCC", "C C", "C C", Character.valueOf('C'), MinersItem.Isilver});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.SilverBoots), new Object[]{"   ", "C C", "C C", Character.valueOf('C'), MinersItem.Isilver});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.PlatinumHead), new Object[]{"CCC", "C C", "   ", Character.valueOf('C'), MinersItem.platinum});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.PlatinumHead), new Object[]{"   ", "CCC", "C C", Character.valueOf('C'), MinersItem.platinum});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.PlatinumPlate), new Object[]{"C C", "CCC", "CCC", Character.valueOf('C'), MinersItem.platinum});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.PlatinumLegs), new Object[]{"CCC", "C C", "C C", Character.valueOf('C'), MinersItem.platinum});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.PlatinumBoots), new Object[]{"   ", "C C", "C C", Character.valueOf('C'), MinersItem.platinum});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.JadeHead), new Object[]{"CCC", "C C", "   ", Character.valueOf('C'), MinersItem.jade});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.JadeHead), new Object[]{"   ", "CCC", "C C", Character.valueOf('C'), MinersItem.jade});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.JadePlate), new Object[]{"C C", "CCC", "CCC", Character.valueOf('C'), MinersItem.jade});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.JadeLegs), new Object[]{"CCC", "C C", "C C", Character.valueOf('C'), MinersItem.jade});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.JadeBoots), new Object[]{"   ", "C C", "C C", Character.valueOf('C'), MinersItem.jade});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.AmethystHead), new Object[]{"CCC", "C C", "   ", Character.valueOf('C'), MinersItem.amethyst});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.AmethystHead), new Object[]{"   ", "CCC", "C C", Character.valueOf('C'), MinersItem.amethyst});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.AmethystPlate), new Object[]{"C C", "CCC", "CCC", Character.valueOf('C'), MinersItem.amethyst});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.AmethystLegs), new Object[]{"CCC", "C C", "C C", Character.valueOf('C'), MinersItem.amethyst});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.AmethystBoots), new Object[]{"   ", "C C", "C C", Character.valueOf('C'), MinersItem.amethyst});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.OpalHead), new Object[]{"CCC", "C C", "   ", Character.valueOf('C'), MinersItem.opal});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.OpalHead), new Object[]{"   ", "CCC", "C C", Character.valueOf('C'), MinersItem.opal});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.OpalPlate), new Object[]{"C C", "CCC", "CCC", Character.valueOf('C'), MinersItem.opal});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.OpalLegs), new Object[]{"CCC", "C C", "C C", Character.valueOf('C'), MinersItem.opal});
      var10000 = gr;
      GameRegistry.addRecipe(new ItemStack(MinersArmor.OpalBoots), new Object[]{"   ", "C C", "C C", Character.valueOf('C'), MinersItem.opal});
      var10000 = gr;
      GameRegistry.addSmelting(MinersBlock.oreGypsum, new ItemStack(MinersItem.gypsum, 1), 0.5F);
      var10000 = gr;
      GameRegistry.addSmelting(MinersItem.bronzedust, new ItemStack(MinersItem.bronze, 1), 0.5F);
      var10000 = gr;
      GameRegistry.addSmelting(MinersBlock.oreBauxite, new ItemStack(MinersItem.bauxite, 1), 0.5F);
      var10000 = gr;
      GameRegistry.addSmelting(MinersBlock.oreChromite, new ItemStack(MinersItem.chromite, 1), 0.5F);
      var10000 = gr;
      GameRegistry.addSmelting(MinersBlock.oreFluorite, new ItemStack(MinersItem.fluorite, 1), 0.5F);
      var10000 = gr;
      GameRegistry.addSmelting(MinersBlock.oreLead, new ItemStack(MinersItem.lead, 1), 0.5F);
      var10000 = gr;
      GameRegistry.addSmelting(MinersBlock.oreSilver, new ItemStack(MinersItem.Isilver, 1), 0.5F);
      var10000 = gr;
      GameRegistry.addSmelting(MinersBlock.oreCopper, new ItemStack(MinersItem.copperdust, 1), 0.5F);
      var10000 = gr;
      GameRegistry.addSmelting(MinersBlock.oreTin, new ItemStack(MinersItem.tindust, 1), 0.5F);
      var10000 = gr;
      GameRegistry.addSmelting(MinersBlock.orePlatinum, new ItemStack(MinersItem.platinum, 1), 0.5F);
      var10000 = gr;
      GameRegistry.addSmelting(MinersBlock.oreAmethyst, new ItemStack(MinersItem.amethyst, 1), 0.5F);
      var10000 = gr;
      GameRegistry.addSmelting(MinersBlock.oreJade, new ItemStack(MinersItem.jade, 1), 0.5F);
   }
   // Wow thats super big, but is it good? ---wurozaye
   */
   
   public static void addRecipes() {
    GameRegistry.addRecipe(new ItemStack(MinersDimension.PortalIgniter, 1), 
        " C ", "AEA", 
        'C', Items.coal, 'E', Items.ender_pearl, 'A', Items.gold_ingot);
    
    Block[] oreBlocks = {
        MinersBlock.GypsumBlock, MinersBlock.Bauxite, MinersBlock.Fluorite,
        MinersBlock.Lead, MinersBlock.Silver, MinersBlock.Bronze,
        MinersBlock.Chromite, MinersBlock.Platinum, MinersBlock.Amethyst,
        MinersBlock.Jade, MinersBlock.Opal
    };
    
    Item[] oreItems = {
        MinersItem.gypsum, MinersItem.bauxite, MinersItem.fluorite,
        MinersItem.lead, MinersItem.Isilver, MinersItem.bronze,
        MinersItem.chromite, MinersItem.platinum, MinersItem.amethyst,
        MinersItem.jade, MinersItem.opal
    };
    
    for (int i = 0; i < oreBlocks.length; i++) {
        GameRegistry.addRecipe(new ItemStack(oreBlocks[i]), 
            "CCC", "CCC", "CCC", 'C', oreItems[i]);
        GameRegistry.addShapelessRecipe(new ItemStack(oreItems[i], 9), oreBlocks[i]);
    }
    
    GameRegistry.addRecipe(new ItemStack(MinersItem.bronzedust, 1), 
        " CE", 'C', MinersItem.tindust, 'E', MinersItem.copperdust);
    
    Item[] toolMaterials = {
        MinersItem.bauxite, MinersItem.chromite, MinersItem.fluorite,
        MinersItem.lead, MinersItem.Isilver, MinersItem.bronze,
        MinersItem.platinum, MinersItem.amethyst, MinersItem.jade, MinersItem.opal
    };
    
    Item[][] toolItems = {
        {MinersItem.Sbauxite, MinersItem.Pbauxite, MinersItem.Shbauxite, MinersItem.Abauxite, MinersItem.Hbauxite},
        {MinersItem.Schromite, MinersItem.Pchromite, MinersItem.Shchromite, MinersItem.Achromite, MinersItem.Hchromite},
        {MinersItem.Sfluorite, MinersItem.Pfluorite, MinersItem.Shfluorite, MinersItem.Afluorite, MinersItem.Hfluorite},
        {MinersItem.Slead, MinersItem.Plead, MinersItem.Shlead, MinersItem.Alead, MinersItem.Hlead},
        {MinersItem.Ssilver, MinersItem.Psilver, MinersItem.Shsilver, MinersItem.Asilver, MinersItem.Hsilver},
        {MinersItem.Sbronze, MinersItem.Pbronze, MinersItem.Shbronze, MinersItem.Abronze, MinersItem.Hbronze},
        {MinersItem.Splatinum, MinersItem.Pplatinum, MinersItem.Shplatinum, MinersItem.Aplatinum, MinersItem.Hplatinum},
        {MinersItem.Samethyst, MinersItem.Pamethyst, MinersItem.Shamethyst, MinersItem.Aamethyst, MinersItem.Hamethyst},
        {MinersItem.Sjade, MinersItem.Pjade, MinersItem.Shjade, MinersItem.Ajade, MinersItem.Hjade},
        {MinersItem.Sopal, MinersItem.Popal, MinersItem.Shopal, MinersItem.Aopal, MinersItem.Hopal}
    };
    
    String[] toolPatterns = {
        " C ", " C ", " E ",
        "CCC", " E ", " E ",
        " C ", " E ", " E ",
        "CC ", "CE ", " E ",
        "CC ", " E ", " E "
    };
    
    for (int i = 0; i < toolMaterials.length; i++) {
        Item material = toolMaterials[i];
        Item[] tools = toolItems[i];
        for (int j = 0; j < 5; j++) {
            String[] pattern = new String[3];
            for (int k = 0; k < 3; k++) {
                pattern[k] = toolPatterns[j * 3 + k];
            }
            GameRegistry.addRecipe(new ItemStack(tools[j], 1),
                pattern[0], pattern[1], pattern[2],
                'C', material, 'E', Items.stick);
        }
    }
    
    Item[][] armorMaterials = {
        {MinersArmor.BauxiteHead, MinersArmor.BauxitePlate, MinersArmor.BauxiteLegs, MinersArmor.BauxiteBoots},
        {MinersArmor.ChromiteHead, MinersArmor.ChromitePlate, MinersArmor.ChromiteLegs, MinersArmor.ChromiteBoots},
        {MinersArmor.FluoriteHead, MinersArmor.FluoritePlate, MinersArmor.FluoriteLegs, MinersArmor.FluoriteBoots},
        {MinersArmor.LeadHead, MinersArmor.LeadPlate, MinersArmor.LeadLegs, MinersArmor.LeadBoots},
        {MinersArmor.SilverHead, MinersArmor.SilverPlate, MinersArmor.SilverLegs, MinersArmor.SilverBoots},
        {MinersArmor.BronzeHead, MinersArmor.BronzePlate, MinersArmor.BronzeLegs, MinersArmor.BronzeBoots},
        {MinersArmor.PlatinumHead, MinersArmor.PlatinumPlate, MinersArmor.PlatinumLegs, MinersArmor.PlatinumBoots},
        {MinersArmor.AmethystHead, MinersArmor.AmethystPlate, MinersArmor.AmethystLegs, MinersArmor.AmethystBoots},
        {MinersArmor.JadeHead, MinersArmor.JadePlate, MinersArmor.JadeLegs, MinersArmor.JadeBoots},
        {MinersArmor.OpalHead, MinersArmor.OpalPlate, MinersArmor.OpalLegs, MinersArmor.OpalBoots}
    };
    
    Item[] armorItems = {
        MinersItem.bauxite, MinersItem.chromite, MinersItem.fluorite,
        MinersItem.lead, MinersItem.Isilver, MinersItem.bronze,
        MinersItem.platinum, MinersItem.amethyst, MinersItem.jade, MinersItem.opal
    };
    
    String[][] armorPatterns = {
        {"CCC", "C C", "   "},
        {"   ", "CCC", "C C"},
        {"C C", "CCC", "CCC"},
        {"CCC", "C C", "C C"},
        {"   ", "C C", "C C"}
    };
    
    for (int i = 0; i < armorMaterials.length; i++) {
        Item[] armorSet = armorMaterials[i];
        Item material = armorItems[i];
        for (int j = 0; j < 4; j++) {
            GameRegistry.addRecipe(new ItemStack(armorSet[j], 1),
                armorPatterns[j][0], armorPatterns[j][1], armorPatterns[j][2],
                'C', material);
        }
        GameRegistry.addRecipe(new ItemStack(armorSet[0], 1),
            armorPatterns[4][0], armorPatterns[4][1], armorPatterns[4][2],
            'C', material);
    }
    
    GameRegistry.addSmelting(MinersBlock.oreGypsum, new ItemStack(MinersItem.gypsum, 1), 0.5F);
    GameRegistry.addSmelting(MinersItem.bronzedust, new ItemStack(MinersItem.bronze, 1), 0.5F);
    GameRegistry.addSmelting(MinersBlock.oreBauxite, new ItemStack(MinersItem.bauxite, 1), 0.5F);
    GameRegistry.addSmelting(MinersBlock.oreChromite, new ItemStack(MinersItem.chromite, 1), 0.5F);
    GameRegistry.addSmelting(MinersBlock.oreFluorite, new ItemStack(MinersItem.fluorite, 1), 0.5F);
    GameRegistry.addSmelting(MinersBlock.oreLead, new ItemStack(MinersItem.lead, 1), 0.5F);
    GameRegistry.addSmelting(MinersBlock.oreSilver, new ItemStack(MinersItem.Isilver, 1), 0.5F);
    GameRegistry.addSmelting(MinersBlock.oreCopper, new ItemStack(MinersItem.copperdust, 1), 0.5F);
    GameRegistry.addSmelting(MinersBlock.oreTin, new ItemStack(MinersItem.tindust, 1), 0.5F);
    GameRegistry.addSmelting(MinersBlock.orePlatinum, new ItemStack(MinersItem.platinum, 1), 0.5F);
    GameRegistry.addSmelting(MinersBlock.oreAmethyst, new ItemStack(MinersItem.amethyst, 1), 0.5F);
    GameRegistry.addSmelting(MinersBlock.oreJade, new ItemStack(MinersItem.jade, 1), 0.5F);
}
}
