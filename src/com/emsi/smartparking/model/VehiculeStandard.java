package com.emsi.smartparking.model;
public class VehiculeStandard extends Vehicule {
    public static final double TARIF_HORAIRE_DH = 10.0;
    public VehiculeStandard(String immatriculation, CoteEntree coteEntree, long dureePrevueMs, long patienceMaxMs) {
        super(immatriculation, coteEntree, dureePrevueMs, patienceMaxMs, TARIF_HORAIRE_DH);
    }
    @Override
    public TypePlace getTypePlaceRequis() {
        return TypePlace.STANDARD;
    }
    @Override
    public String getCategorie() {
        return "STANDARD";
    }
    @Override
    public boolean estEligibleDeuxiemePosition() {
        return estCourtSejour();
    }
}
