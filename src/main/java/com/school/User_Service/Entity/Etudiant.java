package com.school.User_Service.Entity;

import jakarta.persistence.Entity;
import lombok.*;

import java.util.Date;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = true)
public class Etudiant extends Profile{

    private String matricule;
    private String niveau;
    private Date dateNaissance;


}
