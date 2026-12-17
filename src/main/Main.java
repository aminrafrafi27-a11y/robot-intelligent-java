package main;

import java.util.Scanner;
import models.Obstacle;
import models.RobotIntelligent;

public class Main {
    public static void main(String[] args) {
        // Initialisation de l'entrée utilisateur pour configurer la grille et les positions du robot
        try (Scanner scanner = new Scanner(System.in)) {

            int rows = lireEntier(scanner, "Entrez le nombre de lignes pour la grille", 1, 50);
            int cols = lireEntier(scanner, "Entrez le nombre de colonnes pour la grille", 1, 50);
            char[][] grille = new char[rows][cols];

            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    grille[i][j] = '.'; // Initialisation de la grille avec des cases vides
                }
            }

            // Au moins une case doit rester libre pour le robot
            int nbObstacles = lireEntier(scanner, "Entrez le nombre d'obstacles", 0, rows * cols - 1);

            for (int i = 0; i < nbObstacles; i++) {
                int x = lireEntier(scanner, "Entrez la ligne de l'obstacle " + (i + 1), 0, rows - 1);
                int y = lireEntier(scanner, "Entrez la colonne de l'obstacle " + (i + 1), 0, cols - 1);
                Obstacle obstacle = new Obstacle(x, y);
                grille[obstacle.getX()][obstacle.getY()] = 'X'; // Marque l'obstacle sur la grille
            }

            int[] depart = lireCaseLibre(scanner, "de départ", grille);
            int[] destination = lireCaseLibre(scanner, "de destination", grille);

            RobotIntelligent robot = new RobotIntelligent(depart[0], depart[1], grille, destination[0], destination[1]);

            robot.seDeplacer();
        }
    }

    /** Redemande la saisie tant que l'utilisateur n'entre pas un entier compris entre min et max. */
    private static int lireEntier(Scanner scanner, String message, int min, int max) {
        while (true) {
            System.out.print(message + " (" + min + " à " + max + ") : ");
            if (scanner.hasNextInt()) {
                int valeur = scanner.nextInt();
                if (valeur >= min && valeur <= max) {
                    return valeur;
                }
            } else {
                scanner.next(); // Ignore la saisie qui n'est pas un entier
            }
            System.out.println("Saisie invalide : entrez un entier entre " + min + " et " + max + ".");
        }
    }

    /** Redemande une position tant que la case choisie contient un obstacle. */
    private static int[] lireCaseLibre(Scanner scanner, String nom, char[][] grille) {
        while (true) {
            int x = lireEntier(scanner, "Entrez la ligne " + nom + " du robot", 0, grille.length - 1);
            int y = lireEntier(scanner, "Entrez la colonne " + nom + " du robot", 0, grille[0].length - 1);
            if (grille[x][y] != 'X') {
                return new int[] { x, y };
            }
            System.out.println("Cette case contient un obstacle, choisissez-en une autre.");
        }
    }
}
