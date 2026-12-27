package com.emsi.smartparking.engine;

import java.util.function.Consumer;

/**
 * Thread consommateur ("Thread-Journal") lisant CanalEvenements jusqu'à sa fermeture propre (join).
 * Ticket ClickUp : [T06] — Journal Asynchrone Producteur-Consommateur.
 */
public class ServiceJournal {

    public ServiceJournal(CanalEvenements canal, Consumer<String> afficheur) {
        // TODO [T06] : Créer le Thread consommateur nommé "Thread-Journal"
        throw new UnsupportedOperationException("À implémenter dans le ticket T06");
    }

    public void demarrer() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T06");
    }

    public void arreterProprement() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T06");
    }
}
