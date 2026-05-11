package com.diagblood.api.entity.core;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "urgences")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Urgence {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id; //

    @Column(name = "groupe_requis", nullable = false, length = 3)
    private String groupeRequis; //

    @Column(name = "quantite_demandee", nullable = false)
    private int quantiteDemandee; //

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutUrgence statut; //

    // L'hôpital qui déclare l'urgence
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hopital_id", nullable = false)
    private Hopital hopital;

    // L'urgence génère des alertes (Composition)
    @OneToMany(mappedBy = "urgence", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Alerte> alertes;

    public enum StatutUrgence {
        EN_ATTENTE, RESOLUE, ANNULEE //
    }
}