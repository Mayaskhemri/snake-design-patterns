package view;

import java.awt.Dimension;
import java.awt.GraphicsEnvironment;
import java.awt.GridLayout;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Observable;
import java.util.Observer;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import controller.AbstractController;
import model.Game;

/**
 * Interface de commande du jeu. Observateur du jeu (compteur de tours).
 * Le contrôleur est la "stratégie" de la vue : la vue lui délègue les actions de l'utilisateur.
 */
public class ViewCommand implements Observer {

    private JFrame jFrame;
    private AbstractController controller;
    private Game game;

    private JButton restartButton;
    private JButton playButton;
    private JButton stepButton;
    private JButton pauseButton;
    private JSlider slider;
    private JLabel turnLabel;

    public ViewCommand(AbstractController controller, Game game) {
        this.controller = controller;
        this.game = game;
        game.addObserver(this);

        jFrame = new JFrame();
        jFrame.setTitle("Commande");
        jFrame.setSize(new Dimension(700, 250));
        Dimension windowSize = jFrame.getSize();
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        Point centerPoint = ge.getCenterPoint();
        int dx = centerPoint.x - windowSize.width / 2;
        int dy = centerPoint.y - windowSize.height / 2 + 350;
        jFrame.setLocation(dx, dy);

        // Panneau global coupé en deux dans la hauteur
        JPanel panel = new JPanel(new GridLayout(2, 1));

        // Haut : 4 boutons
        JPanel topPanel = new JPanel(new GridLayout(1, 4));
        Icon restartIcon = new ImageIcon("icons/icon_restart.png");
        Icon playIcon = new ImageIcon("icons/icon_play.png");
        Icon stepIcon = new ImageIcon("icons/icon_step.png");
        Icon pauseIcon = new ImageIcon("icons/icon_pause.png");
        restartButton = new JButton(restartIcon);
        playButton = new JButton(playIcon);
        stepButton = new JButton(stepIcon);
        pauseButton = new JButton(pauseIcon);
        topPanel.add(restartButton);
        topPanel.add(playButton);
        topPanel.add(stepButton);
        topPanel.add(pauseButton);

        // Bas : slider + compteur de tours
        JPanel bottomPanel = new JPanel(new GridLayout(1, 2));
        JPanel sliderPanel = new JPanel(new GridLayout(2, 1));
        JLabel sliderLabel = new JLabel("Number of turns per second", JLabel.CENTER);
        slider = new JSlider(1, 10, 1);
        slider.setMajorTickSpacing(1);
        slider.setPaintTicks(true);
        slider.setPaintLabels(true);
        sliderPanel.add(sliderLabel);
        sliderPanel.add(slider);
        turnLabel = new JLabel("Turn : " + game.getCurrentTurn(), JLabel.CENTER);
        bottomPanel.add(sliderPanel);
        bottomPanel.add(turnLabel);

        panel.add(topPanel);
        panel.add(bottomPanel);
        jFrame.add(panel);

        // Écouteurs : la vue délègue au contrôleur
        restartButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evenement) {
                ViewCommand.this.controller.restart();
            }
        });
        playButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evenement) {
                ViewCommand.this.controller.play();
            }
        });
        stepButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evenement) {
                ViewCommand.this.controller.step();
            }
        });
        pauseButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evenement) {
                ViewCommand.this.controller.pause();
            }
        });
        slider.addChangeListener(new ChangeListener() {
            public void stateChanged(ChangeEvent evenement) {
                ViewCommand.this.controller.setSpeed(slider.getValue());
            }
        });

        jFrame.setVisible(true);
    }

    /** Utilisé par les états (pattern State) pour activer/désactiver les boutons. */
    public void setButtonsEnabled(boolean restart, boolean play, boolean step, boolean pause) {
        restartButton.setEnabled(restart);
        playButton.setEnabled(play);
        stepButton.setEnabled(step);
        pauseButton.setEnabled(pause);
    }

    @Override
    public void update(Observable o, Object arg) {
        turnLabel.setText("Turn : " + game.getCurrentTurn());
    }
}
