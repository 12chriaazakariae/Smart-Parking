package com.emsi.smartparking.simulation;

import com.emsi.smartparking.model.CoteEntree;
import com.emsi.smartparking.model.StatutVehicule;
import com.emsi.smartparking.model.Vehicule;

import java.util.Objects;

/**
 * Résultat immuable retourné par Future<BilanVehicule> à la fin d'une TacheVehicule.
 * Ticket ClickUp : [T07] — Stratégies Lambdas, Supplier<Vehicule> & BilanVehicule.
 */
public final class BilanVehicule {

     private final String immatriculation;
    private final String categorie;
    private final CoteEntree coteEntree;
    private final StatutVehicule statutFinal;
    private final int numeroPlace;
    private final boolean deuxiemePosition;
    private final long tempsAttenteMs;
    private final long dureeStationnementMs;
    private final double coutDh;
    private final String message;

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
        this.immatriculation = Objects.requireNonNull(immatriculation, "Immatriculation Obligatoire");
        this.categorie = Objects.requireNonNull(categorie, "Catégorie obligatoire");
        this.coteEntree = Objects.requireNonNull(coteEntree, "Côté d'entrée obligatoire");
        this.statutFinal = Objects.requireNonNull(statutFinal, "Statut final obligatoire");
        this.numeroPlace = numeroPlace;
        this.deuxiemePosition = deuxiemePosition;
        this.tempsAttenteMs = Math.max(0L, tempsAttenteMs);
        this.dureeStationnementMs = Math.max(0L, dureeStationnementMs);
        this.coutDh = Math.max(0.0, coutDh);
        this.message = message != null ? message : "";

    }

    public String getImmatriculation() {
        return immatriculation;
    }

    public String getCategorie() {
        return categorie;
    }

    public CoteEntree getCoteEntree() {
        return coteEntree;
    }

    public StatutVehicule getStatutFinal() {
        return statutFinal;
    }

    public int getNumeroPlace() {
        return numeroPlace;
    }

    public boolean isDeuxiemePosition() {
        return  deuxiemePosition;
    }

    public long getTempsAttenteMs() {
        return tempsAttenteMs;
    }

    public long getDureeStationnementMs() {
        return dureeStationnementMs;
    }

    public double getCoutDh() {
        return coutDh;
    }

    public String getMessage() {
        return message;
    }
    @Override public String toString(){
        String infoPlace = numeroPlace == -1 ? "Aucune (abandon)" : "#" +numeroPlace + (deuxiemePosition ? "(2ème pos)" : "");
        return String.format( "Bilan[%s (%s) | %s | Statut=%s | Place=%s | Attente=%dms | Durée=%.2fh | Coût=%.2f DH | %s]", immatriculation, categorie, coteEntree , statutFinal, infoPlace, tempsAttenteMs, (double) dureeStationnementMs / Vehicule.MS_PAR_HEURE_SIMULEE, coutDh, message );
    }
}
