package com.emsi.smartparking.simulation;

import com.emsi.smartparking.model.Place;
import com.emsi.smartparking.model.Vehicule;

import java.util.Map;
import java.util.Optional;

/**
 * Interface fonctionnelle (Lambda) définissant la politique de choix d'une place libre.
 * Définitif dès [T02] — Base Zéro Compilable.
 */
@FunctionalInterface
public interface StrategieChoixPlace {

    Optional<Place> choisirPlace(Vehicule vehicule, Map<Integer, Place> places);
}
