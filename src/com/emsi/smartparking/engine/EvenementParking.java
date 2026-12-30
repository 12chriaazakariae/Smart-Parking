package com.emsi.smartparking.engine;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 * Événement horodaté 100 % immuable publié sur CanalEvenements.
 * Ticket ClickUp : [T06].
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

    private final LocalTime horodatage;
    private final String source;
    private final String matricule;
    private final TypeEvenement type;
    private final String message;

    public EvenementParking(String source, String matricule, TypeEvenement type, String message) {
        this.horodatage = LocalTime.now();
        this.source = source;
        this.matricule = matricule;
        this.type = type;
        this.message = message;
    }

    public LocalTime getHorodatage() {
        return horodatage;
    }

    public String getSource() {
        return source;
    }

    public String getMatricule() {
        return matricule;
    }

    public TypeEvenement getType() {
        return type;
    }

    public String getMessage() {
        return message;
    }

    public String formater() {
        DateTimeFormatter format = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");
        return String.format("%s | %-15s | %-10s | %-18s | %s",
                horodatage.format(format), source, matricule, type, message);
    }
}
