package com.diagblood.api.controller.inventory;

import com.diagblood.api.entity.medical.PocheSang;
import com.diagblood.api.service.inventory.manager.InventaireManagerService;
import com.diagblood.api.service.inventory.rfid.RfidScannerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/inventaire")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class InventaireController {

    private final InventaireManagerService managerService;
    private final RfidScannerService rfidScannerService;

    // Endpoint pour vérifier si le stock est critique
    @GetMapping("/{inventaireId}/stock-critique")
    public ResponseEntity<Map<String, Boolean>> verifierStock(
            @PathVariable UUID inventaireId,
            @RequestParam String groupeSanguin) {

        boolean isCritique = managerService.verifierStockCritique(inventaireId, groupeSanguin);
        return ResponseEntity.ok(Map.of("isCritique", isCritique));
    }

    // Endpoint webhook pour les scanners IoT
    @PostMapping("/scan-rfid/{rfidCode}")
    public ResponseEntity<PocheSang> scannerPoche(
            @PathVariable String rfidCode,
            @RequestParam PocheSang.StatutPoche nouveauStatut) {

        PocheSang pocheMiseAJour = rfidScannerService.scannerRFID(rfidCode, nouveauStatut);
        return ResponseEntity.ok(pocheMiseAJour);
    }
}