package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dto.AgenceDTO;
import com.example.demo.entity.Agence;
import com.example.demo.entity.Vehicule;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.AgenceRepository;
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
public class AgenceService {

	private final AgenceRepository agenceRepository;
	private final VehiculeRepository vehiculeRepository;

	@Transactional(readOnly = true)
	public List<AgenceDTO> findAll() {
		return agenceRepository.findAll().stream().map(AgenceDTO::from).toList();
	}

	@Transactional(readOnly = true)
	public AgenceDTO findById(Long id) {
		return AgenceDTO.from(getEntity(id));
	}

	@Transactional(readOnly = true)
	public List<AgenceDTO> findByVille(String ville) {
		return agenceRepository.findByVille(ville).stream().map(AgenceDTO::from).toList();
	}

	public AgenceDTO create(AgenceDTO dto) {
		Agence agence = Agence.builder()
				.nom(dto.getNom())
				.ville(dto.getVille())
				.adresse(dto.getAdresse())
				.telephone(dto.getTelephone())
				.build();
		return AgenceDTO.from(agenceRepository.save(agence));
	}

	/**
	 * Scénario 1 : crée une agence et affecte chacun de ses véhicules à cette agence.
	 * L'agence est persistée d'abord (pour obtenir un ID généré), puis chaque
	 * véhicule se voit assigner cette agence avant d'être enregistré.
	 */
	public Agence ajouterAgenceEtAffecterVehicules(Agence agence) {
		Agence agenceSauvee = agenceRepository.save(agence);
		if (agence.getVehicules() != null) {
			for (Vehicule vehicule : agence.getVehicules()) {
				vehicule.setAgence(agenceSauvee);
				vehiculeRepository.save(vehicule);
			}
		}
		return agenceSauvee;
	}

	public AgenceDTO update(Long id, AgenceDTO dto) {
		Agence agence = getEntity(id);
		agence.setNom(dto.getNom());
		agence.setVille(dto.getVille());
		agence.setAdresse(dto.getAdresse());
		agence.setTelephone(dto.getTelephone());
		return AgenceDTO.from(agenceRepository.save(agence));
	}

	public void delete(Long id) {
		agenceRepository.delete(getEntity(id));
	}

	private Agence getEntity(Long id) {
		return agenceRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Agence not found with id: " + id));
	}

	/**
	 * Question 2 : suit le nombre d'agences.
	 * S'exécute avec un délai de 2 minutes après la fin de chaque exécution.
	 */
	@Scheduled(fixedDelay = 120000)
	public void suivreNombreAgences() {
		List<Agence> agences = agenceRepository.findAll();
		long total = agences.size();
		String dateTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
		log.info("=== Suivi des agences ===");
		log.info("Nombre total d'agences enregistrées : {}", total);
		log.info("Date et heure de la vérification : {}", dateTime);
	}
}
