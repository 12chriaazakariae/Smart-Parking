package com.emsi.smartparking.exception;

/**
 * Levée lorsqu'aucune place (fixe ni exception 2ème position) n'est disponible.
 * Ticket ClickUp : [T03] — Hiérarchie d'Exceptions Métier.
 */
public class ParkingCompletException extends ParkingException {

    private static final long serialVersionUID = 1L;

    public ParkingCompletException(String message) {
        // TODO [T03]
        super(message);
    }

    public ParkingCompletException(String message, Throwable cause) {
        super(message, cause);
    }
}
