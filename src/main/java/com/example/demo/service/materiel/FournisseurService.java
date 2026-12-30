package com.example.demo.service.materiel;

import com.example.demo.entity.materiel.Fournisseur;
import com.example.demo.repository.materiel.FournisseurRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class FournisseurService {

	private final FournisseurRepository repository;

	public FournisseurService(FournisseurRepository repository) {
		this.repository = repository;
	}

	public List<Fournisseur> listerTous() {
		return repository.findAll();
	}

	public Optional<Fournisseur> trouverParLibelle(String libelle) {
		return repository.findByLibelle(libelle);
	}

	/** Resout un fournisseur par son libelle (le cree si absent) et retourne son id. */
	public Integer getOrCreateId(String libelle) {
		if (libelle == null || libelle.isBlank()) {
			return null;
		}
		String nettoye = libelle.trim();
		Optional<Fournisseur> existant = repository.findByLibelle(nettoye);
		if (existant.isPresent()) {
			return existant.get().getId();
		}
		Fournisseur f = new Fournisseur();
		f.setLibelle(nettoye);
		f.setActif(true);
		f.setDateCreation(java.time.LocalDateTime.now());
		return repository.save(f).getId();
	}
}
