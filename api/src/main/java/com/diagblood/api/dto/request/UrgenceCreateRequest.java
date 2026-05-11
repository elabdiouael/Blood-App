package com.diagblood.api.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class UrgenceCreateRequest {

    @NotBlank(message = "Le groupe sanguin requis ne peut pas être vide")
    private String groupeRequis;

    @Min(value = 1, message = "La quantité demandée doit être d'au moins 1 poche")
    private int quantiteDemandee;

    @NotNull(message = "L'ID de l'hôpital est obligatoire")
    private UUID hopitalId;
}