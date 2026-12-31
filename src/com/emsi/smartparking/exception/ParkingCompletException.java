package com.emsi.smartparking.exception;

/**
 * Levée lorsque le parking est saturé : aucune place fixe compatible n'est libre
 * et aucune 2ème position n'est possible.
 * Ticket ClickUp : [T03] — Hiérarchie d'Exceptions Métier.
 *
 * <p><b>Différence avec {@link AbandonAttenteException} :</b> ici on constate un manque de places ;
 * dans l'autre cas, le véhicule a attendu et c'est son délai de patience qui a expiré.</p>
 *
 * <p><b>Pourquoi hériter de {@link ParkingException} ?</b> L'exception reste vérifiée (l'appelant
 * doit prévoir le cas « complet ») et elle est aussi attrapée par un
 * {@code catch (ParkingException e)} générique.</p>
 */
public class ParkingCompletException extends ParkingException {

    /** Version de sérialisation propre à cette classe (elle n'est pas héritée de la classe mère). */
    private static final long serialVersionUID = 1L;

    /**
     * Signale un parking complet constaté directement par le moteur.
     *
     * @param message détail du refus (ex. matricule et type de place demandé)
     */
    public ParkingCompletException(String message) {
        super(message);
    }

    /**
     * Signale un parking complet en conservant l'exception qui a mené à ce refus (chaînage).
     *
     * @param message détail du refus
     * @param cause   exception d'origine, conservée pour le diagnostic
     */
    public ParkingCompletException(String message, Throwable cause) {
        super(message, cause);
    }
}
