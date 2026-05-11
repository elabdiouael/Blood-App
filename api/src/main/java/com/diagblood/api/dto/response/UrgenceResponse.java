package com.diagblood.api.dto.response;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class UrgenceResponse {

    private UUID id;
    private String groupeRequis;
    private int quantiteDemandee;
    private String statut;
    private String nomHopital;
    private int nombreDonneursNotifies; // Pour le dashboard en temps réel
}