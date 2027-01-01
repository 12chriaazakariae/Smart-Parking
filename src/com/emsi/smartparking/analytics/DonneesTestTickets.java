package com.emsi.smartparking.analytics;

import com.emsi.smartparking.model.CoteEntree;
import com.emsi.smartparking.model.Ticket;
import com.emsi.smartparking.model.TypePlace;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

/**
 * Jeu de 20 tickets fictifs variés (Gauche/Droite, Standard/EV, normal/2ème position,
 * plusieurs places, 2 véhicules qui reviennent).
 * Il permet de tester les Streams sans attendre le moteur multithreadé (T09).
 * 1000 ms = 1 heure simulée. 2ème position : Standard court séjour uniquement.
 * Ticket ClickUp : [T08].
 */
public final class DonneesTestTickets {

    private static final CoteEntree G = CoteEntree.GAUCHE;
    private static final CoteEntree D = CoteEntree.DROITE;

    /** Classe utilitaire : on interdit de créer un objet. */
    private DonneesTestTickets() {
    }

    /** Retourne les 20 tickets fictifs utilisés pour tester les Streams. */
    public static List<Ticket> generer20Tickets() {
        return Arrays.asList(
                standard("1001-A-40", G, 1, false, 0L, 8000L),
                standard("1002-B-40", D, 8, false, 0L, 7500L),
                standard("1003-A-40", G, 2, false, 100L, 9000L),
                standard("1004-C-40", D, 7, false, 0L, 2000L),
                electrique("2001-E-40", G, 9, 0L, 5000L),
                electrique("2002-E-40", D, 10, 0L, 6000L),
                standard("1005-A-40", G, 3, false, 200L, 1500L),
                standard("1006-B-40", D, 6, false, 0L, 10000L),
                standard("1007-D-40", G, 1, true, 0L, 1200L),
                standard("1008-A-40", D, 8, true, 0L, 1000L),
                electrique("2003-E-40", G, 9, 900L, 4000L),
                standard("1009-C-40", D, 5, false, 300L, 8500L),
                standard("1010-B-40", G, 4, false, 0L, 2400L),
                standard("1011-A-40", D, 2, true, 0L, 1800L),
                electrique("2004-E-40", D, 10, 1100L, 8500L),
                standard("1012-D-40", G, 3, false, 0L, 7000L),
                standard("1001-A-40", D, 4, false, 0L, 2100L),
                electrique("2001-E-40", G, 9, 500L, 4500L),
                standard("1013-B-40", G, 7, true, 0L, 1400L),
                standard("1014-C-40", D, 6, false, 400L, 9500L)
        );
    }

    /** Raccourci pour un véhicule Standard (10 DH/h). */
    private static Ticket standard(String immatriculation, CoteEntree cote, int place,
                                   boolean deuxiemePosition, long attenteMs, long dureeMs) {
        return creer(immatriculation, "STANDARD", cote, place, TypePlace.STANDARD,
                deuxiemePosition, attenteMs, dureeMs, 10.0);
    }

    /** Raccourci pour un véhicule électrique (15 DH/h, jamais en 2ème position). */
    private static Ticket electrique(String immatriculation, CoteEntree cote, int place,
                                     long attenteMs, long dureeMs) {
        return creer(immatriculation, "EV", cote, place, TypePlace.EV,
                false, attenteMs, dureeMs, 15.0);
    }

    /** Calcule le coût puis appelle le constructeur de Ticket (T04). */
    private static Ticket creer(String immatriculation, String categorie, CoteEntree cote,
                                int place, TypePlace typePlace, boolean deuxiemePosition,
                                long attenteMs, long dureeMs, double tarifHoraireDh) {
        // Coût : minimum 0,5 h, remise de 10 % en 2ème position.
        double heures = Math.max(0.5, dureeMs / 1000.0);
        double remise = deuxiemePosition ? 0.9 : 1.0;
        double coutDh = Math.round(heures * tarifHoraireDh * remise * 100.0) / 100.0;
        boolean estElectrique = typePlace == TypePlace.EV;
        return new Ticket(immatriculation, categorie, cote, place, typePlace, estElectrique,
                deuxiemePosition, attenteMs, dureeMs, coutDh, LocalDateTime.now());
    }
}
