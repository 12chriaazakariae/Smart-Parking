import com.emsi.smartparking.model.*;
import com.emsi.smartparking.simulation.*;

import java.util.*;
import java.util.function.Supplier;

public class TestT07 {
    public static void main(String[] args) throws InterruptedException {
        // 1. DoD : 100 véhicules générés (en multi-thread) -> 100 plaques uniques
        StrategiesPredefinies.reinitialiserCompteurPlaque();
        Supplier<Vehicule> gen = StrategiesPredefinies.creerGenerateurVehicules();
        Set<String> plaques = Collections.synchronizedSet(new HashSet<>());
        List<Thread> threads = new ArrayList<>();

        for (int t = 0; t < 10; t++) {
            Thread th = new Thread(() -> {
                for (int i = 0; i < 10; i++) {
                    plaques.add(gen.get().getImmatriculation());
                }
            });
            threads.add(th);
            th.start();
        }
        for (Thread th : threads) {
            th.join();
        }
        assert plaques.size() == 100 : "Attendu 100 plaques uniques, obtenu " + plaques.size();

        // 2. Vérifier la sélection par pourVehicule()
        Vehicule vGauche = new VehiculeStandard("STD-1", CoteEntree.GAUCHE, 2000L, 1500L);
        Vehicule vDroite = new VehiculeStandard("STD-2", CoteEntree.DROITE, 8000L, 1500L);
        Vehicule vEv     = new VehiculeElectrique("EV-3", CoteEntree.DROITE, 5000L, 1500L);

        assert StrategiesPredefinies.pourVehicule(vGauche) == StrategiesPredefinies.GAUCHE_VERS_DROITE;
        assert StrategiesPredefinies.pourVehicule(vDroite) == StrategiesPredefinies.DROITE_VERS_GAUCHE;
        assert StrategiesPredefinies.pourVehicule(vEv)     == StrategiesPredefinies.BORNE_EV;

        // 3. Vérifier BilanVehicule (sortie normale + abandon avec place = -1)
        BilanVehicule bilanAbandon = new BilanVehicule(
                "EV-003", "EV", CoteEntree.DROITE, StatutVehicule.ABANDON,
                -1, false, 2000L, 0L, 0.0, "Patience dépassée");
        assert bilanAbandon.getNumeroPlace() == -1;

        // 4. DoD stratégies sur parking vide (à exécuter une fois T05 mergé)
        try {
            Map<Integer, Place> places = new HashMap<>();
            for (int i = 1; i <= 8; i++) places.put(i, new Place(i, TypePlace.STANDARD));
            for (int i = 9; i <= 10; i++) places.put(i, new Place(i, TypePlace.EV));

            assert StrategiesPredefinies.GAUCHE_VERS_DROITE.choisirPlace(vGauche, places).orElseThrow().getNumero() == 1;
            assert StrategiesPredefinies.DROITE_VERS_GAUCHE.choisirPlace(vDroite, places).orElseThrow().getNumero() == 8;
            assert StrategiesPredefinies.BORNE_EV.choisirPlace(vEv, places).orElseThrow().getNumero() == 9;
            System.out.println("Stratégies sur parking vide OK (#1, #8, #9) !");
        } catch (UnsupportedOperationException e) {
            System.out.println("Note : Place (T05) pas encore mergé -> test stratégies en attente de T05.");
        }

        System.out.println("T07 VALIDÉ : 100/100 plaques uniques, pourVehicule et BilanVehicule OK !");
    }
}