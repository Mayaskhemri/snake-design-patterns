package controller;

import view.ViewCommand;

/** Jeu en pause (ou après un pas) : tout est actif sauf pause. */
public class PausedState implements CommandState {
    public void configure(ViewCommand view) {
        view.setButtonsEnabled(true, true, true, false);
    }
}
