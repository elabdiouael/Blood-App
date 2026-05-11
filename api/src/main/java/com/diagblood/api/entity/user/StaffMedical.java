package com.diagblood.api.entity.user;

import com.diagblood.api.entity.core.Hopital;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "staff_medical")
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class StaffMedical extends Utilisateur {

    @Column(nullable = false, unique = true)
    private String matricule; //

    // Le staff travaille pour un hôpital
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hopital_id")
    private Hopital hopital;
}