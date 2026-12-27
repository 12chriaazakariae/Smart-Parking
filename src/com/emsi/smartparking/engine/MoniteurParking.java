package com.emsi.smartparking.engine;

import java.util.function.Consumer;

/**
 * Thread d'observation périodique strictement non-bloquant (ReentrantLock.tryLock()).
 * Ticket ClickUp : [T10] — Observateur Temps Réel MoniteurParking (tryLock).
 */
public final class MoniteurParking {

    public MoniteurParking(MoteurParking moteur, Consumer<String> afficheur, long intervalleMs) {
        // TODO [T10] : Créer le Thread nommé "Thread-Moniteur"
        throw new UnsupportedOperationException("À implémenter dans le ticket T10");
    }

    public void demarrer() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T10");
    }

    public void arreterProprement() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T10");
    }

    public String construireInstantanee() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T10");
    }
}
