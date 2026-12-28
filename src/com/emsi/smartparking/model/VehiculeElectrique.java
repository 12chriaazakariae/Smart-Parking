package com.emsi.smartparking.model;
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
        return TypePlace.EV;
    }
    @Override
    public String getCategorie() {
        return "EV";
    }
    @Override
    public boolean estEligibleDeuxiemePosition() {
        return false; // pour que ev car ne prendre pas 2eme position 
    }
}
