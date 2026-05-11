package com.diagblood.api.repository;

import com.diagblood.api.entity.user.Donneur;
import org.locationtech.jts.geom.Point;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface DonneurRepository extends JpaRepository<Donneur, UUID> {

    /**
     * Recherche les donneurs disponibles avec le bon groupe sanguin,
     * situés dans un rayon précis autour d'un point GPS.
     * Utilisation de ST_DWithin avec cast en "geography" pour un calcul en mètres.
     */
    @Query(value = """
            SELECT d.*, u.nom, u.email, u.telephone, u.password_hash 
            FROM donneurs d 
            INNER JOIN utilisateurs u ON d.id = u.id 
            WHERE d.groupe_sanguin = :groupeRequis 
            AND d.is_disponible = true 
            AND ST_DWithin(d.localisation_gps\\:\\:geography, :locationHopital\\:\\:geography, :rayonEnMetres)
            """, nativeQuery = true)
    List<Donneur> trouverDansRayon(
            @Param("locationHopital") Point locationHopital,
            @Param("groupeRequis") String groupeRequis,
            @Param("rayonEnMetres") double rayonEnMetres
    );
}