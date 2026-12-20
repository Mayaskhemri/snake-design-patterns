package controller;

import view.ViewCommand;

/** Pattern State : chaque état décide quels boutons de la commande sont actifs. */
public interface CommandState {
    void configure(ViewCommand view);
}
