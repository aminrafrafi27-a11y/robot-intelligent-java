package models;

import interfaces.Deplacable;

/**
 * Classe abstraite représentant un robot générique.
 * Fournit les fonctionnalités de base pour les robots spécifiques comme les positions et la grille.
 */
public abstract class Robot implements Deplacable {
    protected int positionX;
    protected int positionY;
    protected char[][] grille;

    public Robot(int positionX, int positionY, char[][] grille) {
        this.positionX = positionX;
        this.positionY = positionY;
        this.grille = grille;
    }

    public int getPositionX() {
        return positionX;
    }

    public int getPositionY() {
        return positionY;
    }
}