package com.emsi.smartparking.analytics;

import com.emsi.smartparking.engine.MoteurParking;
import com.emsi.smartparking.model.CoteEntree;
import com.emsi.smartparking.model.Ticket;
import com.emsi.smartparking.simulation.BilanVehicule;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * Module analytique 100 % API Streams (ZÉRO boucle for).
 * Tickets ClickUp : [T08] (5 méthodes de base) & [T13] (rapport complet + parallelStream + filtres).
 */
public class ServiceStatistiques {

    public List<Ticket> extraireTousLesTickets(MoteurParking moteur) {
        throw new UnsupportedOperationException("À implémenter dans le ticket T08");
    }

    public double calculerRecetteTotaleSum(List<Ticket> tickets) {
        throw new UnsupportedOperationException("À implémenter dans le ticket T08");
    }

    public double calculerRecetteTotaleReduce(List<Ticket> tickets) {
        throw new UnsupportedOperationException("À implémenter dans le ticket T08");
    }

    public Map<CoteEntree, Long> repartitionParCote(List<Ticket> tickets) {
        throw new UnsupportedOperationException("À implémenter dans le ticket T08");
    }

    public Set<String> immatriculationsUniques(List<Ticket> tickets) {
        throw new UnsupportedOperationException("À implémenter dans le ticket T08");
    }

    public Map<Boolean, List<Ticket>> partitionnerDeuxiemePosition(List<Ticket> tickets) {
        throw new UnsupportedOperationException("À implémenter dans le ticket T13");
    }

    public Map<Boolean, Long> partitionnerEvVsStandard(List<Ticket> tickets) {
        throw new UnsupportedOperationException("À implémenter dans le ticket T13");
    }

    public Map<Integer, Double> recetteParPlace(List<Ticket> tickets) {
        throw new UnsupportedOperationException("À implémenter dans le ticket T13");
    }

    public String listeVehiculesDeuxiemePosition(List<Ticket> tickets) {
        throw new UnsupportedOperationException("À implémenter dans le ticket T13");
    }

    public List<Ticket> top3Recettes(List<Ticket> tickets) {
        throw new UnsupportedOperationException("À implémenter dans le ticket T13");
    }

    public Optional<Ticket> deuxiemePlusLongSejour(List<Ticket> tickets) {
        throw new UnsupportedOperationException("À implémenter dans le ticket T13");
    }

    public List<String> rechercherParCritere(
            List<Ticket> tickets,
            Predicate<Ticket> critere,
            Function<Ticket, String> formateur) {
        throw new UnsupportedOperationException("À implémenter dans le ticket T13");
    }

    public void afficherRapportComplet(
            MoteurParking moteur,
            List<BilanVehicule> bilans,
            Consumer<String> afficheur) {
        throw new UnsupportedOperationException("À implémenter dans le ticket T13");
    }
}
