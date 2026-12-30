package com.example.demo.entity.materiel;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "demandes_materiel")
public class DemandeMateriel {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_demande")
	private Integer id;

	@Column(name = "nom_demandeur", nullable = false, length = 150)
	private String nomDemandeur;

	@Column(name = "id_poste", nullable = false)
	private Integer idPoste;

	@Column(name = "id_departement", nullable = false)
	private Integer idDepartement;

	@Column(name = "id_centre_cout", nullable = false)
	private Integer idCentreCout;

	@Column(name = "besoin", columnDefinition = "TEXT", nullable = false)
	private String besoin;

	@Column(name = "quantite", nullable = false)
	private Integer quantite;

	@Column(name = "date_besoin", nullable = false)
	private LocalDate dateBesoin;

	@Column(name = "motif", columnDefinition = "TEXT", nullable = false)
	private String motif;

	@Column(name = "date_demande")
	private LocalDateTime dateDemande;

	@Column(name = "id_statut_demande_materiel", nullable = false)
	private Integer idStatut = 1;

	@Column(name = "fournisseur")
	private Integer fournisseur;

	public DemandeMateriel() {
	}

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }
	public String getNomDemandeur() { return nomDemandeur; }
	public void setNomDemandeur(String nomDemandeur) { this.nomDemandeur = nomDemandeur; }
	public Integer getIdPoste() { return idPoste; }
	public void setIdPoste(Integer idPoste) { this.idPoste = idPoste; }
	public Integer getIdDepartement() { return idDepartement; }
	public void setIdDepartement(Integer idDepartement) { this.idDepartement = idDepartement; }
	public Integer getIdCentreCout() { return idCentreCout; }
	public void setIdCentreCout(Integer idCentreCout) { this.idCentreCout = idCentreCout; }
	public String getBesoin() { return besoin; }
	public void setBesoin(String besoin) { this.besoin = besoin; }
	public Integer getQuantite() { return quantite; }
	public void setQuantite(Integer quantite) { this.quantite = quantite; }
	public LocalDate getDateBesoin() { return dateBesoin; }
	public void setDateBesoin(LocalDate dateBesoin) { this.dateBesoin = dateBesoin; }
	public String getMotif() { return motif; }
	public void setMotif(String motif) { this.motif = motif; }
	public LocalDateTime getDateDemande() { return dateDemande; }
	public void setDateDemande(LocalDateTime dateDemande) { this.dateDemande = dateDemande; }
	public Integer getIdStatut() { return idStatut; }
	public void setIdStatut(Integer idStatut) { this.idStatut = idStatut; }
	public Integer getFournisseur() { return fournisseur; }
	public void setFournisseur(Integer fournisseur) { this.fournisseur = fournisseur; }
}
