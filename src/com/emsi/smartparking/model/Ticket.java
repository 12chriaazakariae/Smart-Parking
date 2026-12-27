package com.emsi.smartparking.model;

import java.time.LocalTime;

/**
 * Ticket de stationnement 100 % immuable (classe final, aucun setter, ID généré par AtomicInteger).
 * Ticket ClickUp : [T04] — Modèle POO Véhicules & Ticket Immuable.
 */
public final class Ticket {

    public Ticket(
            String immatriculation,
            String categorieVehicule,
            CoteEntree coteEntree,
            int numeroPlace,
            TypePlace typePlace,
            boolean deuxiemePosition,
            long tempsAttenteMs,
            long dureeStationnementMs,
            double coutDh,
            LocalTime heureEntree,
            LocalTime heureSortie) {
        // TODO [T04] : Initialiser tous les champs private final + ID via AtomicInteger.getAndIncrement()
        throw new UnsupportedOperationException("À implémenter dans le ticket T04");
    }

    public static void reinitialiserCompteurId() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T04");
    }

    public int getId() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T04");
    }

    public String getImmatriculation() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T04");
    }

    public String getCategorieVehicule() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T04");
    }

    public CoteEntree getCoteEntree() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T04");
    }

    public int getNumeroPlace() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T04");
    }

    public TypePlace getTypePlace() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T04");
    }

    public boolean isDeuxiemePosition() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T04");
    }

    public long getTempsAttenteMs() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T04");
    }

    public long getDureeStationnementMs() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T04");
    }

    public double getCoutDh() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T04");
    }

    public LocalTime getHeureEntree() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T04");
    }

    public LocalTime getHeureSortie() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T04");
    }
}
