package com.diagblood.api.service.inventory.rfid;

import com.diagblood.api.entity.medical.PocheSang;
import com.diagblood.api.repository.PocheSangRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class RfidScannerService {

    private final PocheSangRepository pocheSangRepository;

    /**
     * Cette méthode est appelée par le capteur IoT quand une poche est scannée
     */
    @Transactional
    public PocheSang scannerRFID(String rfidCode, PocheSang.StatutPoche nouveauStatut) { //
        PocheSang poche = pocheSangRepository.findById(rfidCode)
                .orElseThrow(() -> new EntityNotFoundException("Aucune poche trouvée avec le code RFID: " + rfidCode));

        // Mise à jour du statut (ex: de DISPO à UTILISE pour une urgence)
        poche.setStatut(nouveauStatut);

        log.info("📡 SCAN RFID: Statut de la poche {} mis à jour vers {}", rfidCode, nouveauStatut);

        return pocheSangRepository.save(poche);
    }
}