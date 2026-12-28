package com.emsi.smartparking.engine;

import java.time.LocalTime;

/**
 * Événement horodaté 100 % immuable publié sur CanalEvenements.
 * Enum TypeEvenement définitif dès [T02] ; implémentation complète dans [T06].
 */
public final class EvenementParking {

    public enum TypeEvenement {
        CAPTEUR_ENTREE,
        BARRIERE,
        ENTREE_NORMALE,
        ENTREE_EV,
        EXCEPTION_2EME_POS,
        ATTENTE_EV,
        PING_PONG,
        SORTIE,
        ABANDON,
        SYSTEME,
        ALERTE
    }

    public EvenementParking(String source, String matricule, TypeEvenement type, String message) {
        // TODO [T06] : Initialiser horodatage = LocalTime.now() et tous les champs private final
        throw new UnsupportedOperationException("À implémenter dans le ticket T06");
    }

    public LocalTime getHorodatage() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T06");
    }

    public String getSource() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T06");
    }

    public String getMatricule() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T06");
    }

    public TypeEvenement getType() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T06");
    }

    public String getMessage() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T06");
    }

    public String formater() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T06");
    }
}
