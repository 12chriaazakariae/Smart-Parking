package com.emsi.smartparking.exception;

/**
 * Levée lorsqu'un véhicule tente d'occuper une place d'un type incompatible (ex. Standard sur EV).
 * Ticket ClickUp : [T03] — Hiérarchie d'Exceptions Métier.
 */
public class PlaceIncompatibleException extends ParkingException {

    private static final long serialVersionUID = 1L;

    public PlaceIncompatibleException(String message) {
        // TODO [T03]
        super(message);
    }

    public PlaceIncompatibleException(String message, Throwable cause) {
        super(message, cause);
    }
}
