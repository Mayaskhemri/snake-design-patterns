package model;

import java.util.Observable;

/**
 * Patron de méthode : Game définit le déroulé général d'un jeu séquentiel,
 * les classes filles (SimpleGame, SnakeGame) implémentent les étapes.
 * Game est aussi l'Observable du pattern Observateur (java.util.Observable).
 */
public abstract class Game extends Observable implements Runnable {

    protected int currentTurn;
    protected int maxturn;
    protected boolean isRunning;
    protected Thread thread;
    protected long time = 1000; // temps de pause entre deux tours (ms)

    public Game(int maxturn) {
        this.maxturn = maxturn;
    }

    // ---- Méthodes du patron de méthode ----

    public void init() {
        currentTurn = 0;
        isRunning = true;
        initializeGame();
        setChanged();
        notifyObservers();
    }

    public void step() {
        currentTurn++;
        if (!isGameOver() && currentTurn < maxturn) {
            takeTurn();
        } else {
            isRunning = false;
            gameOver();
        }
        setChanged();
        notifyObservers();
    }

    public void pause() {
        isRunning = false;
    }

    public void run() {
        while (isRunning) {
            step();
            try {
                Thread.sleep(time);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void launch() {
        isRunning = true;
        thread = new Thread(this);
        thread.start();
    }

    // ---- Méthodes abstraites à implémenter par les jeux concrets ----

    public abstract void initializeGame();

    public abstract void takeTurn();

    public abstract boolean isGameOver();

    public abstract void gameOver();

    // ---- Accesseurs ----

    public int getCurrentTurn() {
        return currentTurn;
    }

    public boolean isRunning() {
        return isRunning;
    }

    public Thread getThread() {
        return thread;
    }

    public void setTime(long time) {
        this.time = time;
    }

    public long getTime() {
        return time;
    }
}
