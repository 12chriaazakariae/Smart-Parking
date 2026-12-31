package com.emsi.smartparking.exception;

/**
 * Levée lorsqu'un véhicule tente d'occuper une place qui ne lui est pas autorisée.
 * Ticket ClickUp : [T03] — Hiérarchie d'Exceptions Métier.
 *
 * <p><b>Exemple :</b> une voiture thermique qui veut se garer sur une borne électrique (#9 ou #10).
 * Ce refus protège les bornes, réservées aux véhicules électriques. Il concerne aussi
 * la 2ème position, interdite aux véhicules non éligibles.</p>
 *
 * <p><b>Utilisation prévue :</b> levée par {@code Place} (T05) au moment d'installer le véhicule,
 * avant toute modification de l'occupant de la place.</p>
 *
 * <p><b>Pourquoi hériter de {@link ParkingException} ?</b> L'exception reste vérifiée et peut
 * remonter à travers {@code demanderPlace(...)}, qui déclare {@code throws ParkingException}.</p>
 */
public class PlaceIncompatibleException extends ParkingException {

    /** Version de sérialisation propre à cette classe (elle n'est pas héritée de la classe mère). */
    private static final long serialVersionUID = 1L;

    /**
     * Signale une incompatibilité détectée directement en comparant le véhicule et la place.
     *
     * @param message détail du refus (ex. matricule, numéro et type de la place)
     */
    public PlaceIncompatibleException(String message) {
        super(message);
    }

    /**
     * Signale une incompatibilité en conservant l'exception qui l'a révélée (chaînage).
     *
     * @param message détail du refus
     * @param cause   exception d'origine, conservée pour le diagnostic
     */
    public PlaceIncompatibleException(String message, Throwable cause) {
        super(message, cause);
    }
}
