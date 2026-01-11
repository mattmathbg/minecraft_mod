package com.example.examplemod;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.ForgeTier;
import net.minecraftforge.common.TierSortingRegistry;

import java.util.List;

public class ModToolTiers {
    // On définit ici notre matériau "EMERALD"
    public static final Tier EMERALD = new ForgeTier(
            3,                  // Level: Niveau de récolte (3 = comme le diamant)
            1500,               // Uses: Durabilité (nombre de coups)
            8.0F,               // Speed: Vitesse de minage
            3.0F,               // Damage: Dégâts bonus (s'ajoute aux dégâts de base)
            10,                 // Enchantment Value: Facilité à avoir de bons enchantements
            BlockTags.NEEDS_DIAMOND_TOOL, // Le tag des blocs qu'il peut casser
            () -> Ingredient.of(Items.EMERALD) // L'objet pour réparer l'outil dans l'enclume
    );
}