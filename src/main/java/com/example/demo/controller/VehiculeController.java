package com.example.demo.controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.VehiculeDTO;
import com.example.demo.entity.Vehicule;
import com.example.demo.enums.StatutVehicule;
import com.example.demo.service.VehiculeService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/vehicules")
@RequiredArgsConstructor
public class VehiculeController {

	private final VehiculeService vehiculeService;

	@GetMapping
	public List<VehiculeDTO> getAll() {
		return vehiculeService.findAll();
	}

	@GetMapping("/{id}")
	public VehiculeDTO getById(@PathVariable Long id) {
		return vehiculeService.findById(id);
	}

	@GetMapping("/statut/{statut}")
	public List<VehiculeDTO> getByStatut(@PathVariable StatutVehicule statut) {
		return vehiculeService.findByStatut(statut);
	}

	@GetMapping("/agence/{idAgence}")
	public List<VehiculeDTO> getByAgence(@PathVariable Long idAgence) {
		return vehiculeService.findByAgence(idAgence);
	}

	/* --- Ateliers Keywords (scénarios 1, 5, 8, 11, 17) --- */

	/** Scénario 1 : véhicules d'une marque précise. */
	@GetMapping("/marque/{marque}")
	public List<VehiculeDTO> getByMarque(@PathVariable String marque) {
		return vehiculeService.findByMarque(marque);
	}

	/** Scénario 5 : véhicules dont la marque contient une chaîne. */
	@GetMapping("/marque/contains/{marque}")
	public List<VehiculeDTO> getByMarqueContaining(@PathVariable String marque) {
		return vehiculeService.findByMarqueContaining(marque);
	}

	/** Scénario 8 : véhicules dont le tarif journalier est supérieur à un montant. */
	@GetMapping("/tarif/superieur/{tarif}")
	public List<VehiculeDTO> getByTarifJournalierGreaterThan(@PathVariable BigDecimal tarif) {
		return vehiculeService.findByTarifJournalierGreaterThan(tarif);
	}

	/** Scénario 11 : véhicules d'une marque donnée ET d'un statut donné. */
	@GetMapping("/recherche")
	public List<VehiculeDTO> getByMarqueAndStatut(@RequestParam String marque, @RequestParam StatutVehicule statut) {
		return vehiculeService.findByMarqueAndStatut(marque, statut);
	}

	/** Scénario 17 : véhicules disponibles classés par tarif croissant. */
	@GetMapping("/disponibles/tarif-croissant")
	public List<VehiculeDTO> getVehiculesDisponiblesParTarifCroissant() {
		return vehiculeService.findVehiculesDisponiblesParTarifCroissant();
	}

	@PostMapping
	public ResponseEntity<VehiculeDTO> create(@RequestBody VehiculeDTO dto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(vehiculeService.create(dto));
	}

	@PutMapping("/{id}")
	public VehiculeDTO update(@PathVariable Long id, @RequestBody VehiculeDTO dto) {
		return vehiculeService.update(id, dto);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		vehiculeService.delete(id);
		return ResponseEntity.noContent().build();
	}

	/**
	 * Scénario 3 : affecte un équipement à un véhicule.
	 */
	@PutMapping("/{idVehicule}/equipements/{idEquipement}")
	public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
		return vehiculeService.affecterEquipement(idVehicule, idEquipement);
	}

	/**
	 * Scénario 3 : désaffecte un équipement d'un véhicule.
	 */
	@DeleteMapping("/{idVehicule}/equipements/{idEquipement}")
	public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
		return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
	}
}
