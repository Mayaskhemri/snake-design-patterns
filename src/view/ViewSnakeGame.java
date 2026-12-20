package view;

import java.awt.Dimension;
import java.awt.GraphicsEnvironment;
import java.awt.Point;
import java.awt.event.KeyListener;
import java.util.Observable;
import java.util.Observer;

import javax.swing.JFrame;

import model.SnakeGame;


public class ViewSnakeGame implements Observer {

    private JFrame jFrame;
    private PanelSnakeGame panel;
    private SnakeGame game;

    public ViewSnakeGame(SnakeGame game, PanelSnakeGame panel, int sizeX, int sizeY) {
        this.game = game;
        this.panel = panel;
        game.addObserver(this);

        jFrame = new JFrame();
        jFrame.setTitle("Snake");
        // taille de la fenêtre en fonction de la taille de la map
        jFrame.setSize(new Dimension(sizeX * 40, sizeY * 40 + 30));
        Dimension windowSize = jFrame.getSize();
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        Point centerPoint = ge.getCenterPoint();
        int dx = centerPoint.x - windowSize.width / 2;
        int dy = centerPoint.y - windowSize.height / 2 - 150;
        jFrame.setLocation(dx, dy);

        jFrame.add(panel);
        jFrame.setVisible(true);
    }
    public void addKeyListener(KeyListener listener) {
    jFrame.addKeyListener(listener);
    }

    @Override
    public void update(Observable o, Object arg) {
        panel.updateInfoGame(game.getFeaturesSnakes(), game.getItems());
        panel.repaint();
    }
}
