
package game;

import javax.swing.*;
import java.awt.*;

/**
 * The Menu class displays the main menu where players can choose to start different levels
 * or return to the login screen.
 */
public class Menu extends JFrame {

    /**
     * Constructs the main menu window with level selection and back button.
     */

    public Menu() {
        setTitle("Keep track of your levels");
        setSize(600, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        BackgroundPanel pane = new BackgroundPanel("data/menu.png"); // your background image
        pane.setLayout(new BorderLayout());
        setContentPane(pane);

        // Top Panel
        JPanel top = new JPanel();
        top.setBackground(Color.DARK_GRAY);
        JLabel title = new JLabel("Hi, Here is your progress in becoming a professional baker , continue your attempts !");
        title.setFont(new Font("Arial", Font.BOLD, 15));
        title.setForeground(Color.black);
        top.add(title);

        // Button Panel
        JPanel levelsPanel = new JPanel(new GridLayout(2, 2, 5, 5));
        levelsPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // low panel
        JPanel backpanel = new JPanel();
        backpanel.setBackground(Color.DARK_GRAY);



        JButton level1 = new JButton("Banana Bread");
        level1.setFont(new Font("Arial", Font.BOLD, 15));
        level1.setForeground(new Color(249, 166, 218));
        JButton level2 = new JButton("Chocolate chip Cookie");
        level2.setFont(new Font("Arial", Font.BOLD, 15));
        level2.setForeground(new Color(249, 166, 218));
        JButton level3 = new JButton("Blueberry Muffin");
        level3.setFont(new Font("Arial", Font.BOLD, 15));
        level3.setForeground(new Color(249, 166, 218));
        JButton level4 = new JButton("Cannelle");
        level4.setFont(new Font("Arial", Font.BOLD, 15));
        level4.setForeground(new Color(249, 166, 218));

        Dimension size = new Dimension(200, 60);
        level1.setPreferredSize(size);
        level2.setPreferredSize(size);
        level3.setPreferredSize(size);
        level4.setPreferredSize(size);

        levelsPanel.add(level1);
        levelsPanel.add(level2);
        levelsPanel.add(level3);
        levelsPanel.add(level4);

        // Wrapper panel to center the buttons nicely
        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setOpaque(false);
        centerWrapper.add(levelsPanel);


        // Now add the wrapper to center
        pane.add(centerWrapper, BorderLayout.CENTER);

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

        ImageIcon Icon = new ImageIcon(new ImageIcon("data/1page.png").getImage().getScaledInstance(80, 40, Image.SCALE_SMOOTH));
        JButton back = new JButton(Icon);
        back.setFocusPainted(false);
        back.setContentAreaFilled(false);
        back.setBorderPainted(false);

        backpanel.add(back);
        back.addActionListener(e -> {
                    dispose();
                    new Firstwindow().backgroundMusic.stopSound();
                });

        pane.add(top, BorderLayout.NORTH);
        pane.add(backpanel, BorderLayout.SOUTH);

        setVisible(true);
        top.setOpaque(false);
        levelsPanel.setOpaque(false);
        backpanel.setOpaque(false);
    }
}
