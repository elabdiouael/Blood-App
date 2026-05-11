package com.diagblood.api.entity.medical;

import io.hypersistence.utils.hibernate.type.json.JsonType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Type;
import java.util.Date;
import java.util.Map;

@Entity
@Table(name = "poches_sang")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PocheSang {

    @Id
    @Column(name = "rfid_code", updatable = false, nullable = false)
    private String rfidCode; // Identifiant unique lié à la puce RFID

    @Column(nullable = false, length = 3)
    private String groupeSanguin; //

    @Temporal(TemporalType.TIMESTAMP)
    @Column(nullable = false)
    private Date datePrelevement; //

    @Temporal(TemporalType.TIMESTAMP)
    @Column(nullable = false)
    private Date dateExpiration; //

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutPoche statut; // {DISPO, UTILISE, RESERVE_SWAP, EXPIRE}

    // --- LE CÔTÉ NOSQL (JSONB) ---
    // Parfait pour stocker les logs de température des frigos connectés (IoT)
    // sans avoir à créer une table séparée complexe.
    @Type(JsonType.class)
    @Column(columnDefinition = "jsonb", name = "historique_iot")
    private Map<String, Object> historiqueIot;

    // Relation: Contenu dans un inventaire (Agrégation)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "inventaire_id")
    private Inventaire inventaire;

    public enum StatutPoche {
        DISPO, UTILISE, RESERVE_SWAP, EXPIRE
    }
}