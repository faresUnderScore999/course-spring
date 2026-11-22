package com.example.demo.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.stream.Collectors;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.read.ListAppender;

import com.example.demo.DemoApplication;

@SpringBootTest(classes = DemoApplication.class)
class VehiculeAgenceSchedulingTest {

    @Autowired
    private VehiculeService vehiculeService;

    @Autowired
    private AgenceService agenceService;

    private ListAppender<ILoggingEvent> listAppender;

    @BeforeEach
    void setUp() {
        Logger root = (Logger) LoggerFactory.getLogger(Logger.ROOT_LOGGER_NAME);
        listAppender = new ListAppender<>();
        listAppender.start();
        root.addAppender(listAppender);
    }

    @AfterEach
    void tearDown() {
        Logger root = (Logger) LoggerFactory.getLogger(Logger.ROOT_LOGGER_NAME);
        root.detachAppender(listAppender);
        listAppender.stop();
    }

    private String capturedLogs() {
        return listAppender.list.stream()
                .map(ILoggingEvent::getFormattedMessage)
                .collect(Collectors.joining("\n"));
    }

    @Test
    void actualiserEtatVehicules_shouldLogTotalAndDateTime() {
        vehiculeService.actualiserEtatVehicules();

        String logs = capturedLogs();
        assertThat(logs).contains("=== Actualisation des véhicules ===");
        assertThat(logs).contains("Nombre total de véhicules enregistrés");
        assertThat(logs).contains("Date et heure de l'actualisation");
    }

    @Test
    void suivreNombreAgences_shouldLogTotalAndDateTime() {
        agenceService.suivreNombreAgences();

        String logs = capturedLogs();
        assertThat(logs).contains("=== Suivi des agences ===");
        assertThat(logs).contains("Nombre total d'agences enregistrées");
        assertThat(logs).contains("Date et heure de la vérification");
    }

    @Test
    void genererRapportVehicules_shouldLogTotalAndDateTime() {
        vehiculeService.genererRapportVehicules();

        String logs = capturedLogs();
        assertThat(logs).contains("=== Rapport périodique des véhicules (lundi 09h00) ===");
        assertThat(logs).contains("Nombre total de véhicules");
        assertThat(logs).contains("Date et heure du rapport");
    }
}
