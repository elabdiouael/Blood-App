package com.diagblood.api.entity.core;

import jakarta.persistence.*;
import lombok.*;
import org.locationtech.jts.geom.Point;
import java.util.UUID;

@Entity
@Table(name = "hopitaux")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Hopital {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id; //

    @Column(nullable = false)
    private String nom; //

    // Utilisation de PostGIS (SRID 4326 = format GPS standard WGS84)
    @Column(columnDefinition = "geometry(Point,4326)", nullable = false)
    private Point localisationGPS; //

    @Column(nullable = false)
    private boolean isPartenaireSwap; //

    // Relation avec l'inventaire : L'hôpital possède un inventaire
    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "inventaire_id", referencedColumnName = "id")
    private Inventaire inventaire;
}