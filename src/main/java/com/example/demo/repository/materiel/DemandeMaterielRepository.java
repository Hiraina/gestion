package com.example.demo.repository.materiel;

import com.example.demo.entity.materiel.DemandeMateriel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
public interface DemandeMaterielRepository extends JpaRepository<DemandeMateriel, Integer> {

	@Query(value = "SELECT d.id_demande AS id, d.nom_demandeur AS demandeur, p.titre AS poste, dep.nom AS departement, cc.code AS \"centreCout\", d.besoin AS besoin, d.quantite AS quantite, d.date_besoin AS \"dateBesoin\", d.motif AS motif, d.date_demande AS \"dateDemande\", s.nom AS statut FROM demandes_materiel d JOIN postes p ON p.id_poste = d.id_poste JOIN departements dep ON dep.id_departement = d.id_departement JOIN centres_cout cc ON cc.id_centre_cout = d.id_centre_cout JOIN statut_demande_materiel s ON s.id_statut_demande_materiel = d.id_statut_demande_materiel ORDER BY d.date_demande DESC, d.id_demande DESC", nativeQuery = true)
	List<DemandeMaterielListeProjection> listerPourManager();

	@Query(value = "SELECT d.id_demande AS id, d.nom_demandeur AS demandeur, p.titre AS poste, dep.nom AS departement, cc.code AS \"centreCout\", d.besoin AS besoin, d.quantite AS quantite, d.date_besoin AS \"dateBesoin\", d.motif AS motif, d.date_demande AS \"dateDemande\", s.nom AS statut, d.prix_unitaire AS \"prixUnitaire\", d.montant_total AS \"montantTotal\", f.libelle AS fournisseur FROM demandes_materiel d LEFT JOIN fournisseurs f ON f.id_fournisseur = d.fournisseur JOIN postes p ON p.id_poste = d.id_poste JOIN departements dep ON dep.id_departement = d.id_departement JOIN centres_cout cc ON cc.id_centre_cout = d.id_centre_cout JOIN statut_demande_materiel s ON s.id_statut_demande_materiel = d.id_statut_demande_materiel WHERE s.nom = 'transmis_finance' ORDER BY d.date_demande DESC, d.id_demande DESC", nativeQuery = true)
	List<DemandeMaterielFinanceProjection> listerPourFinance();

	@Query(value = "SELECT d.id_demande AS id, d.nom_demandeur AS demandeur, p.titre AS poste, dep.nom AS departement, cc.code AS \"centreCout\", d.besoin AS besoin, d.quantite AS quantite, d.date_besoin AS \"dateBesoin\", d.motif AS motif, d.date_demande AS \"dateDemande\", s.nom AS statut, d.prix_unitaire AS \"prixUnitaire\", d.montant_total AS \"montantTotal\", f.libelle AS fournisseur FROM demandes_materiel d LEFT JOIN fournisseurs f ON f.id_fournisseur = d.fournisseur JOIN postes p ON p.id_poste = d.id_poste JOIN departements dep ON dep.id_departement = d.id_departement JOIN centres_cout cc ON cc.id_centre_cout = d.id_centre_cout JOIN statut_demande_materiel s ON s.id_statut_demande_materiel = d.id_statut_demande_materiel WHERE d.id_demande = :id AND s.nom IN ('transmis_finance', 'transmis_direction')", nativeQuery = true)
	Optional<DemandeMaterielFinanceProjection> trouverPourFinance(@Param("id") Integer id);

	@Query(value = "SELECT d.id_demande AS id, d.nom_demandeur AS demandeur, p.titre AS poste, dep.nom AS departement, cc.code AS \"centreCout\", d.besoin AS besoin, d.quantite AS quantite, d.date_besoin AS \"dateBesoin\", d.motif AS motif, d.date_demande AS \"dateDemande\", s.nom AS statut, d.prix_unitaire AS \"prixUnitaire\", d.montant_total AS \"montantTotal\", f.libelle AS fournisseur FROM demandes_materiel d LEFT JOIN fournisseurs f ON f.id_fournisseur = d.fournisseur JOIN postes p ON p.id_poste = d.id_poste JOIN departements dep ON dep.id_departement = d.id_departement JOIN centres_cout cc ON cc.id_centre_cout = d.id_centre_cout JOIN statut_demande_materiel s ON s.id_statut_demande_materiel = d.id_statut_demande_materiel WHERE s.nom = 'transmis_direction' ORDER BY d.date_demande, d.id_demande", nativeQuery = true)
	List<DemandeMaterielFinanceProjection> listerPourDirection();

	@Query(value = "SELECT d.id_demande AS id, d.nom_demandeur AS demandeur, p.titre AS poste, dep.nom AS departement, cc.code AS \"centreCout\", d.besoin AS besoin, d.quantite AS quantite, d.date_besoin AS \"dateBesoin\", d.motif AS motif, d.date_demande AS \"dateDemande\", s.nom AS statut, d.prix_unitaire AS \"prixUnitaire\", d.montant_total AS \"montantTotal\", f.libelle AS fournisseur FROM demandes_materiel d LEFT JOIN fournisseurs f ON f.id_fournisseur = d.fournisseur JOIN postes p ON p.id_poste = d.id_poste JOIN departements dep ON dep.id_departement = d.id_departement JOIN centres_cout cc ON cc.id_centre_cout = d.id_centre_cout JOIN statut_demande_materiel s ON s.id_statut_demande_materiel = d.id_statut_demande_materiel WHERE d.id_demande = :id AND s.nom = 'transmis_direction'", nativeQuery = true)
	Optional<DemandeMaterielFinanceProjection> trouverPourDirection(@Param("id") Integer id);

	@Modifying
	@Query(value = "UPDATE demandes_materiel SET id_statut_demande_materiel = (SELECT id_statut_demande_materiel FROM statut_demande_materiel WHERE nom = :nouveauStatut) WHERE id_demande = :id AND id_statut_demande_materiel = (SELECT id_statut_demande_materiel FROM statut_demande_materiel WHERE nom = 'transmis_finance')", nativeQuery = true)
	int deciderMateriel(@Param("id") Integer id, @Param("nouveauStatut") String nouveauStatut);

	@Modifying
	@Query(value = "UPDATE demandes_materiel SET fournisseur = :fournisseur, prix_unitaire = :prixUnitaire, montant_total = :prixUnitaire * quantite, date_proforma = CURRENT_TIMESTAMP WHERE id_demande = :id AND id_statut_demande_materiel = (SELECT id_statut_demande_materiel FROM statut_demande_materiel WHERE nom = 'transmis_direction')", nativeQuery = true)
	int enregistrerProforma(@Param("id") Integer id, @Param("fournisseur") Integer fournisseur, @Param("prixUnitaire") BigDecimal prixUnitaire);

	@Modifying
	@Query(value = "UPDATE demandes_materiel SET id_statut_demande_materiel = (SELECT id_statut_demande_materiel FROM statut_demande_materiel WHERE nom = :nouveauStatut) WHERE id_demande = :id AND id_statut_demande_materiel = (SELECT id_statut_demande_materiel FROM statut_demande_materiel WHERE nom = 'transmis_direction')", nativeQuery = true)
	int deciderDirection(@Param("id") Integer id, @Param("nouveauStatut") String nouveauStatut);

	@org.springframework.data.jpa.repository.Modifying
	@Query(value = "UPDATE demandes_materiel SET id_statut_demande_materiel = (SELECT id_statut_demande_materiel FROM statut_demande_materiel WHERE nom = :nouveauStatut) WHERE id_demande = :id AND id_statut_demande_materiel = (SELECT id_statut_demande_materiel FROM statut_demande_materiel WHERE nom = :ancienStatut)", nativeQuery = true)
	int changerStatut(@Param("id") Integer id, @Param("ancienStatut") String ancienStatut,
			@Param("nouveauStatut") String nouveauStatut);
}
