package agents;

import model.Snake;
import utils.FeaturesSnake;

/** Pattern Fabrique : crée les agents à partir de leur description dans le layout. */
public class AgentFactory {




public static Snake createSnake(FeaturesSnake features, Strategy strategy) {
    return new Snake(features, strategy);
}
}
