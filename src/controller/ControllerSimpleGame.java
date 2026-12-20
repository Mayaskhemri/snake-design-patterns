package controller;

import model.SimpleGame;
import view.ViewCommand;
import view.ViewSimpleGame;

public class ControllerSimpleGame extends AbstractController {

    private ViewSimpleGame viewSimpleGame;

    public ControllerSimpleGame() {
        game = new SimpleGame(100);
        viewSimpleGame = new ViewSimpleGame(game);
        setViewCommand(new ViewCommand(this, game));
        game.init();
    }
}
