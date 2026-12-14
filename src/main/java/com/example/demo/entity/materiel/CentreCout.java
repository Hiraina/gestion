package com.example.demo.entity.materiel;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "centres_cout")
public class CentreCout {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_centre_cout")
	private Integer id;

	@Column(name = "code", nullable = false, unique = true, length = 20)
	private String code;

	@Column(name = "id_departement", nullable = false)
	private Integer idDepartement;

	public CentreCout() {}

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }
	public String getCode() { return code; }
	public void setCode(String code) { this.code = code; }
	public Integer getIdDepartement() { return idDepartement; }
	public void setIdDepartement(Integer idDepartement) { this.idDepartement = idDepartement; }
}
