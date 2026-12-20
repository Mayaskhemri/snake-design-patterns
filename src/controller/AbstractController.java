package controller;

import model.Game;
import view.ViewCommand;

/**
 * Contrôleur générique (stratégie de la vue ViewCommand).
 * Factorise ce qui est commun aux contrôleurs de SimpleGame et SnakeGame.
 */
public abstract class AbstractController {

    protected Game game;
    protected ViewCommand viewCommand;
    protected CommandState state;

    public void restart() {
        game.pause();
        // on attend la fin du thread en cours avant de réinitialiser,
        // sinon il repartirait car init() remet isRunning à true
        if (game.getThread() != null) {
            try {
                game.getThread().join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        game.init();
        setState(new InitState());
    }

    public void step() {
        game.step();
        setState(new PausedState());
    }

    public void play() {
        game.launch();
        setState(new PlayingState());
    }

    public void pause() {
        game.pause();
        setState(new PausedState());
    }

    /** speed = nombre de tours par seconde, converti en temps de pause (ms) entre deux tours. */
    public void setSpeed(double speed) {
        game.setTime((long) (1000 / speed));
    }

    public void setViewCommand(ViewCommand viewCommand) {
        this.viewCommand = viewCommand;
        setState(new InitState());
    }

    protected void setState(CommandState state) {
        this.state = state;
        if (viewCommand != null) {
            state.configure(viewCommand);
        }
    }
}
