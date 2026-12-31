package com.emsi.smartparking.exception;

/**
 * Exception mère de toutes les erreurs métier du Smart Parking.
 * Ticket ClickUp : [T03] — Hiérarchie d'Exceptions Métier.
 *
 * <p><b>Rôle :</b> remplacer les codes d'erreur flous ({@code return -1}, {@code return null})
 * par des refus explicites. Chaque cause a sa propre sous-classe :</p>
 * <ul>
 *   <li>{@link PlaceIncompatibleException} : le véhicule n'a pas le droit d'occuper cette place ;</li>
 *   <li>{@link ParkingCompletException} : aucune place n'est disponible ;</li>
 *   <li>{@link AbandonAttenteException} : la patience du conducteur a expiré.</li>
 * </ul>
 *
 * <p><b>Pourquoi une exception vérifiée (checked) ?</b> Elle hérite de {@link Exception} et non de
 * {@link RuntimeException} : le compilateur oblige donc l'appelant à l'attraper ou à la déclarer
 * avec {@code throws}. Un refus de place est une situation normale dans un parking, pas un bug :
 * le moteur et les tâches véhicules ne doivent pas pouvoir l'oublier.</p>
 *
 * <p><b>Pourquoi une mère commune ?</b> L'appelant peut traiter un cas précis, puis tous les autres
 * avec un seul {@code catch (ParkingException e)}.</p>
 */
public class ParkingException extends Exception {

    /**
     * Version de sérialisation de la classe. Toute exception est {@link java.io.Serializable} :
     * fixer ce numéro évite que le compilateur en calcule un différent à chaque modification.
     */
    private static final long serialVersionUID = 1L;

    /**
     * Crée une erreur métier détectée directement par notre code (aucune erreur technique derrière).
     *
     * @param message explication lisible du refus, récupérable avec {@link #getMessage()}
     */
    public ParkingException(String message) {
        super(message);
    }

    /**
     * Crée une erreur métier provoquée par une autre exception (chaînage).
     * Conserver la cause permet de garder la trace de l'erreur d'origine dans la pile d'appels.
     *
     * @param message explication lisible du refus
     * @param cause   exception d'origine, récupérable avec {@link #getCause()}
     */
    public ParkingException(String message, Throwable cause) {
        super(message, cause);
    }
}
