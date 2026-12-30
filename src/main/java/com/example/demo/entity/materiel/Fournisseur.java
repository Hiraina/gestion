package com.example.demo.entity.materiel;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "fournisseurs")
public class Fournisseur {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_fournisseur")
	private Integer id;

	@Column(name = "libelle", nullable = false, length = 200)
	private String libelle;

	@Column(name = "email", length = 200)
	private String email;

	@Column(name = "telephone", length = 50)
	private String telephone;

	@Column(name = "adresse", columnDefinition = "TEXT")
	private String adresse;

	@Column(name = "contact", length = 200)
	private String contact;

	@Column(name = "actif", nullable = false)
	private Boolean actif = true;

	@Column(name = "date_creation")
	private LocalDateTime dateCreation;

	public Fournisseur() {
	}

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }
	public String getLibelle() { return libelle; }
	public void setLibelle(String libelle) { this.libelle = libelle; }
	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }
	public String getTelephone() { return telephone; }
	public void setTelephone(String telephone) { this.telephone = telephone; }
	public String getAdresse() { return adresse; }
	public void setAdresse(String adresse) { this.adresse = adresse; }
	public String getContact() { return contact; }
	public void setContact(String contact) { this.contact = contact; }
	public Boolean getActif() { return actif; }
	public void setActif(Boolean actif) { this.actif = actif; }
	public LocalDateTime getDateCreation() { return dateCreation; }
	public void setDateCreation(LocalDateTime dateCreation) { this.dateCreation = dateCreation; }
}
