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

     public Long getId() {
        return id;
     }

     public void setId(Long id) {
        this.id = id;
     }

     public String getPrenom() {
        return prenom;
     }

     public void setPrenom(String prenom) {
        this.prenom = prenom;
     }

     public String getEmail() {
        return email;
     }

     public void setEmail(String email) {
        this.email = email;
     }

     public LocalDate getDateNaissance() {
        return dateNaissance;
     }

     public void setDateNaissance(LocalDate dateNaissance) {
        this.dateNaissance = dateNaissance;
     }

     public String getSexe() {
        return sexe;
     }

     public void setSexe(String sexe) {
        this.sexe = sexe;
     }

     public String getNumero() {
        return numero;
     }

     public void setNumero(String numero) {
        this.numero = numero;
     }

     public String getMotDePasse() {
        return motDePasse;
     }

     public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
     }
     
}
