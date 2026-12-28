package com.emsi.smartparking.model;

import com.emsi.smartparking.exception.PlaceIncompatibleException;

import java.util.List;
import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Emplacement fixe du parking (#1..#8 STANDARD, #9..#10 EV).
 * Possède son ReentrantLock(true) individuel, un éventuel véhicule en 2ème position
 * et un Semaphore(0) de dégagement Ping/Pong.
 * Ticket ClickUp : [T05] — Barrières (Semaphore(1)) & Places (ReentrantLock + Semaphore(0)).
 */
public class Place {

    public Place(int numero, TypePlace typePlace) {
        // TODO [T05] : Initialiser numero, typePlace, ReentrantLock(true), ArrayList<Ticket>, Semaphore(0)
        throw new UnsupportedOperationException("À implémenter dans le ticket T05");
    }

    public int getNumero() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T05");
    }

    public TypePlace getTypePlace() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T05");
    }

    public ReentrantLock getVerrouPlace() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T05");
    }

    public boolean estLibre() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T05");
    }

    public boolean aDoubleFile() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T05");
    }

    public Vehicule getOccupantPrincipal() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T05");
    }

    public Vehicule getOccupantDoubleFile() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T05");
    }

    public Semaphore getSignalDegagement() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T05");
    }

    public boolean isPrincipalEnAttenteDegagement() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T05");
    }

    public void setPrincipalEnAttenteDegagement(boolean principalEnAttenteDegagement) {
        throw new UnsupportedOperationException("À implémenter dans le ticket T05");
    }

    public long getTempsRestantMs() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T05");
    }

    public boolean peutAccueillirDoubleFile(long dureeArriveeMs, long margeMs) {
        throw new UnsupportedOperationException("À implémenter dans le ticket T05");
    }

    public void installerPrincipal(Vehicule vehicule) throws PlaceIncompatibleException {
        throw new UnsupportedOperationException("À implémenter dans le ticket T05");
    }

    public void installerDoubleFile(Vehicule vehicule) throws PlaceIncompatibleException {
        throw new UnsupportedOperationException("À implémenter dans le ticket T05");
    }

    public void libererPrincipal() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T05");
    }

    public void libererDoubleFile() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T05");
    }

    public void ajouterTicket(Ticket ticket) {
        throw new UnsupportedOperationException("À implémenter dans le ticket T05");
    }

    public List<Ticket> getHistorique() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T05");
    }

    public String decrireEtat() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T05");
    }
}
