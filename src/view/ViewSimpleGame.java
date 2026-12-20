package view;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.awt.Point;
import java.util.Observable;
import java.util.Observer;

import javax.swing.JFrame;
import javax.swing.JLabel;

import model.Game;

/** Vue du SimpleGame : affiche le tour courant. Observateur du jeu. */
public class ViewSimpleGame implements Observer {

    private JFrame jFrame;
    private JLabel label;
    private Game game;

    public ViewSimpleGame(Game game) {
        this.game = game;
        game.addObserver(this);

        jFrame = new JFrame();
        jFrame.setTitle("Game");
        jFrame.setSize(new Dimension(700, 700));
        Dimension windowSize = jFrame.getSize();
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        Point centerPoint = ge.getCenterPoint();
        int dx = centerPoint.x - windowSize.width / 2;
        int dy = centerPoint.y - windowSize.height / 2 - 350;
        jFrame.setLocation(dx, dy);

        label = new JLabel("Turn : " + game.getCurrentTurn(), JLabel.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 20));
        jFrame.add(label);
        jFrame.setVisible(true);
    }

    @Override
    public void update(Observable o, Object arg) {
        label.setText("Turn : " + game.getCurrentTurn());
    }
}
