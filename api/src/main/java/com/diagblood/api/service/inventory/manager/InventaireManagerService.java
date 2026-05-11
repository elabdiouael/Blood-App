package com.diagblood.api.service.inventory.manager;

import com.diagblood.api.entity.medical.Inventaire;
import com.diagblood.api.entity.medical.PocheSang;
import com.diagblood.api.repository.InventaireRepository;
import com.diagblood.api.repository.PocheSangRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class InventaireManagerService {

    private final InventaireRepository inventaireRepository;
    private final PocheSangRepository pocheSangRepository;

    private static final int SEUIL_CRITIQUE = 5; // Seuil d'alerte pour le stock

    @Transactional(readOnly = true)
    public boolean verifierStockCritique(UUID inventaireId, String groupeSanguin) { //
        List<PocheSang> pochesDispos = pocheSangRepository.findByInventaireIdAndGroupeSanguinAndStatut(
                inventaireId, groupeSanguin, PocheSang.StatutPoche.DISPO
        );

        boolean isCritique = pochesDispos.size() < SEUIL_CRITIQUE;
        if (isCritique) {
            log.warn("⚠️ ALERTE STOCK CRITIQUE: Seulement {} poches de {} restantes dans l'inventaire {}",
                    pochesDispos.size(), groupeSanguin, inventaireId);
        }
        return isCritique;
    }

    @Transactional
    public PocheSang ajouterPoche(UUID inventaireId, PocheSang poche) { //
        Inventaire inventaire = inventaireRepository.findById(inventaireId)
                .orElseThrow(() -> new EntityNotFoundException("Inventaire introuvable"));

        poche.setInventaire(inventaire);
        poche.setStatut(PocheSang.StatutPoche.DISPO);
        log.info("➕ Poche RFID {} ajoutée à l'inventaire {}", poche.getRfidCode(), inventaireId);

        return pocheSangRepository.save(poche);
    }
}