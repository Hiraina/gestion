package com.example.demo.controller;

import com.example.demo.service.materiel.AchatService;
import com.example.demo.dto.materiel.BonCommandeDTO;
import com.example.demo.dto.materiel.DecisionAchatRequestDTO;
import com.example.demo.dto.materiel.DecisionAchatResponseDTO;
import com.example.demo.dto.materiel.DemandeAchatDirectionDTO;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/direction/achats")
public class AchatDirectionController {
	private final AchatService achatService;

	public AchatDirectionController(AchatService achatService) { this.achatService = achatService; }

	@GetMapping
	public List<DemandeAchatDirectionDTO> demandes() { return achatService.demandesPourDirection(); }

	@GetMapping("/{id}")
	public ResponseEntity<DemandeAchatDirectionDTO> detail(@PathVariable Integer id) {
		java.util.Optional<DemandeAchatDirectionDTO> demande = achatService.demandePourDirection(id);
		if (demande.isEmpty()) return ResponseEntity.notFound().build();
		return ResponseEntity.ok(demande.get());
	}

	@GetMapping("/bons-commande")
	public List<BonCommandeDTO> bonsCommande() { return achatService.bonsCommande(); }

	@PostMapping("/{id}/decision")
	public ResponseEntity<DecisionAchatResponseDTO> decider(@PathVariable Integer id,
			@RequestBody DecisionAchatRequestDTO request) {
		java.util.Optional<String> resultat = achatService.decider(id, request.decision());
		if (resultat.isEmpty()) {
			return ResponseEntity.badRequest().body(
					DecisionAchatResponseDTO.erreur("Décision invalide ou demande déjà traitée."));
		}
		return ResponseEntity.ok(DecisionAchatResponseDTO.succes(resultat.get()));
	}
}
