package com.example.demo.service.materiel;

import com.example.demo.entity.materiel.BonCommande;
import com.example.demo.dto.materiel.BonCommandeDTO;
import com.example.demo.dto.materiel.DemandeAchatDirectionDTO;
import com.example.demo.repository.materiel.BonCommandeRepository;
import com.example.demo.repository.materiel.FournisseurRepository;
import com.example.demo.repository.materiel.DemandeMaterielFinanceProjection;
import com.example.demo.repository.materiel.DemandeMaterielRepository;
import com.example.demo.entity.materiel.DemandeMateriel;
import com.example.demo.entity.materiel.Fournisseur;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AchatService {
	private static final Logger log = LoggerFactory.getLogger(AchatService.class);
	private final DemandeMaterielRepository demandes;
	private final BonCommandeRepository commandes;
	private final FournisseurRepository fournisseurs;
	private final JavaMailSender mailSender;

	public AchatService(DemandeMaterielRepository demandes, BonCommandeRepository commandes,
			FournisseurRepository fournisseurs, JavaMailSender mailSender) {
		this.demandes = demandes;
		this.commandes = commandes;
		this.fournisseurs = fournisseurs;
		this.mailSender = mailSender;
	}

	public List<DemandeAchatDirectionDTO> demandesPourDirection() {
		return demandes.listerPourDirection().stream().map(this::versDto).toList();
	}

	public Optional<DemandeAchatDirectionDTO> demandePourDirection(Integer id) {
		return demandes.trouverPourDirection(id).map(this::versDto);
	}

	public List<BonCommandeDTO> bonsCommande() {
		return commandes.listerRecents().stream().map(b -> new BonCommandeDTO(
				b.getReference(), b.getIdDemande(), b.getDateCreation(), b.getDemandeur(), b.getBesoin(),
				b.getQuantite(), b.getFournisseur(), valeurOuZero(b.getPrixUnitaire()),
				valeurOuZero(b.getMontantTotal()))).toList();
	}

	public Optional<String> decider(Integer id, String decision) {
		final String statut;
		if ("valider".equals(decision)) statut = "validee_direction";
		else if ("refuser".equals(decision)) statut = "refusee_direction";
		else return Optional.empty();

		if (demandes.deciderDirection(id, statut) != 1) return Optional.empty();
		if ("refuser".equals(decision)) return Optional.of("");

		BonCommande bon = new BonCommande();
		bon.setIdDemande(id);
		bon.setDateCreation(java.time.LocalDateTime.now());
		bon.setReference("BC-DEM-" + String.format("%05d", id));
		commandes.save(bon);

		DemandeMateriel demande = demandes.findById(id).orElse(null);
		if (demande != null && demande.getFournisseur() != null) {
			Fournisseur fournisseur = fournisseurs.findById(demande.getFournisseur()).orElse(null);
			if (fournisseur != null && fournisseur.getEmail() != null && !fournisseur.getEmail().isBlank()) {
				SimpleMailMessage message = new SimpleMailMessage();
				message.setFrom("achat.carriere@gmail.com");
				message.setTo(fournisseur.getEmail());
				message.setSubject("Bon de commande - " + bon.getReference());
				message.setText("Bonjour,\n\nNotre entreprise souhaite obtenir les articles suivants :\n\n- "
						+ demande.getBesoin() + " : " + demande.getQuantite() + " unités\n\n"
						+ "Nous vous prions de bien vouloir nous les transmettre.\n\nCordialement,\n\nService Achat");
				try {
					mailSender.send(message);
					log.info("Email bon de commande {} envoyé à {} ({})", bon.getReference(), fournisseur.getLibelle(), fournisseur.getEmail());
				} catch (org.springframework.mail.MailException e) {
					log.error("Echec envoi email bon de commande {} à {} : {}", bon.getReference(), fournisseur.getEmail(), e.getMessage());
				}
			} else {
				log.warn("Aucun email fournisseur pour la demande {}, email de bon de commande non envoyé.", id);
			}
		}
		return Optional.of(bon.getReference());
	}

	private DemandeAchatDirectionDTO versDto(DemandeMaterielFinanceProjection d) {
		return new DemandeAchatDirectionDTO(d.getId(), d.getDemandeur(), d.getPoste(), d.getDepartement(),
				d.getCentreCout(), d.getBesoin(), d.getQuantite(), d.getDateBesoin(), d.getMotif(),
				d.getStatut(), d.getFournisseur(), d.getPrixUnitaire(), d.getMontantTotal());
	}

	private BigDecimal valeurOuZero(BigDecimal valeur) { return valeur == null ? BigDecimal.ZERO : valeur; }
}
