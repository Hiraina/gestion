package com.example.demo.dto.materiel;

import java.math.BigDecimal;
import java.time.LocalDate;

public record DemandeAchatDirectionDTO(
		Integer id,
		String demandeur,
		String poste,
		String departement,
		String centreCout,
		String besoin,
		Integer quantite,
		LocalDate dateBesoin,
		String motif,
		String statut,
		String fournisseur,
		BigDecimal prixUnitaire,
		BigDecimal montantTotal) {
}
