package com.emsi.smartparking.simulation;

import com.emsi.smartparking.model.Vehicule;

import java.util.function.Supplier;

/**
 * Stratégies Lambdas de choix de place (Gauche->Droite, Droite->Gauche, EV)
 * et générateur réaliste Supplier<Vehicule>.
 * Ticket ClickUp : [T07] — Stratégies Lambdas, Supplier<Vehicule> & BilanVehicule.
 */
public final class StrategiesPredefinies {

    private StrategiesPredefinies() {
    }

    public static final StrategieChoixPlace GAUCHE_VERS_DROITE = (vehicule, places) -> {
        throw new UnsupportedOperationException("À implémenter dans le ticket T07");
    };

    public static final StrategieChoixPlace DROITE_VERS_GAUCHE = (vehicule, places) -> {
        throw new UnsupportedOperationException("À implémenter dans le ticket T07");
    };

    public static final StrategieChoixPlace BORNE_EV = (vehicule, places) -> {
        throw new UnsupportedOperationException("À implémenter dans le ticket T07");
    };

    public static StrategieChoixPlace pourVehicule(Vehicule vehicule) {
        throw new UnsupportedOperationException("À implémenter dans le ticket T07");
    }

    public static Supplier<Vehicule> creerGenerateurVehicules() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T07");
    }

    public static void reinitialiserCompteurPlaque() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T07");
    }
}
