package models;

import java.util.List;
/**
 * Classe représentant un robot intelligent capable de se déplacer en utilisant l'algorithme A*.
 */
public class RobotIntelligent extends Robot {
	private static final String RESET1 = "\u001B[0m";
	private static final String GREEN = "\u001B[32m";
	private static final String RED = "\u001B[31m";
	private static final String BLUE = "\u001B[34m";
	private static final String YELLOW = "\u001B[33m";
	private int destinationX;
    private int destinationY;
    private char[][] visitedGrille; // To mark the visited path with '*'

    public RobotIntelligent(int positionX, int positionY, char[][] grille, int destinationX, int destinationY) {
        super(positionX, positionY, grille);
        this.destinationX = destinationX;
        this.destinationY = destinationY;
        visitedGrille = new char[grille.length][grille[0].length];
        for (int i = 0; i < grille.length; i++) {
            for (int j = 0; j < grille[0].length; j++) {
                visitedGrille[i][j] = grille[i][j];
            }
        }
    }
/** c'est l'affichage du deplacement du robot */    
    @Override
    public void seDeplacer() {
        System.out.println("Déplacement du robot intelligent...");

        List<int[]> chemin = AStarAlgorithm.findPath(grille, positionX, positionY, destinationX, destinationY);

        if (chemin.isEmpty()) {
            System.out.println("Aucun chemin trouvé vers la destination.");
        } else {
            for (int[] step : chemin) {
                positionX = step[0];
                positionY = step[1];
                afficherGrilleAvecRobot();
                try {
                    Thread.sleep(1000); // Pause pour visualisation
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            System.out.println("Robot arrivé à la destination.");
        }
    }

    private void afficherGrilleAvecRobot() {
        visitedGrille[positionX][positionY] = '*'; // Mark the current path with '*'

        for (int i = 0; i < grille.length; i++) {
            for (int j = 0; j < grille[0].length; j++) {
                if (i == positionX && j == positionY) {
                    System.out.print(GREEN + "R " + RESET1); // Robot position in green
                } else if (i == destinationX && j == destinationY) {
                    System.out.print(BLUE + "D " + RESET1); // Destination in blue
                } else if (visitedGrille[i][j] == '*') {
                    System.out.print(YELLOW + "* " + RESET1); // Path already visited in yellow
                } else if (grille[i][j] == 'X') {
                    System.out.print(RED + "X " + RESET1); // Obstacles in red
                } else {
                    System.out.print(". ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }
}           	
            	
            	
            	
            	
            