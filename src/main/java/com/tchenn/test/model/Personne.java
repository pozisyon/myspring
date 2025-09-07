package com.tchenn.test.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
public class Personne {
    @Setter
    @Getter
    @Id
    private Long id;
    private String nom;
    private String prenom;
    private int age;

}
