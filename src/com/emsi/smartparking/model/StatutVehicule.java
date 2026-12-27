package com.emsi.smartparking.model;

/**
 * Cycle d'états d'un véhicule durant son passage au Smart Parking.
 * Définitif dès [T02] — Base Zéro Compilable.
 */
public enum StatutVehicule {
    EN_FILE,
    GARE_NORMAL,
    GARE_2EME_POS,
    EN_ATTENTE_EV,
    ABANDON,
    SORTI
}
