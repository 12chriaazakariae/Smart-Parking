package com.emsi.smartparking.simulation;

import com.emsi.smartparking.model.CoteEntree;
import com.emsi.smartparking.model.Place;
import com.emsi.smartparking.model.TypePlace;
import com.emsi.smartparking.model.Vehicule;
import com.emsi.smartparking.model.VehiculeElectrique;
import com.emsi.smartparking.model.VehiculeStandard;

import java.util.Comparator;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;
/**
 * Stratégies Lambdas de choix de place (Gauche->Droite, Droite->Gauche, EV)
 * et générateur réaliste Supplier<Vehicule>.
 * Ticket ClickUp : [T07] — Stratégies Lambdas, Supplier<Vehicule> & BilanVehicule.
 */
public final class StrategiesPredefinies {

    private static final AtomicInteger COMPTEUR_PLAQUE = new AtomicInteger(1);

    private StrategiesPredefinies() {
    }

    public static final StrategieChoixPlace GAUCHE_VERS_DROITE = (vehicule, places) -> {
        if (places == null){
            return Optional.empty();
        }
        return places.values().stream().filter(place -> place.getTypePlace() == TypePlace.STANDARD).filter(Place::estLibre).sorted(Comparator.comparing(Place::getNumero)).findFirst();
    };

    public static final StrategieChoixPlace DROITE_VERS_GAUCHE = (vehicule, places) -> {
        if (places == null){
            return Optional.empty();
        }
        return places.values().stream().filter(place -> place.getTypePlace() == TypePlace.STANDARD).filter(Place::estLibre).sorted(Comparator.comparing(Place::getNumero).reversed()).findFirst();
    };

    public static final StrategieChoixPlace BORNE_EV = (vehicule, places) -> {
        if (places == null){
            return Optional.empty();
        }
        return places.values().stream().filter(place -> place.getTypePlace() == TypePlace.EV).filter(Place::estLibre).sorted(Comparator.comparing(Place::getNumero)).findFirst();
    };

    public static StrategieChoixPlace pourVehicule(Vehicule vehicule) {
        Objects.requireNonNull(vehicule, "Le véhicule ne peut pas être null");
        if (vehicule.getTypePlaceRequis()== TypePlace.EV){
            return BORNE_EV;
        }
        return vehicule.getCoteEntree() == CoteEntree.DROITE ? DROITE_VERS_GAUCHE : GAUCHE_VERS_DROITE;
    }

    public static Supplier<Vehicule> creerGenerateurVehicules() {
        return () ->{
            ThreadLocalRandom random = ThreadLocalRandom.current();
            int numero = COMPTEUR_PLAQUE.getAndIncrement();
            CoteEntree coteEntree = random.nextBoolean() ? CoteEntree.GAUCHE : CoteEntree.DROITE;
            long patienceMs = random.nextLong(900L,2401L);
            if (random.nextDouble()< 0.28){
                long dureeEvMs = random.nextLong(4000L, 8501L);
                String plaqueEv = String.format("EV-%03d", numero);
                return new VehiculeElectrique(plaqueEv, coteEntree, dureeEvMs, patienceMs);
            }
            boolean longSejour = random.nextDouble()<0.55;
            long dureeStdMs = longSejour ? random.nextLong(7000L, 10001L) : random.nextLong(1000L, 2101L);
            String plaqueStd = String.format("STD-%03d",numero);
            return new VehiculeStandard(plaqueStd, coteEntree, dureeStdMs, patienceMs);

        };
    }

    public static void reinitialiserCompteurPlaque() {
        COMPTEUR_PLAQUE.set(1);
    }
}
