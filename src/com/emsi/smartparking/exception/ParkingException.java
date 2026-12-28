package com.emsi.smartparking.exception;

/**
 * Exception mère vérifiée (checked) de toutes les erreurs métier du Smart Parking.
 * Ticket ClickUp : [T03] — Hiérarchie d'Exceptions Métier.
 */
public class ParkingException extends Exception {

    private static final long serialVersionUID = 1L;

    public ParkingException(String message) {
        // TODO [T03] : Vérifier et documenter la hiérarchie d'exceptions métier
        super(message);
    }

    public ParkingException(String message, Throwable cause) {
        super(message, cause);
    }
}
