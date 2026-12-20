package agents;

import model.Snake;
import model.SnakeGame;
import utils.AgentAction;

/** Pattern Stratégie : le comportement d'un snake est interchangeable. */
public interface Strategy {
    AgentAction chooseAction(Snake snake, SnakeGame game);
}
