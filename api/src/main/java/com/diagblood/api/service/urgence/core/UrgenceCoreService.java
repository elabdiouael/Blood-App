package com.diagblood.api.service.urgence.core;

import com.diagblood.api.dto.request.UrgenceCreateRequest;
import com.diagblood.api.dto.response.UrgenceResponse;
import com.diagblood.api.entity.core.Hopital;
import com.diagblood.api.entity.core.Urgence;
import com.diagblood.api.entity.user.Donneur;
import com.diagblood.api.repository.HopitalRepository;
import com.diagblood.api.repository.UrgenceRepository;
import com.diagblood.api.service.urgence.matching.UrgenceMatchingService;
import com.diagblood.api.service.urgence.notification.UrgenceAlertService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class UrgenceCoreService {

    private final UrgenceRepository urgenceRepository;
    private final HopitalRepository hopitalRepository;
    private final UrgenceMatchingService matchingService;
    private final UrgenceAlertService alertService;

    // Rayon de recherche par défaut : 5000 mètres (5 km)
    private static final double RAYON_RECHERCHE_METRES = 5000.0;

    @Transactional
    public UrgenceResponse declencherUrgence(UrgenceCreateRequest request) {
        log.info("🚨 Déclenchement d'une urgence vitale : {} poches de {}", request.getQuantiteDemandee(), request.getGroupeRequis());

        // 1. Trouver l'hôpital
        Hopital hopital = hopitalRepository.findById(request.getHopitalId())
                .orElseThrow(() -> new EntityNotFoundException("Hôpital introuvable avec l'ID: " + request.getHopitalId()));

        // 2. Créer l'entité Urgence
        Urgence urgence = Urgence.builder()
                .groupeRequis(request.getGroupeRequis())
                .quantiteDemandee(request.getQuantiteDemandee())
                .statut(Urgence.StatutUrgence.EN_ATTENTE)
                .hopital(hopital)
                .build();

        // 3. Chercher les héros (Donneurs) à proximité (PostGIS)
        List<Donneur> donneursCibles = matchingService.trouverDonneursAProximite(hopital, request.getGroupeRequis(), RAYON_RECHERCHE_METRES);

        // 4. Générer les alertes
        urgence.setAlertes(alertService.genererEtEnvoyerAlertes(urgence, donneursCibles));

        // 5. Sauvegarder le tout en cascade (grâce à cascade = CascadeType.ALL dans l'entité)
        Urgence urgenceSauvegardee = urgenceRepository.save(urgence);

        // 6. Retourner la réponse formatée (DTO)
        return UrgenceResponse.builder()
                .id(urgenceSauvegardee.getId())
                .groupeRequis(urgenceSauvegardee.getGroupeRequis())
                .quantiteDemandee(urgenceSauvegardee.getQuantiteDemandee())
                .statut(urgenceSauvegardee.getStatut().name())
                .nomHopital(hopital.getNom())
                .nombreDonneursNotifies(donneursCibles.size())
                .build();
    }
}