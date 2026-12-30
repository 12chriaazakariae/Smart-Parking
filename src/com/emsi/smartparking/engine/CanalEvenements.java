package com.emsi.smartparking.engine;

import java.util.LinkedList;

/**
 * File bornée Producteur-Consommateur : synchronized + while + wait() + notifyAll().
 * Ticket ClickUp : [T06].
 */
public class CanalEvenements {

    private final LinkedList<EvenementParking> file = new LinkedList<>();
    private final int capaciteMax;
    private boolean ferme = false;

    public CanalEvenements(int capaciteMax) {
        this.capaciteMax = capaciteMax;
    }

    public synchronized void publier(EvenementParking evenement) {
        while (file.size() >= capaciteMax && !ferme) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
        if (ferme) {
            return;
        }
        file.addLast(evenement);
        notifyAll();
    }

    public synchronized EvenementParking consommer() throws InterruptedException {
        while (file.isEmpty() && !ferme) {
            wait();
        }
        if (file.isEmpty()) {
            return null;
        }
        EvenementParking evenement = file.removeFirst();
        notifyAll();
        return evenement;
    }

    public synchronized void fermer() {
        ferme = true;
        notifyAll();
    }

    public synchronized int taille() {
        return file.size();
    }

    public synchronized boolean estFerme() {
        return ferme;
    }
}
