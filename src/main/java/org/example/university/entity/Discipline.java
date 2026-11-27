package org.example.university.entity;


import jakarta.persistence.*;

import java.util.Set;

@Entity
@Table(name = "discipline")
public class Discipline {

    @Column(name = "id")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "description")
    private String description;

}
