package com.example.demo.service.materiel;

import com.example.demo.dto.materiel.DemandeMaterielDTO;
import com.example.demo.entity.materiel.CentreCout;
import com.example.demo.entity.materiel.DemandeMateriel;
import com.example.demo.repository.materiel.CentreCoutRepository;
import com.example.demo.repository.materiel.DemandeMaterielRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional
public class DemandeMaterielService {

	private final DemandeMaterielRepository repository;
	private final CentreCoutRepository centreCoutRepository;

	public DemandeMaterielService(DemandeMaterielRepository repository, CentreCoutRepository centreCoutRepository) {
		this.repository = repository;
		this.centreCoutRepository = centreCoutRepository;
	}

	public void creer(DemandeMaterielDTO dto) {
		DemandeMateriel d = new DemandeMateriel();
		d.setNomDemandeur(dto.getNomDemandeur());
		d.setIdPoste(dto.getIdPoste());
		d.setIdDepartement(dto.getIdDepartement());
		d.setBesoin(dto.getBesoin());
		d.setQuantite(dto.getQuantite());
		d.setDateBesoin(dto.getDateBesoin());
		d.setMotif(dto.getMotif());
		d.setFournisseur(dto.getIdFournisseur());
		d.setDateDemande(java.time.LocalDateTime.now());
		CentreCout cc = centreCoutRepository.findByCode(dto.getCodeCentreCout()).orElse(null);
		if (cc != null) d.setIdCentreCout(cc.getId());
		d.setIdStatut(1);
		repository.save(d);
	}

	public List<Map<String, Object>> listerPourManager() {
		return repository.listerPourManager().stream().map(d -> {
			Map<String, Object> ligne = new LinkedHashMap<>();
			ligne.put("id", d.getId());
			ligne.put("demandeur", d.getDemandeur());
			ligne.put("poste", d.getPoste());
			ligne.put("departement", d.getDepartement());
			ligne.put("centreCout", d.getCentreCout());
			ligne.put("besoin", d.getBesoin());
			ligne.put("quantite", d.getQuantite());
			ligne.put("dateBesoin", d.getDateBesoin());
			ligne.put("motif", d.getMotif());
			ligne.put("dateDemande", d.getDateDemande());
			ligne.put("statut", d.getStatut());
			return ligne;
		}).toList();
	}

	public boolean transmettre(Integer id, boolean versDirection) {
		String ancien = versDirection ? "validee_finance" : "en_attente";
		String nouveau = versDirection ? "transmis_direction" : "transmis_finance";
		return repository.changerStatut(id, ancien, nouveau) == 1;
	}
}
