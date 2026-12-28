package com.emsi.smartparking.simulation;

import com.emsi.smartparking.model.CoteEntree;
import com.emsi.smartparking.model.StatutVehicule;

/**
 * Résultat immuable retourné par Future<BilanVehicule> à la fin d'une TacheVehicule.
 * Ticket ClickUp : [T07] — Stratégies Lambdas, Supplier<Vehicule> & BilanVehicule.
 */
public final class BilanVehicule {

    public BilanVehicule(
            String immatriculation,
            String categorie,
            CoteEntree coteEntree,
            StatutVehicule statutFinal,
            int numeroPlace,
            boolean deuxiemePosition,
            long tempsAttenteMs,
            long dureeStationnementMs,
            double coutDh,
            String message) {
        // TODO [T07] : Initialiser tous les champs private final
        throw new UnsupportedOperationException("À implémenter dans le ticket T07");
    }

    public String getImmatriculation() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T07");
    }

    public String getCategorie() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T07");
    }

    public CoteEntree getCoteEntree() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T07");
    }

    public StatutVehicule getStatutFinal() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T07");
    }

    public int getNumeroPlace() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T07");
    }

    public boolean isDeuxiemePosition() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T07");
    }

    public long getTempsAttenteMs() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T07");
    }

    public long getDureeStationnementMs() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T07");
    }

    public double getCoutDh() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T07");
    }

    public String getMessage() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T07");
    }
}
