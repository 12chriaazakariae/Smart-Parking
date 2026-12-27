package com.emsi.smartparking.model;

/**
 * Barrière physique motorisée (Entrée Gauche, Entrée Droite ou Sortie).
 * Protégée par Semaphore(1, true) FIFO + compteur de passages LongAdder.
 * Ticket ClickUp : [T05] — Barrières (Semaphore(1)) & Places (ReentrantLock + Semaphore(0)).
 */
public class Barriere {

    public enum EtatBarriere {
        OUVERTE,
        FERMEE
    }

    public Barriere(String nom) {
        // TODO [T05] : Initialiser nom, Semaphore(1, true), LongAdder, EtatBarriere.FERMEE
        throw new UnsupportedOperationException("À implémenter dans le ticket T05");
    }

    /**
     * Fait passer physiquement un véhicule sous la barrière (1 voiture à la fois, ordre FIFO).
     * Le release() doit être garanti dans finally.
     */
    public void franchir(Vehicule vehicule, long tempsPassageMs) throws InterruptedException {
        throw new UnsupportedOperationException("À implémenter dans le ticket T05");
    }

    public String getNom() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T05");
    }

    public EtatBarriere getEtat() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T05");
    }

    public boolean estOccupee() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T05");
    }

    public int getLongueurFile() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T05");
    }

    public long getNombrePassages() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T05");
    }

    public String getVehiculeEnPassage() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T05");
    }
}
