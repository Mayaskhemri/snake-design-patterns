package model;

import java.util.ArrayList;

import agents.Strategy;
import utils.AgentAction;
import utils.ColorSnake;
import utils.FeaturesSnake;
import utils.Position;


public class Snake {

   
    public static final int EFFECT_DURATION = 20;

    private ArrayList<Position> positions;
    private AgentAction lastAction;
    private ColorSnake color;
    private int invincibleTimer;
    private int sickTimer;
    private Strategy strategy;

    public Snake(FeaturesSnake features, Strategy strategy) {
        this.positions = new ArrayList<Position>(features.getPositions());
        this.lastAction = features.getLastAction();
        this.color = features.getColorSnake();
        this.invincibleTimer = features.isInvincible() ? EFFECT_DURATION : 0;
        this.sickTimer = features.isSick() ? EFFECT_DURATION : 0;
        this.strategy = strategy;
    }

   
    public FeaturesSnake getFeatures() {
        return new FeaturesSnake(new ArrayList<Position>(positions), lastAction, color, isInvincible(), isSick());
    }

    
    public void updateEffects() {
        if (invincibleTimer > 0) {
            invincibleTimer--;
        }
        if (sickTimer > 0) {
            sickTimer--;
        }
    }

    public ArrayList<Position> getPositions() {
        return positions;
    }

    public Position getHead() {
        return positions.get(0);
    }

    public int getSize() {
        return positions.size();
    }

    public AgentAction getLastAction() {
        return lastAction;
    }

    public void setLastAction(AgentAction lastAction) {
        this.lastAction = lastAction;
    }

    public Strategy getStrategy() {
        return strategy;
    }

    public void setStrategy(Strategy strategy) {
        this.strategy = strategy;
    }

    public boolean isInvincible() {
        return invincibleTimer > 0;
    }

    public boolean isSick() {
        return sickTimer > 0;
    }

    public void becomeInvincible() {
        invincibleTimer = EFFECT_DURATION;
    }

    public void becomeSick() {
        sickTimer = EFFECT_DURATION;
    }
}
