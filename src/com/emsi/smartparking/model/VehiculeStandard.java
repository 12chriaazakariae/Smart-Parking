package com.emsi.smartparking.model;

/**
 * Véhicule thermique/classique (places #1..#8, tarif 10 DH/h, éligible 2ème position si court séjour).
 * Ticket ClickUp : [T04] — Modèle POO Véhicules & Ticket Immuable.
 */
public class VehiculeStandard extends Vehicule {

    public static final double TARIF_HORAIRE_DH = 10.0;

    public VehiculeStandard(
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
