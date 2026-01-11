package com.example.examplemod.util;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.concurrent.CompletableFuture;

public class MistralHelper {

    // ⚠️ ATTENTION : Ne partage jamais ton code si ta vraie clé est écrite ici !
    private static final String API_KEY = System.getenv("MISTRAL_API_KEY");
    private static final String URL = "https://api.mistral.ai/v1/chat/completions";

    public static void askMistral(Player player, String question) {
        // On lance ça dans un thread séparé pour ne pas figer le jeu
        CompletableFuture.runAsync(() -> {
            try {
                // 1. Préparer le JSON (le message qu'on envoie)
                JsonObject json = new JsonObject();
                json.addProperty("model", "devstral-medium-latest"); // Modèle rapide et pas cher

                JsonArray messages = new JsonArray();
                JsonObject msg = new JsonObject();
                msg.addProperty("role", "user");
                msg.addProperty("content", "Tu es le Zejli un golem qui parle toujours des annexes en partiel et qui a fait un AVC: " + question);
                messages.add(msg);

                json.add("messages", messages);

                // 2. Préparer la requête HTTP
                HttpClient client = HttpClient.newHttpClient();
                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(URL))
                        .header("Content-Type", "application/json")
                        .header("Authorization", "Bearer " + API_KEY)
                        .POST(HttpRequest.BodyPublishers.ofString(json.toString()))
                        .build();

                // 3. Envoyer et attendre la réponse
                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

                // 4. Décoder la réponse (C'est du JSON)
                JsonObject responseJson = JsonParser.parseString(response.body()).getAsJsonObject();
                String reply = responseJson.getAsJsonArray("choices")
                        .get(0).getAsJsonObject()
                        .get("message").getAsJsonObject()
                        .get("content").getAsString();

                // 5. Envoyer la réponse au joueur (dans le chat)
                player.sendSystemMessage(Component.literal("§aLe Zejli : §f" + reply));

            } catch (Exception e) {
                e.printStackTrace();
                player.sendSystemMessage(Component.literal("§cLe gobelin n'arrive pas à réfléchir... (Erreur API)"));
            }
        });
    }
}