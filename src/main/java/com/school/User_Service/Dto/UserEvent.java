package com.school.User_Service.Dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserEvent {
    private Long userId;
    private String role;
    private String email;
    private String nom;
    private String prenom;

    // Champs Étudiant
    private String matricule;
    private String niveau;
    private String dateNaissance;

    // Champs Parent
    private String profession;
    private String phone;
    private Set<Long> enfantsIds; // Liste des IDs des enfants

    // Champs Personnel (Directeur, Surveillant...)
    private String poste;
}