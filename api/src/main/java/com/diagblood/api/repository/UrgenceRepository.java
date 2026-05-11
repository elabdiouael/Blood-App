package com.diagblood.api.repository;

import com.diagblood.api.entity.core.Urgence;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface UrgenceRepository extends JpaRepository<Urgence, UUID> {
    // Pour récupérer les urgences actives d'un hôpital
    List<Urgence> findByHopitalIdAndStatut(UUID hopitalId, Urgence.StatutUrgence statut);
}