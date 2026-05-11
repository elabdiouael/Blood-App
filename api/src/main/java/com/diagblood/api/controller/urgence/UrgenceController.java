package com.diagblood.api.controller.urgence;

import com.diagblood.api.dto.request.UrgenceCreateRequest;
import com.diagblood.api.dto.response.UrgenceResponse;
import com.diagblood.api.service.urgence.core.UrgenceCoreService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/urgences")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // À configurer spécifiquement pour le port de Next.js en production
public class UrgenceController {

    private final UrgenceCoreService urgenceCoreService;

    /**
     * Endpoint déclenché par le "Panic Button" de l'hôpital.
     * POST /api/v1/urgences
     */
    @PostMapping
    public ResponseEntity<UrgenceResponse> creerUrgence(@Valid @RequestBody UrgenceCreateRequest request) {
        UrgenceResponse response = urgenceCoreService.declencherUrgence(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}