package com.emsi.smartparking.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
public final class Ticket {
    private static final AtomicInteger GENERATEUR_ID = new AtomicInteger(1);
    private static final DateTimeFormatter FORMAT_HEURE = DateTimeFormatter.ofPattern("HH:mm:ss");
    private final int idTicket;
    private final String immatriculation;
    private final String categorie;
    private final CoteEntree coteEntree;
    private final int numeroPlace;
    private final TypePlace typePlace;
    private final boolean electrique;
    private final boolean deuxiemePosition;
    private final long tempsAttenteMs;
    private final long dureeStationnementMs;
    private final double coutDh;
    private final LocalDateTime horodatageSortie;
    public Ticket( String immatriculation, String categorie, CoteEntree coteEntree, int numeroPlace, TypePlace typePlace, boolean electrique, boolean deuxiemePosition, long tempsAttenteMs, long dureeStationnementMs, double coutDh, LocalDateTime horodatageSortie) {
        this.idTicket = GENERATEUR_ID.getAndIncrement();
        this.immatriculation = Objects.requireNonNull(immatriculation, "Immatriculation obligatoire");
        this.categorie = Objects.requireNonNull(categorie, "Catégorie obligatoire");
        this.coteEntree = Objects.requireNonNull(coteEntree, "Côté d'entrée obligatoire");
        this.numeroPlace = numeroPlace;
        this.typePlace = Objects.requireNonNull(typePlace, "Type de place obligatoire");
        this.electrique = electrique;
        this.deuxiemePosition = deuxiemePosition;
        this.tempsAttenteMs = Math.max(0L, tempsAttenteMs);
        this.dureeStationnementMs = Math.max(0L, dureeStationnementMs);
        this.coutDh = Math.max(0.0, coutDh);
        this.horodatageSortie = horodatageSortie != null ? horodatageSortie : LocalDateTime.now();
    }

    public static void reinitialiserCompteurId() {
        GENERATEUR_ID.set(1);
    }
    public int getIdTicket(){
        return idTicket;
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
    public int getNumeroPlace() {
        return numeroPlace;
    }
    public TypePlace getTypePlace() {
        return typePlace;
    }
    public boolean isElectrique() {
        return electrique;
    }
    public boolean isDeuxiemePosition() {
        return deuxiemePosition;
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
    public LocalDateTime getHorodatageSortie() {
        return horodatageSortie;
    }
    @Override
    public String toString(){
        return String.format("Ticket#%03d | %s (%s) | Entrée=%s | Place #%d (%s%s) | Attente=%dms | Durée=%.2fh | Coût=%.2f DH | Sortie=%s", idTicket, immatriculation, categorie, coteEntree, numeroPlace, typePlace, deuxiemePosition ? ", 2ème pos" : "", tempsAttenteMs, (double) dureeStationnementMs / Vehicule.MS_PAR_HEURE_SIMULEE, coutDh, horodatageSortie.format(FORMAT_HEURE));
    }
}