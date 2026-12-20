package controller;

import model.InputMap;
import model.SnakeGame;
import view.PanelSnakeGame;
import view.ViewCommand;
import view.ViewSnakeGame;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import agents.ClavierStrategie;
import utils.AgentAction;
import java.awt.KeyEventDispatcher;
import java.awt.KeyboardFocusManager;
import java.awt.event.KeyEvent;



public class ControllerSnakeGame extends AbstractController {

    private ViewSnakeGame viewSnakeGame;

    public ControllerSnakeGame(String layoutPath) throws Exception {
        InputMap map = new InputMap(layoutPath);
        game = new SnakeGame(1000, map);

        PanelSnakeGame panel = new PanelSnakeGame(map.getSizeX(), map.getSizeY(), map.get_walls(),
                map.getStart_snakes(), map.getStart_items());
        viewSnakeGame = new ViewSnakeGame((SnakeGame) game, panel, map.getSizeX(), map.getSizeY());
        setViewCommand(new ViewCommand(this, game));


        KeyboardFocusManager.getCurrentKeyboardFocusManager().addKeyEventDispatcher(new KeyEventDispatcher() {
            public boolean dispatchKeyEvent(KeyEvent e) {
                if (e.getID() == KeyEvent.KEY_PRESSED) {
                    return handleKey(e.getKeyCode());   // true : la flèche ne bouge pas aussi le slider
                }
                return false;
            }
        });
        game.init();
    }
    
    public boolean handleKey(int keyCode) {
        ClavierStrategie clavier = ((SnakeGame) game).getClavier();
        switch (keyCode) {
            case KeyEvent.VK_UP:    clavier.setNextAction(AgentAction.MOVE_UP);    return true;
            case KeyEvent.VK_DOWN:  clavier.setNextAction(AgentAction.MOVE_DOWN);  return true;
            case KeyEvent.VK_LEFT:  clavier.setNextAction(AgentAction.MOVE_LEFT);  return true;
            case KeyEvent.VK_RIGHT: clavier.setNextAction(AgentAction.MOVE_RIGHT); return true;
            default:                return false;
        }
}
    
}
