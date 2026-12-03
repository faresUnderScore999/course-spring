package com.example.demo.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dto.AgenceDTO;
import com.example.demo.dto.VehiculeDTO;
import com.example.demo.entity.Agence;
import com.example.demo.entity.Equipement;
import com.example.demo.entity.Vehicule;
import com.example.demo.enums.StatutVehicule;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.AgenceRepository;
import com.example.demo.repository.EquipementRepository;
import com.example.demo.repository.VehiculeRepository;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class VehiculeService {

	private final VehiculeRepository vehiculeRepository;
	private final AgenceRepository agenceRepository;
	private final EquipementRepository equipementRepository;

	@Transactional(readOnly = true)
	public List<VehiculeDTO> findAll() {
		return vehiculeRepository.findAll().stream().map(VehiculeDTO::from).toList();
	}

	@Transactional(readOnly = true)
	public VehiculeDTO findById(Long id) {
		return VehiculeDTO.from(getEntity(id));
	}

	@Transactional(readOnly = true)
	public List<VehiculeDTO> findByStatut(StatutVehicule statut) {
		return vehiculeRepository.findByStatut(statut).stream().map(VehiculeDTO::from).toList();
	}

	@Transactional(readOnly = true)
	public List<VehiculeDTO> findByAgence(Long idAgence) {
		return vehiculeRepository.findByAgence_IdAgence(idAgence).stream().map(VehiculeDTO::from).toList();
	}


	/* --- Ateliers Keywords (scénarios 1, 5, 8, 11, 17) --- */

	@Transactional(readOnly = true)
	public List<VehiculeDTO> findByMarque(String marque) {
		return vehiculeRepository.findByMarque(marque).stream().map(VehiculeDTO::from).toList();
	}

	@Transactional(readOnly = true)
	public List<VehiculeDTO> findByMarqueContaining(String marque) {
		return vehiculeRepository.findByMarqueContaining(marque).stream().map(VehiculeDTO::from).toList();
	}

	@Transactional(readOnly = true)
	public List<VehiculeDTO> findByTarifJournalierGreaterThan(BigDecimal tarif) {
		return vehiculeRepository.findByTarifJournalierGreaterThan(tarif).stream().map(VehiculeDTO::from).toList();
	}

	@Transactional(readOnly = true)
	public List<VehiculeDTO> findByMarqueAndStatut(String marque, StatutVehicule statut) {
		return vehiculeRepository.findByMarqueAndStatut(marque, statut).stream().map(VehiculeDTO::from).toList();
	}

	@Transactional(readOnly = true)
	public List<VehiculeDTO> findVehiculesDisponiblesParTarifCroissant() {
		return vehiculeRepository.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE)
			.stream().map(VehiculeDTO::from).toList();
	}
	public VehiculeDTO create(VehiculeDTO dto) {
		Vehicule vehicule = Vehicule.builder()
				.immatriculation(dto.getImmatriculation())
				.marque(dto.getMarque())
				.modele(dto.getModele())
				.categorie(dto.getCategorie())
				.tarifJournalier(dto.getTarifJournalier())
				.statut(dto.getStatut())
				.agence(resolveAgence(dto.getAgence()))
				.build();
		return VehiculeDTO.from(vehiculeRepository.save(vehicule));
	}

	public VehiculeDTO update(Long id, VehiculeDTO dto) {
		Vehicule vehicule = getEntity(id);
		vehicule.setImmatriculation(dto.getImmatriculation());
		vehicule.setMarque(dto.getMarque());
		vehicule.setModele(dto.getModele());
		vehicule.setCategorie(dto.getCategorie());
		vehicule.setTarifJournalier(dto.getTarifJournalier());
		vehicule.setStatut(dto.getStatut());
		// Only replace the agency when the payload carries one; omitting "agence"
		// keeps the current link untouched.
		if (dto.getAgence() != null) {
			vehicule.setAgence(resolveAgence(dto.getAgence()));
		}
		return VehiculeDTO.from(vehiculeRepository.save(vehicule));
	}

	public void delete(Long id) {
		vehiculeRepository.delete(getEntity(id));
	}

	/**
	 * Scénario 3 : affecte un équipement à un véhicule (relation @ManyToMany).
	 * Les deux entités doivent déjà exister en base de données.
	 */
	public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {
		Vehicule vehicule = getEntity(idVehicule);
		Equipement equipement = equipementRepository.findById(idEquipement)
				.orElseThrow(() -> new ResourceNotFoundException("Equipement not found with id: " + idEquipement));
		if (!vehicule.getEquipements().contains(equipement)) {
			vehicule.getEquipements().add(equipement);
		}
		return vehiculeRepository.save(vehicule);
	}

	/**
	 * Scénario 3 : désaffecte un équipement d'un véhicule (relation @ManyToMany).
	 */
	public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {
		Vehicule vehicule = getEntity(idVehicule);
		Equipement equipement = equipementRepository.findById(idEquipement)
				.orElseThrow(() -> new ResourceNotFoundException("Equipement not found with id: " + idEquipement));
		vehicule.getEquipements().remove(equipement);
		return vehiculeRepository.save(vehicule);
	}

	private Vehicule getEntity(Long id) {
		return vehiculeRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Vehicule not found with id: " + id));
	}

	private Agence resolveAgence(AgenceDTO agenceDto) {
		if (agenceDto == null || agenceDto.getIdAgence() == null) {
			return null;
		}
		return agenceRepository.findById(agenceDto.getIdAgence())
				.orElseThrow(() -> new ResourceNotFoundException(
						"Agence not found with id: " + agenceDto.getIdAgence()));
	}

	/**
	 * Question 1 : actualise l'état des véhicules.
	 * Démarre 5 secondes après le lancement de l'application, puis se répète
	 * toutes les 60 secondes.
	 */
	@Scheduled(initialDelay = 5000, fixedDelay = 60000)
	public void actualiserEtatVehicules() {
		List<Vehicule> vehicules = vehiculeRepository.findAll();
		long total = vehicules.size();
		String dateTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
		log.info("=== Actualisation des véhicules ===");
		log.info("Nombre total de véhicules enregistrés : {}", total);
		log.info("Date et heure de l'actualisation : {}", dateTime);
	}

	/**
	 * Question 3 : génère un rapport périodique des véhicules.
	 * S'exécute tous les lundis à 09h00.
	 */
	@Scheduled(cron = "0 0 9 ? * MON")
	public void genererRapportVehicules() {
		List<Vehicule> vehicules = vehiculeRepository.findAll();
		long total = vehicules.size();
		String dateTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
		log.info("=== Rapport périodique des véhicules (lundi 09h00) ===");
		log.info("Nombre total de véhicules : {}", total);
		log.info("Date et heure du rapport : {}", dateTime);
	}
}
