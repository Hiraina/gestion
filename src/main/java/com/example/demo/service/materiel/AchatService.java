package com.example.demo.service.materiel;

import com.example.demo.entity.materiel.BonCommande;
import com.example.demo.dto.materiel.BonCommandeDTO;
import com.example.demo.dto.materiel.DemandeAchatDirectionDTO;
import com.example.demo.repository.materiel.BonCommandeRepository;
import com.example.demo.repository.materiel.DemandeMaterielFinanceProjection;
import com.example.demo.repository.materiel.DemandeMaterielRepository;
import java.math.BigDecimal;
import java.util.List;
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

	public List<DemandeAchatDirectionDTO> demandesPourDirection() {
		return demandes.listerPourDirection().stream().map(this::versDto).toList();
	}

	public Optional<DemandeAchatDirectionDTO> demandePourDirection(Integer id) {
		return demandes.trouverPourDirection(id).map(this::versDto);
	}

	public List<BonCommandeDTO> bonsCommande() {
		return commandes.listerRecents().stream().map(b -> new BonCommandeDTO(
				b.getReference(), b.getIdDemande(), b.getDateCreation(), b.getDemandeur(), b.getBesoin(),
				b.getQuantite(), b.getFournisseur(), valeurOuZero(b.getPrixUnitaire()),
				valeurOuZero(b.getMontantTotal()))).toList();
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

	private DemandeAchatDirectionDTO versDto(DemandeMaterielFinanceProjection d) {
		return new DemandeAchatDirectionDTO(d.getId(), d.getDemandeur(), d.getPoste(), d.getDepartement(),
				d.getCentreCout(), d.getBesoin(), d.getQuantite(), d.getDateBesoin(), d.getMotif(),
				d.getStatut(), d.getFournisseur(), d.getPrixUnitaire(), d.getMontantTotal());
	}

	private BigDecimal valeurOuZero(BigDecimal valeur) { return valeur == null ? BigDecimal.ZERO : valeur; }
}
