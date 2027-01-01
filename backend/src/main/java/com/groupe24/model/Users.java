package com.groupe24.model;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
@Table(name = "users")


public class Users {  
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY )
     private Long id;
     private String nom;
     private String prenom;

     @Column(unique = true)
     private String email;

     private LocalDate dateNaissance;
     private String sexe;

     @Column(unique = true)
     private String numero;

     private String motDePasse;
     public String getNom() {
        return nom;
     }

     public void setNom( String nom) {
        this.nom = nom;
     }
}
