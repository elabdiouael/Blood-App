package com.diagblood.api.entity.user;

import com.diagblood.api.entity.medical.DossierMedical;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.locationtech.jts.geom.Point;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "donneurs")
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Donneur extends Utilisateur {

    @Column(name = "groupe_sanguin", length = 3)
    private String groupeSanguin; //

    @Column(columnDefinition = "geometry(Point,4326)")
    private Point localisationGPS; //

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "dernier_don")
    private Date dernierDon; //

    @Column(name = "points_experience")
    private int pointsExperience = 0; //

    @Column(name = "rang_gamification")
    private String rangGamification = "Novice"; //

    @Column(name = "is_disponible")
    private boolean isDisponible = true; //

    // Le donneur possède un ou plusieurs dossiers médicaux (Composition)
    @OneToMany(mappedBy = "donneur", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DossierMedical> dossiersMedicaux;
}