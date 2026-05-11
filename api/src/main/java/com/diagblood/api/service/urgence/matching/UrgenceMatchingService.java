package com.diagblood.api.service.urgence.matching;

import com.diagblood.api.entity.core.Hopital;
import com.diagblood.api.entity.user.Donneur;
import com.diagblood.api.repository.DonneurRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.locationtech.jts.geom.Point;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class UrgenceMatchingService {

    private final DonneurRepository donneurRepository;

    /**
     * Recherche les donneurs disponibles dans un rayon spécifique.
     * Utilise une requête spatiale PostGIS (ST_DWithin) dans le Repository.
     */
    @Transactional(readOnly = true)
    public List<Donneur> trouverDonneursAProximite(Hopital hopital, String groupeRequis, double rayonEnMetres) {
        log.info("Recherche de donneurs {} autour de l'hôpital {} dans un rayon de {}m",
                groupeRequis, hopital.getNom(), rayonEnMetres);

        Point locationHopital = hopital.getLocalisationGPS();

        // La méthode trouverDansRayon fera appel à ST_DWithin en PostgreSQL
        List<Donneur> candidats = donneurRepository.trouverDansRayon(
                locationHopital,
                groupeRequis,
                rayonEnMetres
        );

        log.info("{} donneurs trouvés prêts pour le Fast-Track.", candidats.size());
        return candidats;
    }
}