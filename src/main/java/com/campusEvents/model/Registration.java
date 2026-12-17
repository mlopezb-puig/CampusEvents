package com.campusEvents.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Registration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private LocalDate registrationDate;

    @Enumerated(EnumType.STRING)
    private Status status;

    public enum Status {
        REGISTRED,
        CANCELLED,
        ATTENDED
    }
}
