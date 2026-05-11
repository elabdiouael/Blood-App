package com.diagblood.api.service.urgence.notification;

import com.diagblood.api.entity.core.Alerte;
import com.diagblood.api.entity.core.Urgence;
import com.diagblood.api.entity.user.Donneur;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class UrgenceAlertService {

    // Ici on injectera plus tard le WebSocketService ou FirebaseCloudMessaging (FCM)
    // private final SimpMessagingTemplate messagingTemplate;

    public List<Alerte> genererEtEnvoyerAlertes(Urgence urgence, List<Donneur> donneursCibles) {
        log.info("Génération de {} alertes pour l'urgence ID: {}", donneursCibles.size(), urgence.getId());

        List<Alerte> alertes = donneursCibles.stream().map(donneur -> {
            Alerte alerte = Alerte.builder()
                    .urgence(urgence)
                    .donneur(donneur)
                    .timestampEnvoi(new Date())
                    .statut(Alerte.StatutAlerte.ENVOYEE)
                    .build();

            // TODO: Envoyer la vraie notification Push au téléphone de Yassine (Next.js PWA / React Native)
            log.info("-> Push Notification envoyée à {} (Tél: {})", donneur.getNom(), donneur.getTelephone());

            return alerte;
        }).collect(Collectors.toList());

        return alertes;
    }
}