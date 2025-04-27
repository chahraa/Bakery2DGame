
package game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * The Game class manages the main gameplay session.
 *
 * It loads levels, controls the view and GUI, handles level transitions,
 * pause/resume functionality, and restart/quit logic.
 */
public class Game {
    private Gamelevels currentLevel;
    private View view;
    private JFrame frame;
    private int levelnum =1 ;
    private Timer levelcheck;
    private boolean paused = false;
    /**
     * Creates and starts the first level of the game.
     */
    public Game() {
        startLevel(levelnum);
    }

    /**
     * Starts a specified level number, setting up the world, view, buttons, and event listeners.
     *
     * @param levelNum The number of the level to start (1-4).
     */
    public void startLevel(int levelNum) {
        this.levelnum = levelNum;
        switch (levelNum) {

            case 1 -> currentLevel = new Level1(this);
            case 2 -> currentLevel = new Level2(this);
            case 3 -> currentLevel = new Level3(this);
            case 4 -> currentLevel = new Level4(this);
        }

        if (view != null) {
            frame.remove(view);
        }

        String backgroundPath = switch (levelNum) {
            case 1 -> "data/background.jpg";
            case 2 -> "data/background2.png";
            case 3 -> "data/background3.jpg";
            case 4 -> "data/background4.jpg";
            default -> "data/background.jpg";
        };

        view = new View(currentLevel, 800, 600, currentLevel.getCollisionsControl(), backgroundPath);
        BakerController controller = new BakerController(currentLevel.getBaker());
        if(levelNum==1) {
            EnemyController enemyController = new EnemyController(currentLevel.getEnemy(), -8, -3);
        }

        view.addKeyListener(controller);
        view.addMouseListener(new GiveFocus(view));

        if (frame == null) {
            frame = new JFrame("Fight For The Perfect Recipe");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationByPlatform(true);
            frame.setResizable(false);
        }

        // Build layout
        JPanel gameContainer = new JPanel(new BorderLayout());

        // Top panel (buttons) with background image
        BackgroundPanel buttonPanel = new BackgroundPanel("data/buttonback.png");
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 100, 10));


        // Restart Button with Image
        ImageIcon restartIcon = new ImageIcon(new ImageIcon("data/restart.png").getImage().getScaledInstance(80, 40, Image.SCALE_SMOOTH));
        JButton restart = new JButton(restartIcon);
        restart.setFocusPainted(false);
        restart.setContentAreaFilled(false);
        restart.setBorderPainted(false);
        restart.addActionListener(e -> restartLevel());

        // Pause Button with Image
        ImageIcon pauseIcon = new ImageIcon(new ImageIcon("data/pause.png").getImage().getScaledInstance(80, 40, Image.SCALE_SMOOTH));
        JButton pause = new JButton(pauseIcon);
        pause.setFocusPainted(false);
        pause.setContentAreaFilled(false);
        pause.setBorderPainted(false);


        // Quit Button with Image
        ImageIcon quitIcon = new ImageIcon(new ImageIcon("data/backmenu.png").getImage().getScaledInstance(80, 40, Image.SCALE_SMOOTH));
        JButton quit = new JButton(quitIcon);
        quit.setFocusPainted(false);
        quit.setContentAreaFilled(false);
        quit.setBorderPainted(false);
        quit.addActionListener(e -> quitToMenu());

        pause.addActionListener(e -> {
            if (!paused) {
                currentLevel.stop();
                paused = true;
                pause.setText("Resume");
            } else {
                currentLevel.start();
                paused = false;
                pause.setText("Pause");
            }
        });

        buttonPanel.add(restart);
        buttonPanel.add(quit);
        buttonPanel.add(pause);


        frame.add(view);
        frame.pack();
        frame.setVisible(true);

        currentLevel.start();

        if (levelcheck != null) {
            levelcheck.stop();
        }

        levelcheck = new Timer(1000, new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                if (currentLevel.isCompleted()) {
                    levelcheck.stop();
                    nextLevel();
                }
            }
        });

        // Add to container
        view.setLayout(null);
        gameContainer.add(buttonPanel, BorderLayout.NORTH);
        gameContainer.add(view, BorderLayout.CENTER);

        frame.setContentPane(gameContainer);
        frame.pack();
        frame.setVisible(true);

        currentLevel.start();


        levelcheck.start();
    }

    /**
     * Loads and starts the next level after the current level is completed.
     */

    public void nextLevel() {
        levelnum++;
        if(isGameCompleted()){
            JOptionPane.showMessageDialog(null, "Congratulations for being a professional Baker !!");
        }else{
            startLevel(levelnum); // start next one once previous won
        }

    }

    /**
     * Restarts the current level, resetting the player and enemies.
     */
    public void restartLevel() {
        if (currentLevel != null) currentLevel.stop();
        startLevel(levelnum);
    }

    /**
     * Quits the current game and returns to the main menu screen.
     */

    public void quitToMenu() {
        if (currentLevel != null) {
            currentLevel.stop(); // stop the world
        }
        if (frame != null) {
            frame.dispose(); // close current frame
        }
        new Menu(); // return to menu screen
    }

    /**
     * Checks if the player has completed all the levels (recipes collected).
     *
     * @return True if all levels (1 to 4) are completed, false otherwise.
     */
    public boolean isGameCompleted() {
        return levelnum > 4;
    }
}
