package com.emsi.smartparking.simulation;

import com.emsi.smartparking.engine.IParkingOperations;
import com.emsi.smartparking.model.Vehicule;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.function.Supplier;

/**
 * Thread producteur continu injectant des TacheVehicule dans le pool fixe (ExecutorService).
 * Ticket ClickUp : [T11] — Cycle Véhicule (Callable) & GenerateurTrafic (Pool 32).
 */
public class GenerateurTrafic {

    public GenerateurTrafic(
            IParkingOperations moteur,
            ExecutorService poolVehicules,
            Supplier<Vehicule> fournisseurVehicules,
            long intervalleMinMs,
            long intervalleMaxMs) {
        // TODO [T11] : Initialiser les champs et créer "Thread-GenerateurTrafic"
        throw new UnsupportedOperationException("À implémenter dans le ticket T11");
    }

    public void demarrer() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T11");
    }

    public void arreterProprement() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T11");
    }

    public List<Future<BilanVehicule>> getFuturesSoumisCopie() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T11");
    }
}
