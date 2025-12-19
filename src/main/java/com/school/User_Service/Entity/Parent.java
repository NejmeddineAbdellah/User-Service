package com.school.User_Service.Entity;


import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Data
@EqualsAndHashCode(callSuper = true)
public class Parent extends Profile{

    private String profession;
    private String Phone;

    @ElementCollection
    private Set<Long> enfantsIds = new java.util.HashSet<>();
}
