package com.example.demo;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import com.example.demo.entity.Agence;
import com.example.demo.entity.Employe;
import com.example.demo.entity.Vehicule;
import com.example.demo.enums.CategorieVehicule;
import com.example.demo.enums.RoleEmploye;
import com.example.demo.enums.StatutVehicule;
import com.example.demo.repository.AgenceRepository;
import com.example.demo.repository.EmployeRepository;
import com.example.demo.repository.VehiculeRepository;

import lombok.RequiredArgsConstructor;

/**
 * Seeds the database with the two agencies (Tunis, Sfax), an employee and a
 * panel of sample vehicles so the Keyword workshop scenarios (1, 5, 8, 11, 17)
 * can be tested out of the box. Only active in the "seed" profile.
 */
@Configuration
@Profile("seed")
@RequiredArgsConstructor
public class DataInitializer {

    private final AgenceRepository agenceRepository;
    private final EmployeRepository employeRepository;
    private final VehiculeRepository vehiculeRepository;

    @Bean
    CommandLineRunner init() {
        return args -> {
            if (agenceRepository.count() == 0 && employeRepository.count() == 0) {
                Agence sfax = Agence.builder()
                        .nom("Agence Sfax").ville("Sfax").adresse("Rue A Sfax").telephone("74000000").build();
                Agence tunis = Agence.builder()
                        .nom("Agence Tunis").ville("Tunis").adresse("Rue B Tunis").telephone("71000000").build();
                List<Agence> saved = agenceRepository.saveAll(List.of(sfax, tunis));
                Agence sfaxSaved = saved.get(0);
                Agence tunisSaved = saved.get(1);

                Employe employe = Employe.builder()
                        .nom("Ben Ali").prenom("Sami").role(RoleEmploye.AGENT).agence(sfaxSaved).build();
                employeRepository.save(employe);
            }

            if (vehiculeRepository.count() == 0) {
                Agence sfax = agenceRepository.findByVille("Sfax").stream().findFirst()
                        .orElseThrow(() -> new IllegalStateException("Agence Sfax introuvable"));
                Agence tunis = agenceRepository.findByVille("Tunis").stream().findFirst()
                        .orElseThrow(() -> new IllegalStateException("Agence Tunis introuvable"));

                List<Vehicule> vehicules = List.of(
                        // Scénario 1 & 5 : marque Toyota
                        Vehicule.builder()
                                .immatriculation("1234 TN 56")
                                .marque("Toyota").modele("Corolla")
                                .categorie(CategorieVehicule.CITADINE)
                                .tarifJournalier(new BigDecimal("80.000"))
                                .statut(StatutVehicule.DISPONIBLE).agence(tunis).build(),
                        Vehicule.builder()
                                .immatriculation("5678 TN 90")
                                .marque("Toyota").modele("Yaris")
                                .categorie(CategorieVehicule.CITADINE)
                                .tarifJournalier(new BigDecimal("60.000"))
                                .statut(StatutVehicule.DISPONIBLE).agence(sfax).build(),
                        // Scénario 8 : tarif > 100 DT
                        Vehicule.builder()
                                .immatriculation("1111 TN 22")
                                .marque("BMW").modele("Serie 3")
                                .categorie(CategorieVehicule.BERLINE)
                                .tarifJournalier(new BigDecimal("150.000"))
                                .statut(StatutVehicule.LOUE).agence(tunis).build(),
                        Vehicule.builder()
                                .immatriculation("2222 TN 33")
                                .marque("Peugeot").modele("3008")
                                .categorie(CategorieVehicule.SUV)
                                .tarifJournalier(new BigDecimal("120.000"))
                                .statut(StatutVehicule.DISPONIBLE).agence(sfax).build(),
                        Vehicule.builder()
                                .immatriculation("3333 TN 44")
                                .marque("Renault").modele("Clio")
                                .categorie(CategorieVehicule.CITADINE)
                                .tarifJournalier(new BigDecimal("70.000"))
                                .statut(StatutVehicule.MAINTENANCE).agence(tunis).build(),
                        Vehicule.builder()
                                .immatriculation("4444 TN 55")
                                .marque("Mercedes").modele("Classe C")
                                .categorie(CategorieVehicule.BERLINE)
                                .tarifJournalier(new BigDecimal("180.000"))
                                .statut(StatutVehicule.DISPONIBLE).agence(sfax).build(),
                        Vehicule.builder()
                                .immatriculation("5555 TN 66")
                                .marque("Hyundai").modele("Tucson")
                                .categorie(CategorieVehicule.SUV)
                                .tarifJournalier(new BigDecimal("110.000"))
                                .statut(StatutVehicule.DISPONIBLE).agence(tunis).build()
                );
                vehiculeRepository.saveAll(vehicules);
            }
        };
    }
}
