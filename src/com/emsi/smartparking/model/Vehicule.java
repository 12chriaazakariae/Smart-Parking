package com.emsi.smartparking.model;

/**
 * Classe abstraite mère de la hiérarchie des véhicules (POO : héritage, polymorphisme).
 * Échelle verrouillée : 1000 ms = 1 heure simulée ; court séjour <= 2500 ms (2.5h).
 * Ticket ClickUp : [T04] — Modèle POO Véhicules & Ticket Immuable.
 */
public abstract class Vehicule {

    /** 1 heure simulée = 1000 millisecondes en temps réel (contrat verrouillé). */
    public static final long MS_PAR_HEURE_SIMULEE = 1000L;

    /** Seuil maximal d'un court séjour : 2h30 simulées (contrat verrouillé). */
    public static final long SEUIL_COURT_SEJOUR_MS = 2500L;

    protected Vehicule(
            String immatriculation,
            CoteEntree coteEntree,
            long dureePrevueMs,
            long patienceMaxMs,
            double tarifHoraireDh) {
        // TODO [T04] : Initialiser les champs immuables et les champs volatile (statut = EN_FILE)
    }

    public abstract TypePlace getTypePlaceRequis();

    public abstract String getCategorie();

    public abstract boolean estEligibleDeuxiemePosition();

    public boolean estCourtSejour() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T04");
    }

    public void marquerDebutStationnement(long maintenantMs, boolean deuxiemePosition) {
        throw new UnsupportedOperationException("À implémenter dans le ticket T04");
    }

    public long getTempsRestantMs() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T04");
    }

    public double calculerCout(long dureeReelleMs, boolean deuxiemePosition) {
        throw new UnsupportedOperationException("À implémenter dans le ticket T04");
    }

    public String getImmatriculation() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T04");
    }

    public CoteEntree getCoteEntree() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T04");
    }

    public long getDureePrevueMs() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T04");
    }

    public long getPatienceMaxMs() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T04");
    }

    public double getTarifHoraireDh() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T04");
    }

    public long getHeureArriveeMs() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T04");
    }

    public long getHeureEntreePlaceMs() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T04");
    }

    public long getHeureSortiePrevueMs() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T04");
    }

    public StatutVehicule getStatut() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T04");
    }

    public void setStatut(StatutVehicule statut) {
        throw new UnsupportedOperationException("À implémenter dans le ticket T04");
    }

    public double getDureePrevueHeures() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T04");
    }
}
