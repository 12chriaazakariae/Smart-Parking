package com.emsi.smartparking.exception;

/**
 * Levée lorsque la patience maximale d'un véhicule expire avant l'obtention d'une place.
 * Ticket ClickUp : [T03] — Hiérarchie d'Exceptions Métier.
 *
 * <p><b>Règle métier :</b> le véhicule attend au capteur, donc AVANT la barrière. S'il abandonne,
 * il fait demi-tour sans que la barrière d'entrée ne se lève. Le bilan reste ainsi exact :
 * passages Gauche + Droite == total des entrées.</p>
 *
 * <p><b>Pourquoi hériter de {@link ParkingException} et non directement de {@link Exception} ?</b>
 * L'exception reste vérifiée, et {@code TacheVehicule} (T11) pourra attraper l'abandon en
 * spécifique, puis les autres refus en générique. L'ordre des {@code catch} compte :
 * la sous-classe d'abord, sinon le code ne compile pas.</p>
 * <pre>{@code
 * try {
 *     moteur.demanderPlace(vehicule, strategie);
 * } catch (AbandonAttenteException e) {   // cas précis : bilan ABANDON
 *     ...
 * } catch (ParkingException e) {          // tous les autres refus métier
 *     ...
 * }
 * }</pre>
 */
public class AbandonAttenteException extends ParkingException {

    /** Version de sérialisation propre à cette classe (elle n'est pas héritée de la classe mère). */
    private static final long serialVersionUID = 1L;

    /**
     * Signale un abandon dû simplement à l'expiration du délai de patience.
     *
     * @param message détail de l'abandon (ex. matricule et temps attendu)
     */
    public AbandonAttenteException(String message) {
        super(message);
    }

    /**
     * Signale un abandon provoqué par une autre exception (chaînage),
     * par exemple une {@link InterruptedException} reçue pendant l'attente.
     *
     * @param message détail de l'abandon
     * @param cause   exception d'origine, conservée pour le diagnostic
     */
    public AbandonAttenteException(String message, Throwable cause) {
        super(message, cause);
    }
}
