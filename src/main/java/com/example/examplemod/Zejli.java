package com.example.examplemod;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster; // On étend Monster pour qu'il soit hostile
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import com.example.examplemod.util.MistralHelper;

public class Zejli extends Monster {

    public Zejli(EntityType<? extends Monster> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    // Ici, on définit l'Intelligence Artificielle (les buts)
    @Override
    protected void registerGoals() {
        // Priorité 1 : Flotter si on tombe dans l'eau (sinon il coule et meurt)
        this.goalSelector.addGoal(1, new FloatGoal(this));

        // Priorité 2 : Attaquer au corps à corps (vitesse 1.0)
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.0D, true));

        // Priorité 3 : Se balader au hasard
        this.goalSelector.addGoal(3, new WaterAvoidingRandomStrollGoal(this, 1.0D));

        // Priorité 4 : Regarder autour de soi
        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));

        // Cibles : Attaquer les joueurs !
        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    // Ici, on définit les statistiques (Vie, Vitesse, Dégâts)
    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 20.0D) // 10 coeurs
                .add(Attributes.MOVEMENT_SPEED, 0.15D) // Vitesse standard
                .add(Attributes.ATTACK_DAMAGE, 5.0D); // 2.5 coeurs de dégâts
    }

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        // On vérifie que c'est bien la main principale et qu'on est côté Serveur (pour éviter de lancer la requête 2 fois)
        if (hand == InteractionHand.MAIN_HAND && !this.level().isClientSide) {

            // Message d'attente
            player.sendSystemMessage(Component.literal("§7Le Zejli vous écoute..."));

            // On appelle Mistral
            MistralHelper.askMistral(player, "raconte une blague");

            return InteractionResult.SUCCESS;
        }
        return super.mobInteract(player, hand);
    }
}