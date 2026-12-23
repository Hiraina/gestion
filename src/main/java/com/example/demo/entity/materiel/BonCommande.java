package com.example.demo.entity.materiel;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "bons_commande")
public class BonCommande {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_bon_commande")
	private Integer id;

	@Column(name = "reference", nullable = false, unique = true, length = 30)
	private String reference;

	@Column(name = "id_demande", nullable = false, unique = true)
	private Integer idDemande;

	@Column(name = "date_creation", nullable = false)
	private LocalDateTime dateCreation;

	public Integer getId() { return id; }
	public String getReference() { return reference; }
	public void setReference(String reference) { this.reference = reference; }
	public Integer getIdDemande() { return idDemande; }
	public void setIdDemande(Integer idDemande) { this.idDemande = idDemande; }
	public LocalDateTime getDateCreation() { return dateCreation; }
	public void setDateCreation(LocalDateTime dateCreation) { this.dateCreation = dateCreation; }
}
