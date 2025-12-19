package com.school.User_Service.Entity;

import jakarta.persistence.Entity;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Data
@EqualsAndHashCode(callSuper = true)
public class Personnel extends Profile{
    private String poste; // Pour Surveillant, Directeur, Admin
}
