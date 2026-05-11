package com.diagblood.api.repository;

import com.diagblood.api.entity.medical.PocheSang;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface PocheSangRepository extends JpaRepository<PocheSang, String> {
    // Trouver toutes les poches disponibles pour un groupe spécifique dans un inventaire
    List<PocheSang> findByInventaireIdAndGroupeSanguinAndStatut(
            UUID inventaireId,
            String groupeSanguin,
            PocheSang.StatutPoche statut
    );
}