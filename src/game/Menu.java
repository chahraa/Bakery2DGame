package game;

import javax.swing.*;
import java.awt.*;

public class Menu extends JFrame {

    public Menu() {
        setTitle("Keep track of your levels");
        setSize(600, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        Container pane = getContentPane();
        pane.setLayout(new BorderLayout());

        // Top Panel
        JPanel top = new JPanel();
        top.setBackground(Color.DARK_GRAY);
        JLabel title = new JLabel("Here is your progress in becoming a professional baker , continue your attempts !");
        title.setFont(new Font("Arial", Font.BOLD, 12));
        title.setForeground(Color.WHITE);
        top.add(title);

        // Button Panel
        JPanel levelsPanel = new JPanel(new GridLayout(2, 2, 20, 20));
        levelsPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        // low panel
        JPanel backpanel = new JPanel();
        backpanel.setBackground(Color.DARK_GRAY);


        JButton level1 = new JButton("Banana Bread");
        JButton level2 = new JButton("Recipe 2");
        JButton level3 = new JButton("Recipe 3");
        JButton level4 = new JButton("Recipe 4");

        level1.addActionListener(e -> {
            dispose();
            Game game = new Game();
            game.startLevel(1);
        });

        level2.addActionListener(e ->
                {
                    dispose();
                    Game game = new Game();
                    game.startLevel(2);
                }
        );
        level3.addActionListener(e ->
                {
                    dispose();
                    Game game = new Game();
                    game.startLevel(3);
                }
        );
        level4.addActionListener(e ->
                {
                    dispose();
                    Game game = new Game();
                    game.startLevel(4);
                }
        );

        levelsPanel.add(level1);
        levelsPanel.add(level2);
        levelsPanel.add(level3);
        levelsPanel.add(level4);


        JButton back = new JButton("Back to Sign Up");
        backpanel.add(back);
        back.addActionListener(e -> {
                    dispose();
                    new Firstwindow();
                });

        pane.add(top, BorderLayout.NORTH);
        pane.add(levelsPanel, BorderLayout.CENTER);
        pane.add(backpanel, BorderLayout.SOUTH);

        setVisible(true);
    }
}
