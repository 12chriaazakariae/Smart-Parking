package com.emsi.smartparking.simulation;

import com.emsi.smartparking.engine.MoteurParking;

import java.util.List;
import java.util.Scanner;
import java.util.function.Consumer;

/**
 * Orchestre les 4 modes d'exécution de soutenance :
 * Mode 1 (Flux continu), Mode 2 (Race Condition), Mode 3 (lockInterruptibly + Anti-Deadlock),
 * Mode 4 (Semaphore(0) + acquire(2) + invokeAny/invokeAll).
 * Ticket ClickUp : [T12] — Orchestrateur des 4 Modes de Soutenance.
 */
public class GestionnaireScenarios {

    public static final class ResultatSimulation {

        private final MoteurParking moteur;
        private final List<BilanVehicule> bilans;
        private final long dureeArretMs;

        public ResultatSimulation(MoteurParking moteur, List<BilanVehicule> bilans, long dureeArretMs) {
            this.moteur = moteur;
            this.bilans = bilans;
            this.dureeArretMs = dureeArretMs;
        }

        public MoteurParking getMoteur() {
            return moteur;
        }

        public List<BilanVehicule> getBilans() {
            return bilans;
        }

        public long getDureeArretMs() {
            return dureeArretMs;
        }
    }

    public ResultatSimulation lancerMode1FluxContinu(Scanner scanner, Consumer<String> afficheur) {
        throw new UnsupportedOperationException("À implémenter dans le ticket T12");
    }

    public void lancerMode2DemoVerrou(Consumer<String> afficheur) {
        throw new UnsupportedOperationException("À implémenter dans le ticket T12");
    }

    public void lancerMode3EvacuationUrgence(Consumer<String> afficheur) {
        throw new UnsupportedOperationException("À implémenter dans le ticket T12");
    }

    public void lancerMode4OuvertureSynchronisee(Consumer<String> afficheur) {
        throw new UnsupportedOperationException("À implémenter dans le ticket T12");
    }
}
