package com.groupe24.model;


import jakarta.persistence.*;

@Entity
@Table(name = "users")


public class Users {  
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY )
     private Long id;
}
