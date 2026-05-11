package com.diagblood.api.entity.user;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.UUID;

@Entity
@Table(name = "utilisateurs")
@Data
@NoArgsConstructor
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Utilisateur {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id; //

    @Column(nullable = false)
    private String nom; //

    @Column(unique = true, nullable = false)
    private String email; //

    private String telephone; //

    @Column(name = "password_hash", nullable = false)
    private String passwordHash; //
}