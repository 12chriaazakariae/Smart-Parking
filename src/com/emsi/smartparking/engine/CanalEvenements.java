package com.emsi.smartparking.engine;

/**
 * File bornée Producteur-Consommateur implémentée exclusivement avec
 * synchronized + while + wait() + notifyAll() (programme EMSI TD9 — zéro BlockingQueue).
 * Ticket ClickUp : [T06] — Journal Asynchrone Producteur-Consommateur.
 */
public class CanalEvenements {

    public CanalEvenements(int capaciteMax) {
        // TODO [T06] : Initialiser LinkedList<EvenementParking>, capaciteMax, ferme = false
        throw new UnsupportedOperationException("À implémenter dans le ticket T06");
    }

    public synchronized void publier(EvenementParking evenement) {
        throw new UnsupportedOperationException("À implémenter dans le ticket T06");
    }

    public synchronized EvenementParking consommer() throws InterruptedException {
        throw new UnsupportedOperationException("À implémenter dans le ticket T06");
    }

    public synchronized void fermer() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T06");
    }

    public synchronized int taille() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T06");
    }

    public synchronized boolean estFerme() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T06");
    }
}
