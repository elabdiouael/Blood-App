package com.diagblood.api.entity.core;

import com.diagblood.api.entity.user.Donneur;
import jakarta.persistence.*;
import lombok.*;
import java.util.Date;
import java.util.UUID;

@Entity
@Table(name = "alertes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Alerte {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id; //

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "timestamp_envoi", nullable = false)
    private Date timestampEnvoi; //

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutAlerte statut; //

    // Liée à une urgence spécifique
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "urgence_id", nullable = false)
    private Urgence urgence;

    // Cible un donneur spécifique
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "donneur_id", nullable = false)
    private Donneur donneur;

    public enum StatutAlerte {
        ENVOYEE, ACCEPTEE, EXPIREE //
    }
}