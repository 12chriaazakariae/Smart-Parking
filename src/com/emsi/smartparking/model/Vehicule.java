package com.emsi.smartparking.model;
import java.util.Objects;
public abstract class Vehicule {
    public static final long MS_PAR_HEURE_SIMULEE = 1000L;
    public static final long SEUIL_COURT_SEJOUR_MS = 2500L;
    private final String immatriculation;
    private final CoteEntree coteEntree;
    private final long dureePrevueMs;
    private final long patienceMaxMs;
    private final double tarifHoraire;
    // volatile : lir par  moteur/moniteur et modifiés par le thread véhicule 
    private volatile long heureEntreePlaceMs;
    private volatile long heureSortiePrevueMs;
    private volatile StatutVehicule statut;
    protected Vehicule(
            String immatriculation,
            CoteEntree coteEntree,
            long dureePrevueMs,
            long patienceMaxMs,
            double tarifHoraire) {
        this.immatriculation = Objects.requireNonNull(immatriculation, "Immatriculation obligatoire");
        this.coteEntree = Objects.requireNonNull(coteEntree, "Côté d'entrée obligatoire");
        if (dureePrevueMs <= 0L) {
            throw new IllegalArgumentException("La durée prévue doit être strictement positive");
        }
        if (patienceMaxMs < 0L) {
            throw new IllegalArgumentException("La patience maximale ne peut pas être négative");
        }
        this.dureePrevueMs = dureePrevueMs;
        this.patienceMaxMs = patienceMaxMs;
        this.tarifHoraire = tarifHoraire;
        this.statut = StatutVehicule.EN_FILE;
    }
    public abstract TypePlace getTypePlaceRequis();
    public abstract String getCategorie();
    public abstract boolean estEligibleDeuxiemePosition();
    public boolean estCourtSejour() {
        return dureePrevueMs <= SEUIL_COURT_SEJOUR_MS;
    }
    public void marquerDebutStationnement(long heureDebutMs, boolean deuxiemePosition) {
        this.heureEntreePlaceMs = heureDebutMs;
        this.heureSortiePrevueMs = heureDebutMs + this.dureePrevueMs;
        this.statut = deuxiemePosition ? StatutVehicule.GARE_2EME_POS : StatutVehicule.GARE_NORMAL;
    }
    public long getTempsRestantMs() {
        if (heureSortiePrevueMs == 0L) {
            return 0L;
        }
        return Math.max(0L, heureSortiePrevueMs - System.currentTimeMillis());
    }
    public double calculerCout(long dureeMs, boolean est2emePos) {
        double heures = Math.max(0.5, (double) Math.max(0L, dureeMs) / MS_PAR_HEURE_SIMULEE);
        double cout = heures * tarifHoraire;
        if (est2emePos) {
            cout *= 0.90; // Remise de 10 % en 2ème position
        }
        return Math.round(cout * 100.0) / 100.0;
    }
    public String getImmatriculation() {
        return immatriculation;
    }
    public CoteEntree getCoteEntree() {
        return coteEntree;
    }
    public long getDureePrevueMs() {
        return dureePrevueMs;
    }
    public long getPatienceMaxMs() {
        return patienceMaxMs;
    }
    public double getTarifHoraire() {
        return tarifHoraire;
    }
    public long getHeureEntreePlaceMs() {
        return heureEntreePlaceMs;
    }
    public long getHeureSortiePrevueMs() {
        return heureSortiePrevueMs;
    }
    public StatutVehicule getStatut() {
        return statut;
    }
    public void setStatut(StatutVehicule statut) {
        this.statut = Objects.requireNonNull(statut, "Statut obligatoire");
    }
    @Override
    public String toString() {
        return String.format(
                "%s[%s, %s, %.1fh, statut=%s]", getCategorie(), immatriculation, coteEntree, (double) dureePrevueMs / MS_PAR_HEURE_SIMULEE, statut);
    }
}
