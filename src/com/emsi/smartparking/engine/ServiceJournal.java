package com.emsi.smartparking.engine;

import java.util.function.Consumer;

/**
 * Thread consommateur ("Thread-Journal") lisant CanalEvenements jusqu'à sa fermeture propre (join).
 * Ticket ClickUp : [T06].
 */
public class ServiceJournal {

    private final CanalEvenements canal;
    private final Consumer<String> afficheur;
    private final Thread thread;

    public ServiceJournal(CanalEvenements canal, Consumer<String> afficheur) {
        this.canal = canal;
        this.afficheur = afficheur;
        this.thread = new Thread(this::consommerJournal, "Thread-Journal");
    }

    public void demarrer() {
        thread.start();
    }

    private void consommerJournal() {
        try {
            EvenementParking evenement = canal.consommer();
            while (evenement != null) {
                afficheur.accept(evenement.formater());
                evenement = canal.consommer();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void arreterProprement() {
        canal.fermer();
        try {
            thread.join(2000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
