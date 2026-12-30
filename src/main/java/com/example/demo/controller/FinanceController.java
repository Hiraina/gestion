package com.example.demo.controller;

import com.example.demo.service.finance.FinanceService;
import com.example.demo.service.materiel.FournisseurService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/finance")
public class FinanceController {

	private final FinanceService financeService;
	private final FournisseurService fournisseurService;

	public FinanceController(FinanceService financeService, FournisseurService fournisseurService) {
		this.financeService = financeService;
		this.fournisseurService = fournisseurService;
	}

	/** Liste des besoins transmis à la Finance (endpoint attendu par finance.js). */
	@GetMapping("/demandes-a-examiner")
	public ResponseEntity<List<Map<String, Object>>> listerDemandes() {
		return ResponseEntity.ok(financeService.listerDemandes());
	}

	/** Statistiques pour le tableau de bord Finance (endpoint attendu par welcome.html). */
	@GetMapping("/welcome")
	public ResponseEntity<Map<String, Object>> getStats() {
		return ResponseEntity.ok(financeService.getStats());
	}

	/** Détail d'un besoin + calcul budgétaire (endpoint attendu par finance.js). */
	@GetMapping("/examen-financier")
	public ResponseEntity<Map<String, Object>> examenFinancier(@RequestParam Integer id) {
		return ResponseEntity.ok(financeService.obtenirExamenFinancier(id));
	}

	/** Enregistre la décision pour le besoin examiné. */
	@PostMapping("/besoins/{id}/decision")
	public ResponseEntity<Map<String, Object>> enregistrerDecision(@PathVariable Integer id,
			@RequestBody Map<String, String> request) {
		String decision = request.get("decision");
		if (!financeService.deciderBesoin(id, decision)) {
			return ResponseEntity.badRequest().body(Map.of("success", false,
					"message", "Décision invalide ou demande déjà examinée."));
		}
		return ResponseEntity.ok(Map.of("success", true, "decision", decision));
	}

	/* ---------- Demandes d'achat (materiel) ---------- */

	@GetMapping("/demandes-materiel")
	public ResponseEntity<List<Map<String, Object>>> listerMateriel() {
		return ResponseEntity.ok(financeService.listerDemandesMateriel());
	}

	@GetMapping("/demandes-materiel/{id}")
	public ResponseEntity<Map<String, Object>> detailMateriel(@PathVariable Integer id) {
		return financeService.trouverMateriel(id)
				.map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
	}

	@PostMapping("/demandes-materiel/{id}/decision")
	public ResponseEntity<Map<String, Object>> deciderMateriel(@PathVariable Integer id,
			@RequestBody Map<String, String> request) {
		String decision = request.get("decision");
		if (!financeService.deciderMateriel(id, decision)) {
			return ResponseEntity.badRequest().body(Map.of("success", false,
					"message", "Décision invalide ou demande déjà examinée."));
		}
		return ResponseEntity.ok(Map.of("success", true, "decision", decision));
	}

	@PostMapping("/demandes-materiel/{id}/proforma")
	public ResponseEntity<Map<String, Object>> proformaMateriel(@PathVariable Integer id,
			@RequestBody Map<String, String> request) {
		String fournisseur = request.get("fournisseur");
		String prix = request.get("prixUnitaire");
		if (fournisseur == null || fournisseur.isBlank() || prix == null || prix.isBlank()) {
			return ResponseEntity.badRequest().body(Map.of("success", false,
					"message", "Fournisseur et prix unitaire requis."));
		}
		java.math.BigDecimal prixUnitaire;
		try { prixUnitaire = new java.math.BigDecimal(prix); }
		catch (NumberFormatException e) {
			return ResponseEntity.badRequest().body(Map.of("success", false, "message", "Prix unitaire invalide."));
		}
		Integer fournisseurId = fournisseurService.getOrCreateId(fournisseur);
		if (!financeService.enregistrerProforma(id, fournisseurId, prixUnitaire)) {
			return ResponseEntity.badRequest().body(Map.of("success", false,
					"message", "Pro-forma impossible : demande introuvable ou déjà traitée."));
		}
		return ResponseEntity.ok(Map.of("success", true));
	}
}
