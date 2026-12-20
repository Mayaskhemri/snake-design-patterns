package model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

import agents.AgentFactory;
import agents.ClavierStrategie;
import agents.RandomStrategy;
import utils.AgentAction;
import utils.FeaturesItem;
import utils.FeaturesSnake;
import utils.ItemType;
import utils.Position;

public class SnakeGame extends Game {

   
    private static final double P_ITEM = 0.2;

    private InputMap map;
    private ArrayList<Snake> snakes;
    private ArrayList<FeaturesItem> items;
    private boolean[][] walls;
    private Random random = new Random();
    private ClavierStrategie clavier = new ClavierStrategie();

    public SnakeGame(int maxturn, InputMap map) {
        super(maxturn);
        this.map = map;
        this.walls = map.get_walls();
    }

    
    public void initializeGame() {
        snakes = new ArrayList<Snake>();
        clavier.setNextAction(null); 
        boolean first = true;
        for (FeaturesSnake features : map.getStart_snakes()) {
            if (first) {
                
                snakes.add(AgentFactory.createSnake(features, clavier));
                first = false;
            } else {
                
                snakes.add(AgentFactory.createSnake(features, new RandomStrategy()));
            }
        }
        items = new ArrayList<FeaturesItem>(map.getStart_items());
    }

    
    public void takeTurn() {
        HashMap<Snake, Position> removedTails = new HashMap<Snake, Position>();
        for (Snake snake : snakes) {
            snake.updateEffects();
            AgentAction action = snake.getStrategy().chooseAction(snake, this);
            removedTails.put(snake, moveAgent(snake, action));
        }

        eliminateSnakes();

        for (Snake snake : snakes) {
            takeItem(snake, removedTails.get(snake));
        }
    }

    
    public boolean isGameOver() {
        return snakes.isEmpty();
    }

    public void gameOver() {
        System.out.println("Fin du jeu");
    }

    
    public boolean isLegalMove(Snake snake, AgentAction action) {
        if (!isMove(action)) {
            return false;
        }
        if (snake.getSize() > 1 && action == opposite(snake.getLastAction())) {
            return false;
        }
        return true;
    }

    public Position moveAgent(Snake snake, AgentAction action) {
        if (!isLegalMove(snake, action)) {
            return null;
        }
        Position newHead = nextPosition(snake.getHead(), action);
        snake.getPositions().add(0, newHead);
        Position removedTail = snake.getPositions().remove(snake.getPositions().size() - 1);
        snake.setLastAction(action);
        return removedTail;
    }

    // ---- Éliminations ----

    private void eliminateSnakes() {
        ArrayList<Snake> eliminated = new ArrayList<Snake>();

        for (Snake a : snakes) {
            Position head = a.getHead();

            // mur (sauf si invincible)
            if (!a.isInvincible() && walls[head.getX()][head.getY()]) {
                addOnce(eliminated, a);
            }

            // son propre corps
            for (int i = 1; i < a.getSize(); i++) {
                if (samePosition(head, a.getPositions().get(i))) {
                    addOnce(eliminated, a);
                }
            }

            // un autre snake (tête ou corps) : le plus grand élimine l'autre, à taille égale les deux sont éliminés
            for (Snake b : snakes) {
                if (b != a && occupies(b, head)) {
                    if (a.getSize() > b.getSize()) {
                        eliminateBySnake(eliminated, b);
                    } else if (a.getSize() < b.getSize()) {
                        eliminateBySnake(eliminated, a);
                    } else {
                        eliminateBySnake(eliminated, a);
                        eliminateBySnake(eliminated, b);
                    }
                }
            }
        }

        // éliminations simultanées : on retire tout le monde à la fin
        snakes.removeAll(eliminated);
    }

    
    private void eliminateBySnake(ArrayList<Snake> eliminated, Snake victim) {
        if (!victim.isInvincible()) {
            addOnce(eliminated, victim);
        }
    }

    private void addOnce(ArrayList<Snake> list, Snake snake) {
        if (!list.contains(snake)) {
            list.add(snake);
        }
    }


  
    private void takeItem(Snake snake, Position removedTail) {
        if (snake.isSick()) {
            return;
        }
        FeaturesItem item = itemAt(snake.getHead());
        if (item == null) {
            return;
        }

        ItemType type = item.getItemType();
        items.remove(item);

        if (type == ItemType.APPLE) {
            if (removedTail != null) {
                snake.getPositions().add(removedTail); 
            }
            spawnItem(ItemType.APPLE);
            if (random.nextDouble() < P_ITEM) {
                spawnBonusItem();
            }
        } else if (type == ItemType.SICK_BALL) {
            snake.becomeSick();
        } else if (type == ItemType.INVINCIBILITY_BALL) {
            snake.becomeInvincible();
        } else if (type == ItemType.BOX) {
            if (random.nextBoolean()) {
                snake.becomeSick();
            } else {
                snake.becomeInvincible();
            }
        }
    }


private void spawnItem(ItemType type) {
    ArrayList<Position> freeCells = new ArrayList<Position>();
    for (int x = 0; x < map.getSizeX(); x++) {
        for (int y = 0; y < map.getSizeY(); y++) {
            Position p = new Position(x, y);
            if (!walls[x][y] && !isOccupiedBySnake(p) && itemAt(p) == null) {
                freeCells.add(p);
            }
        }
    }
    if (freeCells.isEmpty()) {
        return;
    }
    Position cell = freeCells.get(random.nextInt(freeCells.size()));
    items.add(new FeaturesItem(cell.getX(), cell.getY(), type));
}


private void spawnBonusItem() {
    ItemType[] bonus = { ItemType.SICK_BALL, ItemType.INVINCIBILITY_BALL, ItemType.BOX };
    spawnItem(bonus[random.nextInt(bonus.length)]);
}

    private FeaturesItem itemAt(Position p) {
        for (FeaturesItem item : items) {
            if (item.getX() == p.getX() && item.getY() == p.getY()) {
                return item;
            }
        }
        return null;
    }

    // ---- Outils ----

    private boolean isOccupiedBySnake(Position p) {
        for (Snake snake : snakes) {
            if (occupies(snake, p)) {
                return true;
            }
        }
        return false;
    }

    private boolean occupies(Snake snake, Position p) {
        for (Position q : snake.getPositions()) {
            if (samePosition(p, q)) {
                return true;
            }
        }
        return false;
    }

    private boolean samePosition(Position p, Position q) {
        return p.getX() == q.getX() && p.getY() == q.getY();
    }

    
    private Position nextPosition(Position p, AgentAction action) {
        int x = p.getX();
        int y = p.getY();
        switch (action) {
            case MOVE_UP:
                y--;
                break;
            case MOVE_DOWN:
                y++;
                break;
            case MOVE_LEFT:
                x--;
                break;
            case MOVE_RIGHT:
                x++;
                break;
            default:
                break;
        }
        int sizeX = map.getSizeX();
        int sizeY = map.getSizeY();
        x = (x + sizeX) % sizeX;
        y = (y + sizeY) % sizeY;
        return new Position(x, y);
    }

    private boolean isMove(AgentAction action) {
        return action == AgentAction.MOVE_UP || action == AgentAction.MOVE_DOWN
                || action == AgentAction.MOVE_LEFT || action == AgentAction.MOVE_RIGHT;
    }

    private AgentAction opposite(AgentAction action) {
        if (action == AgentAction.MOVE_UP) return AgentAction.MOVE_DOWN;
        if (action == AgentAction.MOVE_DOWN) return AgentAction.MOVE_UP;
        if (action == AgentAction.MOVE_LEFT) return AgentAction.MOVE_RIGHT;
        if (action == AgentAction.MOVE_RIGHT) return AgentAction.MOVE_LEFT;
        return null;
    }

    // ---- Accesseurs pour la vue ----

    public ArrayList<FeaturesSnake> getFeaturesSnakes() {
        ArrayList<FeaturesSnake> list = new ArrayList<FeaturesSnake>();
        for (Snake snake : snakes) {
            list.add(snake.getFeatures());
        }
        return list;
    }

    public ArrayList<FeaturesItem> getItems() {
        return items;
    }

    public ArrayList<Snake> getSnakes() {
        return snakes;
    }

    public InputMap getMap() {
        return map;
    }
    public ClavierStrategie getClavier() {
    return clavier;
}
}
