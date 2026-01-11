package com.example.examplemod.client.renderer;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.Zejli;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.resources.ResourceLocation;

// On utilise HumanoidMobRenderer car on va utiliser le modèle du joueur/zombie temporairement
public class ZejliRenderer extends HumanoidMobRenderer<Zejli, HumanoidModel<Zejli>> {

    public ZejliRenderer(EntityRendererProvider.Context context) {
        // On charge le modèle du ZOMBIE par défaut
        super(context, new HumanoidModel<>(context.bakeLayer(ModelLayers.ZOMBIE)), 0.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(Zejli entity) {
        // Le jeu va chercher l'image ici. Tu devras créer cette image !
        return new ResourceLocation(ExampleMod.MODID, "textures/entity/zejli.png");
    }
}