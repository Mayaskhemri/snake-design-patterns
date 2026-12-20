package model;

public class SimpleGame extends Game {

    public SimpleGame(int maxturn) {
        super(maxturn);
    }

    public void initializeGame() {
        System.out.println("Initialisation du jeu");
    }

    public void takeTurn() {
        System.out.println("Tour " + currentTurn + " du jeu en cours");
    }

    public boolean isGameOver() {
        return false;
    }

    public void gameOver() {
        System.out.println("Fin du jeu");
    }
}
