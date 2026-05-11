package com.diagblood.api.entity.medical;

import com.diagblood.api.entity.user.Donneur;
import jakarta.persistence.*;
import lombok.*;
import java.util.Date;
import java.util.UUID;

@Entity
@Table(name = "dossiers_medicaux")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DossierMedical {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id; //

    @Column(name = "taux_hemoglobine")
    private float tauxHemoglobine; //

    @Column(name = "tension_arterielle")
    private float tensionArterielle; //

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "date_analyse")
    private Date dateAnalyse; //

    // Appartient à un donneur
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "donneur_id", nullable = false)
    private Donneur donneur;
}