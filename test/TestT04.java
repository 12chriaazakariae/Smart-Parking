import com.emsi.smartparking.model.*;
import java.time.LocalDateTime;
import java.util.*;

public class TestT04 {
    public static void main(String[] args) throws InterruptedException {
        // 1. Vérifier polymorphisme, éligibilité 2ème position et remise 10% (min 0.5h)
        Vehicule stdCourt = new VehiculeStandard("STD-01", CoteEntree.GAUCHE, 2000L, 1500L);
        Vehicule stdLong  = new VehiculeStandard("STD-02", CoteEntree.DROITE, 8000L, 1500L);
        Vehicule evCourt  = new VehiculeElectrique("EV-01", CoteEntree.GAUCHE, 1500L, 1500L);

        assert stdCourt.estCourtSejour() && stdCourt.estEligibleDeuxiemePosition() : "Standard court doit être éligible";
        assert !stdLong.estCourtSejour() && !stdLong.estEligibleDeuxiemePosition() : "Standard long non éligible";
        assert !evCourt.estEligibleDeuxiemePosition() : "EV jamais éligible en 2ème position";

        assert stdCourt.calculerCout(2000L, false) == 20.0 : "2h standard = 20 DH";
        assert stdCourt.calculerCout(2000L, true)  == 18.0 : "2h standard 2ème pos (-10%) = 18 DH";
        assert stdCourt.calculerCout(200L, false)  == 5.0  : "Minimum 0.5h standard = 5 DH";
        assert evCourt.calculerCout(2000L, false)  == 30.0 : "2h EV = 30 DH";

        // 2. Test concurrence AtomicInteger : 10 threads x 10 tickets = 100 IDs uniques 1..100
        Ticket.reinitialiserCompteurId();
        Set<Integer> ids = Collections.synchronizedSet(new HashSet<>());
        List<Thread> threads = new ArrayList<>();

        for (int t = 0; t < 10; t++) {
            final int num = t;
            Thread th = new Thread(() -> {
                for (int i = 0; i < 10; i++) {
                    Ticket tk = new Ticket(
                            "CAR-" + num + "-" + i, "STANDARD", CoteEntree.GAUCHE,
                            1, TypePlace.STANDARD, false, false, 100L, 2000L, 20.0, LocalDateTime.now());
                    ids.add(tk.getIdTicket());
                }
            });
            threads.add(th);
            th.start();
        }
        for (Thread th : threads) {
            th.join();
        }

        assert ids.size() == 100 : "Attendu 100 IDs uniques, obtenu " + ids.size();
        for (int i = 1; i <= 100; i++) {
            assert ids.contains(i) : "ID manquant : " + i;
        }
        System.out.println("T04 VALIDÉ : 100/100 IDs uniques, remise 10% OK, EV 2ème pos = false !");
    }
}
