package controller;

import view.ViewCommand;

/** Jeu en cours : play et step désactivés, restart et pause activés. */
public class PlayingState implements CommandState {
    public void configure(ViewCommand view) {
        view.setButtonsEnabled(true, false, false, true);
    }
}
