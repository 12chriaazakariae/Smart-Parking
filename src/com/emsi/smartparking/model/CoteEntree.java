package com.emsi.smartparking.model;

/**
 * Côté d'arrivée d'un véhicule devant le parking (Entrée Gauche ou Entrée Droite).
 * Définitif dès [T02] — Base Zéro Compilable.
 */
public enum CoteEntree {
    GAUCHE("Entrée Gauche"),
    DROITE("Entrée Droite");

    private final String libelle;

    CoteEntree(String libelle) {
        this.libelle = libelle;
    }

    public String getLibelle() {
        return libelle;
    }
}
