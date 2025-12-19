package com.school.User_Service.Service;

import com.school.User_Service.Dto.UserEvent;
import com.school.User_Service.Service.ProfileService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j // Génère automatiquement un logger pour la console
public class UserEventListener {

    private final ProfileService profileService;

    @RabbitListener(queues = "RabbitMQConfig.QUEUE")
    public void handleUserRegistration(UserEvent event) {
        log.info("📥 Message reçu de RabbitMQ pour l'email : {}", event.getEmail());
        log.info("Rôle détecté : {}", event.getRole());

        try {
            // On appelle le service pour créer le profil (Etudiant, Parent ou Personnel)
            profileService.createProfile(event);

            log.info("✅ Profil créé avec succès pour l'utilisateur ID: {}", event.getUserId());
        } catch (Exception e) {
            log.error("❌ Erreur lors de la création du profil pour {}: {}", event.getEmail(), e.getMessage());
            // Optionnel : tu peux jeter l'exception pour que RabbitMQ réessaie (Retry)
            throw e;
        }
    }
}