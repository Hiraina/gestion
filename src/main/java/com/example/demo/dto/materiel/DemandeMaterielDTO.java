package com.example.demo.dto.materiel;

import java.time.LocalDate;

public class DemandeMaterielDTO {
	private String nomDemandeur;
	private Integer idPoste;
	private Integer idDepartement;
	private String codeCentreCout;
	private String besoin;
	private Integer quantite;
	private LocalDate dateBesoin;
	private String motif;
	private Integer idFournisseur;

	public DemandeMaterielDTO() {}

	public String getNomDemandeur() { return nomDemandeur; }
	public void setNomDemandeur(String nomDemandeur) { this.nomDemandeur = nomDemandeur; }
	public Integer getIdPoste() { return idPoste; }
	public void setIdPoste(Integer idPoste) { this.idPoste = idPoste; }
	public Integer getIdDepartement() { return idDepartement; }
	public void setIdDepartement(Integer idDepartement) { this.idDepartement = idDepartement; }
	public String getCodeCentreCout() { return codeCentreCout; }
	public void setCodeCentreCout(String codeCentreCout) { this.codeCentreCout = codeCentreCout; }
	public String getBesoin() { return besoin; }
	public void setBesoin(String besoin) { this.besoin = besoin; }
	public Integer getQuantite() { return quantite; }
	public void setQuantite(Integer quantite) { this.quantite = quantite; }
	public LocalDate getDateBesoin() { return dateBesoin; }
	public void setDateBesoin(LocalDate dateBesoin) { this.dateBesoin = dateBesoin; }
	public String getMotif() { return motif; }
	public void setMotif(String motif) { this.motif = motif; }
	public Integer getIdFournisseur() { return idFournisseur; }
	public void setIdFournisseur(Integer idFournisseur) { this.idFournisseur = idFournisseur; }
}
