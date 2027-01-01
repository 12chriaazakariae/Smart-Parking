package com.emsi.smartparking.ui;

import com.emsi.smartparking.analytics.DonneesTestTickets;
import com.emsi.smartparking.analytics.ServiceStatistiques;
import com.emsi.smartparking.model.Ticket;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Scanner;
import java.util.function.Consumer;
import java.util.function.Supplier;

/**
 * Interface console 100 % Java standard (menu 1 touche Modes 1-4 + filtres Streams Mode 5).
 * Tickets ClickUp : [T08] (menu de base) & [T13] (sous-menu filtres Predicate<Ticket>).
 */
public class ConsoleApp {

    private final ServiceStatistiques statistiques;
    // Destination de l'affichage : ici la console (System.out::println).
    private final Consumer<String> afficheur;

    /** Prépare le service de statistiques et la sortie console. */
    public ConsoleApp() {
        this.statistiques = new ServiceStatistiques();
        this.afficheur = System.out::println;
    }

    /** Menu principal : affiche les choix et traite la saisie jusqu'à [0]. */
    public void demarrer() {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
        // Supplier<String> : fournit la prochaine saisie ; trim() ignore les espaces.
        Supplier<String> saisie = () -> scanner.nextLine().trim();
        boolean continuer = true;
        afficherBanniere();
        while (continuer) {
            afficherMenu();
            // Arrêt propre si la saisie est fermée (évite un crash).
            if (!scanner.hasNextLine()) {
                break;
            }
            String choix = saisie.get();
            switch (choix) {
                case "1":
                case "2":
                case "3":
                case "4":
                    afficheur.accept("Mode " + choix + " : disponible après le ticket T12.");
                    break;
                case "5":
                    afficherStatistiques();
                    break;
                case "0":
                    continuer = false;
                    afficheur.accept("Au revoir.");
                    break;
                default:
                    afficheur.accept("Choix invalide : tapez un chiffre de 0 à 5.");
            }
        }
    }

    /** Affiche le titre du projet au démarrage. */
    private void afficherBanniere() {
        afficheur.accept("==============================================");
        afficheur.accept("   SMART PARKING - EMSI Tanger 4IIR");
        afficheur.accept("==============================================");
    }

    /** Affiche les choix : une seule touche par option. */
    private void afficherMenu() {
        afficheur.accept("");
        afficheur.accept("[1] Mode 1 Flux dynamique");
        afficheur.accept("[2] Mode 2 Race Condition");
        afficheur.accept("[3] Mode 3 Urgence & Anti-Deadlock");
        afficheur.accept("[4] Mode 4 Ouverture Semaphore(0) & acquire(2)");
        afficheur.accept("[5] Filtres Streams interactifs");
        afficheur.accept("[0] Quitter");
        afficheur.accept("Votre choix :");
    }

    /** Option [5] : calculs Streams sur les 20 tickets fictifs. */
    private void afficherStatistiques() {
        try {
            List<Ticket> tickets = DonneesTestTickets.generer20Tickets();
            afficheur.accept("Nombre de tickets : " + tickets.size());
            afficheur.accept(String.format("Recette (sum)     : %.2f DH",
                    statistiques.calculerRecetteTotaleSum(tickets)));
            afficheur.accept(String.format("Recette (reduce)  : %.2f DH",
                    statistiques.calculerRecetteTotaleReduce(tickets)));
            afficheur.accept("Entrées par côté  : " + statistiques.repartitionParCote(tickets));
            afficheur.accept("Immatriculations uniques : "
                    + statistiques.immatriculationsUniques(tickets).size());
        } catch (UnsupportedOperationException e) {
            afficheur.accept("Statistiques indisponibles : " + e.getMessage());
        }
    }
}
