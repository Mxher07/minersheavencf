package moe.hinakusoft.minerheaven;

import moe.hinakusoft.minerheaven.MinersArmor;
import moe.hinakusoft.minerheaven.MinersBlock;
import moe.hinakusoft.minerheaven.MinersDimension;
import moe.hinakusoft.minerheaven.MinersItem;
import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.block.Block;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class ModCraftingManager {

    
   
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
    
    // Pattern indices per piece: helmet has two mirrored shapes,
    // chestplate/leggings/boots have one each.
    int[][] piecePatternIndices = {{0, 1}, {2}, {3}, {4}};
    for (int i = 0; i < armorMaterials.length; i++) {
        Item[] armorSet = armorMaterials[i];
        Item material = armorItems[i];
        for (int j = 0; j < armorSet.length; j++) {
            for (int patternIndex : piecePatternIndices[j]) {
                String[] pattern = armorPatterns[patternIndex];
                GameRegistry.addRecipe(new ItemStack(armorSet[j], 1),
                    pattern[0], pattern[1], pattern[2],
                    'C', material);
            }
        }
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
