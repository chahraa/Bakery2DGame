// Game.java
package game;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Game {
    private Gamelevels currentLevel;
    private View view;
    private JFrame frame;
    private int levelNumber = 1;
    private Timer levelChecker;
    private boolean isPaused = false;


    public Game() {
        startLevel(levelNumber);
    }

    public void startLevel(int levelNum) {
        switch (levelNum) {
            case 1 -> currentLevel = new Level1(this);
            case 2 -> currentLevel = new Level2(this);
            case 3 -> currentLevel = new Level3(this);
            case 4 -> currentLevel = new Level4(this);
            default -> {
                JOptionPane.showMessageDialog(null, "🎉 Congratulations! You've completed all recipes!");
                System.exit(0);
                return;
            }
        }

        if (view != null) {
            frame.remove(view);
        }

        String backgroundPath = switch (levelNum) {
            case 1 -> "data/background.jpg";
            case 2 -> "data/background.jpg";
            case 3 -> "data/background.jpg";
            case 4 -> "data/background.jpg";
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

        frame.add(view);
        frame.pack();
        frame.setVisible(true);

        currentLevel.start();

        if (levelChecker != null) {
            levelChecker.stop();
        }

        levelChecker = new Timer(1000, new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                if (currentLevel.isCompleted()) {
                    levelChecker.stop();
                    nextLevel();
                }
            }
        });


        // Buttons Panel
        JPanel buttonPanel = new JPanel(null);
        buttonPanel.setOpaque(false); // transparent panel
        buttonPanel.setBounds(600, 10, 200, 50); // Adjust for your layout

        JButton restart = new JButton("Restart");
        restart.setBounds(0, 0, 90, 30);
        restart.addActionListener(e -> restartLevel());

        JButton quit = new JButton("Quit");
        quit.setBounds(100, 0, 80, 30);
        quit.addActionListener(e -> quitToMenu());

        JButton pause = new JButton("Pause");
        pause.setBounds(200, 0, 90, 30);
        pause.addActionListener(e -> {
            if (!isPaused) {
                currentLevel.stop(); // Pause the world
                isPaused = true;
                pause.setText("Resume");
            } else {
                currentLevel.start(); // Resume the world
                isPaused = false;
                pause.setText("Pause");
            }
        });

        buttonPanel.setBounds(490, 11, 300, 35); // wider space for 3 buttons

        // ADD TO VIEW
        buttonPanel.add(restart);
        buttonPanel.add(quit);
        buttonPanel.add(pause);
        view.setLayout(null);
        view.add(buttonPanel);
        view.revalidate();
        view.repaint();


        levelChecker.start();
    }

    public void nextLevel() {
        levelNumber++;
        startLevel(levelNumber);
    }

    public void restartLevel() {
        if (currentLevel != null) {
            currentLevel.stop(); // stop the current level world
        }
        startLevel(levelNumber); // restart the same level
    }

    public void quitToMenu() {
        if (currentLevel != null) {
            currentLevel.stop(); // stop the world
        }
        if (frame != null) {
            frame.dispose(); // close current frame
        }
        new Menu(); // return to menu screen
    }
}
