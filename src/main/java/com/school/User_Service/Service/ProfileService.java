package com.school.User_Service.Service;

import com.school.User_Service.Dto.UserEvent;
import com.school.User_Service.Entity.*;
import com.school.User_Service.Repository.ProfileRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProfileService {
    private final ProfileRepository profileRepository;
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

    @Transactional
    public Profile createProfile(UserEvent event) { // Changé : Accepte 1 argument (UserEvent)
        log.info("Vérification DTO reçu -> Matricule: {}, Niveau: {}", event.getMatricule(), event.getNiveau());
        Profile profile;
        UserRole role = UserRole.valueOf(event.getRole());

        // 1. Création de l'instance spécifique avec ses champs propres
        if (role == UserRole.ROLE_ETUDIANT) {
            Etudiant etudiant = new Etudiant();
            etudiant.setMatricule(event.getMatricule());
            etudiant.setNiveau(event.getNiveau());

            // Conversion de la date si présente
            if (event.getDateNaissance() != null && !event.getDateNaissance().isEmpty()) {
                try {
                    etudiant.setDateNaissance(dateFormat.parse(event.getDateNaissance()));
                } catch (Exception e) {
                    log.error("Format de date invalide : {}", event.getDateNaissance());
                }
            }
            profile = etudiant;

        } else if (role == UserRole.ROLE_PARENT) {
            Parent parent = new Parent();
            parent.setProfession(event.getProfession());
            parent.setPhone(event.getPhone());
            parent.setEnfantsIds(event.getEnfantsIds());
            profile = parent;

        } else {
            Personnel personnel = new Personnel();
            // Utilise le poste envoyé ou déduit du rôle
            personnel.setPoste(event.getPoste() != null ? event.getPoste() : role.name().replace("ROLE_", ""));
            profile = personnel;
        }

        // 2. Remplissage des champs communs (hérités de Profile)
        profile.setUserId(event.getUserId());
        profile.setRole(role);
        profile.setNom(event.getNom());
        profile.setPrenom(event.getPrenom());
        profile.setEmail(event.getEmail());

        log.info("💾 Sauvegarde du profil pour : {} ({})", event.getEmail(), role);
        return profileRepository.save(profile);
    }

    public Profile getProfile(Long userId) {
        return profileRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Profil non trouvé pour l'ID: " + userId));
    }
}