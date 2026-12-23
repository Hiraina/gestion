package com.example.demo.service.materiel;

import com.example.demo.entity.materiel.BonCommande;
import com.example.demo.repository.materiel.BonCommandeRepository;
import com.example.demo.repository.materiel.DemandeMaterielFinanceProjection;
import com.example.demo.repository.materiel.DemandeMaterielRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AchatService {
	private final DemandeMaterielRepository demandes;
	private final BonCommandeRepository commandes;

	public AchatService(DemandeMaterielRepository demandes, BonCommandeRepository commandes) {
		this.demandes = demandes;
		this.commandes = commandes;
	}

	public List<Map<String, Object>> demandesPourDirection() {
		List<Map<String, Object>> result = new ArrayList<>();
		for (DemandeMaterielFinanceProjection demande : demandes.listerPourDirection()) result.add(map(demande));
		return result;
	}

	public Optional<Map<String, Object>> demandePourDirection(Integer id) {
		return demandes.trouverPourDirection(id).map(this::map);
	}

	public List<Map<String, Object>> bonsCommande() {
		return commandes.listerRecents().stream().map(b -> {
			Map<String, Object> row = new LinkedHashMap<>();
			row.put("reference", b.getReference()); row.put("idDemande", b.getIdDemande());
			row.put("dateCreation", b.getDateCreation()); row.put("demandeur", b.getDemandeur());
			row.put("besoin", b.getBesoin()); row.put("quantite", b.getQuantite());
			row.put("fournisseur", b.getFournisseur());
			row.put("prixUnitaire", b.getPrixUnitaire() == null ? BigDecimal.ZERO : b.getPrixUnitaire());
			row.put("montantTotal", b.getMontantTotal() == null ? BigDecimal.ZERO : b.getMontantTotal());
			return row;
		}).toList();
	}

	public Optional<String> decider(Integer id, String decision) {
		final String statut;
		if ("valider".equals(decision)) statut = "validee_direction";
		else if ("refuser".equals(decision)) statut = "refusee_direction";
		else return Optional.empty();

		if (demandes.deciderDirection(id, statut) != 1) return Optional.empty();
		if ("refuser".equals(decision)) return Optional.of("");

		BonCommande bon = new BonCommande();
		bon.setIdDemande(id);
		bon.setDateCreation(java.time.LocalDateTime.now());
		bon.setReference("BC-DEM-" + String.format("%05d", id));
		commandes.save(bon);
		return Optional.of(bon.getReference());
	}

	private Map<String, Object> map(DemandeMaterielFinanceProjection d) {
		Map<String, Object> row = new LinkedHashMap<>();
		row.put("id", d.getId()); row.put("demandeur", d.getDemandeur()); row.put("poste", d.getPoste());
		row.put("departement", d.getDepartement()); row.put("centreCout", d.getCentreCout());
		row.put("besoin", d.getBesoin()); row.put("quantite", d.getQuantite());
		row.put("dateBesoin", d.getDateBesoin()); row.put("motif", d.getMotif());
		row.put("statut", d.getStatut()); row.put("fournisseur", d.getFournisseur());
		row.put("prixUnitaire", d.getPrixUnitaire()); row.put("montantTotal", d.getMontantTotal());
		return row;
	}
}
