package com.example.demo;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "persons_01") // Specify table name
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increment strategy
    private long id ;// Primary key
    private String name ;
    private String email ;




}
