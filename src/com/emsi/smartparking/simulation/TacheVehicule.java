package com.emsi.smartparking.simulation;

import com.emsi.smartparking.engine.IParkingOperations;
import com.emsi.smartparking.model.Vehicule;

import java.util.concurrent.Callable;

/**
 * Cycle de vie complet d'un véhicule exécuté en parallèle via ExecutorService :
 * Capteur -> demanderPlace() -> barriereEntree.franchir() -> sleep() -> libererPlace() -> barriereSortie.franchir().
 * Ticket ClickUp : [T11] — Cycle Véhicule (Callable) & GenerateurTrafic (Pool 32).
 */
public class TacheVehicule implements Callable<BilanVehicule> {

    public TacheVehicule(Vehicule vehicule, IParkingOperations moteur) {
        // TODO [T11] : Déléguer avec StrategiesPredefinies.pourVehicule(vehicule)
        throw new UnsupportedOperationException("À implémenter dans le ticket T11");
    }

    public TacheVehicule(Vehicule vehicule, IParkingOperations moteur, StrategieChoixPlace strategie) {
        // TODO [T11] : Stocker vehicule, moteur, strategie
        throw new UnsupportedOperationException("À implémenter dans le ticket T11");
    }

    @Override
    public BilanVehicule call() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T11");
    }
}
