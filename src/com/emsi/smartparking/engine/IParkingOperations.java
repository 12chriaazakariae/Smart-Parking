package com.emsi.smartparking.engine;

import com.emsi.smartparking.exception.ParkingException;
import com.emsi.smartparking.model.Barriere;
import com.emsi.smartparking.model.CoteEntree;
import com.emsi.smartparking.model.Ticket;
import com.emsi.smartparking.model.Vehicule;
import com.emsi.smartparking.simulation.StrategieChoixPlace;

/**
 * Contrat partagé entre le moteur concurrent (engine) et la simulation (simulation).
 * Applique le principe SOLID DIP : permet de coder et tester T11 sur un Mock sans attendre T09.
 * Définitif dès [T02] — Base Zéro Compilable.
 */
public interface IParkingOperations {

    AllocationPlace demanderPlace(Vehicule vehicule, StrategieChoixPlace strategie)
            throws ParkingException, InterruptedException;

    Ticket libererPlace(Vehicule vehicule, AllocationPlace allocation, long dureeReelleMs);

    Barriere getBarriereEntree(CoteEntree cote);

    Barriere getBarriereSortie();

    boolean isClotureDemandee();

    void publier(String source, String matricule, EvenementParking.TypeEvenement type, String message);
}
