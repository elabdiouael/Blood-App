package com.diagblood.api.entity.medical;

import com.diagblood.api.entity.core.Hopital;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "inventaires")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Inventaire {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id; //

    // Relation avec Hôpital (Composition)
    @OneToOne(mappedBy = "inventaire")
    private Hopital hopital;

    // L'inventaire contient plusieurs poches de sang (Agrégation)
    @OneToMany(mappedBy = "inventaire", cascade = CascadeType.ALL)
    private List<PocheSang> pochesSang;
}