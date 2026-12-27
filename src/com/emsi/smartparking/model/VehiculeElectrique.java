package com.emsi.smartparking.model;

/**
 * Véhicule électrique (bornes EV #9..#10 uniquement, tarif 15 DH/h, jamais en 2ème position).
 * Ticket ClickUp : [T04] — Modèle POO Véhicules & Ticket Immuable.
 */
public class VehiculeElectrique extends Vehicule {

    public static final double TARIF_HORAIRE_DH = 15.0;

    public VehiculeElectrique(
            String immatriculation,
            CoteEntree coteEntree,
            long dureePrevueMs,
            long patienceMaxMs) {
        super(immatriculation, coteEntree, dureePrevueMs, patienceMaxMs, TARIF_HORAIRE_DH);
    }

    @Override
    public TypePlace getTypePlaceRequis() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T04");
    }

    @Override
    public String getCategorie() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T04");
    }

    @Override
    public boolean estEligibleDeuxiemePosition() {
        throw new UnsupportedOperationException("À implémenter dans le ticket T04");
    }
}
