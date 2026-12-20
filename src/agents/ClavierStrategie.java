package agents;

import model.Snake;
import model.SnakeGame;
import utils.AgentAction;

public class ClavierStrategie implements Strategy {

    // volatile : écrit par le thread Swing (touches), lu par le thread du jeu
    private volatile AgentAction nextAction;

    
    public void setNextAction(AgentAction action) {
        this.nextAction = action;
    }

    public AgentAction chooseAction(Snake snake, SnakeGame game) {
        if (nextAction != null && game.isLegalMove(snake, nextAction)) {
            return nextAction;
        }
        return snake.getLastAction(); 
    }
}