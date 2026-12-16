package com.example.demo.repository.materiel;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public interface DemandeMaterielFinanceProjection {
	Integer getId();
	String getDemandeur();
	String getPoste();
	String getDepartement();
	String getCentreCout();
	String getBesoin();
	Integer getQuantite();
	LocalDate getDateBesoin();
	String getMotif();
	LocalDateTime getDateDemande();
	String getStatut();
	BigDecimal getPrixUnitaire();
	BigDecimal getMontantTotal();
	String getFournisseur();
}
