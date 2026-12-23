package com.example.demo.dto.materiel;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record BonCommandeDTO(
		String reference,
		Integer idDemande,
		LocalDateTime dateCreation,
		String demandeur,
		String besoin,
		Integer quantite,
		String fournisseur,
		BigDecimal prixUnitaire,
		BigDecimal montantTotal) {
}
