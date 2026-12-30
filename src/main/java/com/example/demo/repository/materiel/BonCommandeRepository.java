package com.example.demo.repository.materiel;

import com.example.demo.entity.materiel.BonCommande;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface BonCommandeRepository extends JpaRepository<BonCommande, Integer> {
	@Query(value = "SELECT b.reference AS reference, b.id_demande AS \"idDemande\", b.date_creation AS \"dateCreation\", d.nom_demandeur AS demandeur, d.besoin AS besoin, d.quantite AS quantite, f.libelle AS fournisseur, d.prix_unitaire AS \"prixUnitaire\", d.montant_total AS \"montantTotal\" FROM bons_commande b JOIN demandes_materiel d ON d.id_demande = b.id_demande LEFT JOIN fournisseurs f ON f.id_fournisseur = d.fournisseur ORDER BY b.date_creation DESC", nativeQuery = true)
	List<BonCommandeResume> listerRecents();

	interface BonCommandeResume {
		String getReference();
		Integer getIdDemande();
		java.time.LocalDateTime getDateCreation();
		String getDemandeur();
		String getBesoin();
		Integer getQuantite();
		String getFournisseur();
		java.math.BigDecimal getPrixUnitaire();
		java.math.BigDecimal getMontantTotal();
	}
}
