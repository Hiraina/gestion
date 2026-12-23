package com.example.demo.controller;

import com.example.demo.service.materiel.AchatService;
import java.util.List;
import java.util.Map;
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
	public List<Map<String, Object>> demandes() { return achatService.demandesPourDirection(); }

	@GetMapping("/{id}")
	public ResponseEntity<Map<String, Object>> detail(@PathVariable Integer id) {
		java.util.Optional<Map<String, Object>> demande = achatService.demandePourDirection(id);
		if (demande.isEmpty()) return ResponseEntity.notFound().build();
		return ResponseEntity.ok(demande.get());
	}

	@GetMapping("/bons-commande")
	public List<Map<String, Object>> bonsCommande() { return achatService.bonsCommande(); }

	@PostMapping("/{id}/decision")
	public ResponseEntity<Map<String, Object>> decider(@PathVariable Integer id,
			@RequestBody Map<String, String> request) {
		java.util.Optional<String> resultat = achatService.decider(id, request.get("decision"));
		if (resultat.isEmpty()) {
			Map<String, Object> erreur = new java.util.LinkedHashMap<>();
			erreur.put("success", false);
			erreur.put("message", "Décision invalide ou demande déjà traitée.");
			return ResponseEntity.badRequest().body(erreur);
		}

		Map<String, Object> reponse = new java.util.LinkedHashMap<>();
		reponse.put("success", true);
		reponse.put("bonCommande", resultat.get());
		return ResponseEntity.ok(reponse);
	}
}
