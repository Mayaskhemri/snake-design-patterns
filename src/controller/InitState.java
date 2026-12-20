package controller;

import view.ViewCommand;

/** Jeu initialisé, pas encore lancé : tout est actif sauf restart et pause. */
public class InitState implements CommandState {
    public void configure(ViewCommand view) {
        view.setButtonsEnabled(false, true, true, false);
    }
}
