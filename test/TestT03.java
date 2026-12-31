import com.emsi.smartparking.exception.*;

/**
 * Test autonome du ticket T03 : hiérarchie d'exceptions métier.
 * À lancer avec l'option -ea, sinon Java ignore les instructions assert.
 */
public class TestT03 {
    public static void main(String[] args) {
        // 0. Refuser de tourner sans -ea : le test afficherait « VALIDÉ » sans rien vérifier
        if (!TestT03.class.desiredAssertionStatus()) {
            throw new IllegalStateException("Assertions désactivées : relancer avec java -ea");
        }

        // 1. Lever et attraper chacune des 3 sous-exceptions avec son type exact
        boolean completAttrapee = false;
        try {
            throw new ParkingCompletException("Parking complet 10/10");
        } catch (ParkingCompletException e) {
            completAttrapee = true;
            assert "Parking complet 10/10".equals(e.getMessage()) : "Message perdu (complet)";
        }
        assert completAttrapee : "ParkingCompletException non attrapée";

        boolean incompatibleAttrapee = false;
        try {
            throw new PlaceIncompatibleException("STD-01 refusé sur borne EV #9");
        } catch (PlaceIncompatibleException e) {
            incompatibleAttrapee = true;
            assert "STD-01 refusé sur borne EV #9".equals(e.getMessage()) : "Message perdu (incompatible)";
        }
        assert incompatibleAttrapee : "PlaceIncompatibleException non attrapée";

        boolean abandonAttrape = false;
        try {
            throw new AbandonAttenteException("Patience expirée");
        } catch (AbandonAttenteException e) {
            abandonAttrape = true;
            assert "Patience expirée".equals(e.getMessage()) : "Message perdu (abandon)";
        }
        assert abandonAttrape : "AbandonAttenteException non attrapée";

        // 2. Constructeur (message) : message conservé, aucune cause
        // Type Exception volontaire : le instanceof de l'étape 3 est ainsi vraiment testé à l'exécution
        Exception[] sansCause = {
                new ParkingException("msg"), new ParkingCompletException("msg"),
                new PlaceIncompatibleException("msg"), new AbandonAttenteException("msg")};
        for (Exception e : sansCause) {
            assert "msg".equals(e.getMessage()) : "getMessage() incorrect : " + e.getClass();
            assert e.getCause() == null : "Aucune cause attendue : " + e.getClass();
        }

        // Constructeur (message, cause) : message conservé et même objet cause (chaînage)
        Throwable origine = new InterruptedException("interruption pendant l'attente");
        Exception[] avecCause = {
                new ParkingException("msg", origine), new ParkingCompletException("msg", origine),
                new PlaceIncompatibleException("msg", origine), new AbandonAttenteException("msg", origine)};
        for (Exception e : avecCause) {
            assert "msg".equals(e.getMessage()) : "getMessage() incorrect : " + e.getClass();
            assert e.getCause() == origine : "getCause() incorrect : " + e.getClass();
        }

        // 3. Héritage : tout est une ParkingException, et rien n'est une RuntimeException (donc checked)
        for (Exception e : sansCause) {
            assert e instanceof ParkingException : "Doit hériter de ParkingException : " + e.getClass();
            assert !(e instanceof RuntimeException) : "Doit rester vérifiée : " + e.getClass();
        }

        // 4. Ordre de capture utilisé par T11 : abandon en spécifique, le reste en générique
        assert "SPECIFIQUE".equals(capturer(new AbandonAttenteException("abandon"))) : "Abandon : catch spécifique attendu";
        assert "GENERIQUE".equals(capturer(new ParkingCompletException("complet"))) : "Complet : catch générique attendu";
        assert "GENERIQUE".equals(capturer(new PlaceIncompatibleException("type"))) : "Incompatible : catch générique attendu";

        System.out.println("T03 VALIDÉ : 3 sous-exceptions attrapées, héritage OK, message/cause OK, spécifique avant générique OK !");
    }

    /** Lève l'exception reçue et indique quel bloc catch l'a attrapée (même structure que T11). */
    private static String capturer(ParkingException aLever) {
        try {
            throw aLever;
        } catch (AbandonAttenteException e) {
            return "SPECIFIQUE";
        } catch (ParkingException e) {
            return "GENERIQUE";
        }
    }
}
