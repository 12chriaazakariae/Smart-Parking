package com.emsi.smartparking.engine;

import com.emsi.smartparking.model.Place;

import java.time.LocalTime;

/**
 * Résultat immuable d'une attribution de place réussie par MoteurParking.
 * Ticket ClickUp : [T09] — Cœur Concurrent MoteurParking & AllocationPlace.
 */
public final class AllocationPlace {

    public AllocationPlace(Place place, boolean deuxiemePosition, long tempsAttenteMs, LocalTime heureEntree) {
        // TODO [T09] : Initialiser tous les champs private final
        throw new UnsupportedOperationException("À implémenter dans le ticket T09");
    }

    public Place getPlace() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T09");
    }

    public boolean isDeuxiemePosition() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T09");
    }

    public long getTempsAttenteMs() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T09");
    }

    public LocalTime getHeureEntree() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T09");
    }
}
