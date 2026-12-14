package com.example.demo.repository.materiel;

import java.time.LocalDate;
import java.time.LocalDateTime;

public interface DemandeMaterielListeProjection {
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
}
