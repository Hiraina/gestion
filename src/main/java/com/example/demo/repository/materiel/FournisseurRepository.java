package com.example.demo.repository.materiel;

import com.example.demo.entity.materiel.Fournisseur;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface FournisseurRepository extends JpaRepository<Fournisseur, Integer> {
	Optional<Fournisseur> findByLibelle(String libelle);
}
