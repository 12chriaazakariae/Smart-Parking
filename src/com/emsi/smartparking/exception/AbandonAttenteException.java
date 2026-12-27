package com.emsi.smartparking.exception;

/**
 * Levée lorsque la patience maximale d'un véhicule expire avant l'obtention d'une place.
 * Ticket ClickUp : [T03] — Hiérarchie d'Exceptions Métier.
 */
public class AbandonAttenteException extends ParkingException {

    private static final long serialVersionUID = 1L;

    public AbandonAttenteException(String message) {
        // TODO [T03]
        super(message);
    }

    public AbandonAttenteException(String message, Throwable cause) {
        super(message, cause);
    }
}
