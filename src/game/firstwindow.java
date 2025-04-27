


package game;
import javax.swing.*;
import java.awt.*;

/**
 * The Firstwindow class creates the first sign-up for the bakery game.
 *
 * Players must enter their name to start the game.
 * If the login is successful, it transitions to the Menu screen.
 * This class also manages the background music for the login screen.
 *
 * Dependencies:
 * - Menu.java (transition after login)
 * - SoundController.java (for music)
 */
public class Firstwindow extends JFrame {
    private JTextField name;
    public SoundController backgroundMusic = new SoundController();

    public Firstwindow() {
        setTitle("Put your name and start baking");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Scale and set the background image
        ImageIcon originalBackground = new ImageIcon("data/1window.png");
        Image scaledImage = originalBackground.getImage().getScaledInstance(600, 500, Image.SCALE_SMOOTH);
        ImageIcon backgroundIcon = new ImageIcon(scaledImage);

        JLabel background = new JLabel(backgroundIcon);
        background.setLayout(null);
        setContentPane(background);

        // Title label
        JLabel title = new JLabel("Welcome to your favorite bakery Game");
        title.setFont(new Font("Serif", Font.BOLD, 22));
        title.setForeground(Color.BLACK);
        title.setBounds(100, 20, 450, 30);
        background.add(title);

        // Username label and field
        JLabel userLabel = new JLabel("Name:");
        userLabel.setForeground(Color.BLACK);
        userLabel.setBounds(150, 160, 80, 30);
        background.add(userLabel);

        name = new JTextField();
        name.setBounds(240, 160, 200, 30);
        name.setBackground(new Color(255, 255, 255, 200));
        background.add(name);


        // Resize Start button image
        ImageIcon startIcon = new ImageIcon("data/start.png");
        Image startImg = startIcon.getImage().getScaledInstance(100, 50, Image.SCALE_SMOOTH);
        JButton loginButton = new JButton(new ImageIcon(startImg));
        loginButton.setBounds(180, 280, 100, 50);
        loginButton.setFocusPainted(false);
        loginButton.setContentAreaFilled(false);
        loginButton.setBorderPainted(false);
        background.add(loginButton);

        // Resize Quit button image
        ImageIcon quitIcon = new ImageIcon("data/quit.png");
        Image quitImg = quitIcon.getImage().getScaledInstance(100, 50, Image.SCALE_SMOOTH);
        JButton quitButton = new JButton(new ImageIcon(quitImg));
        quitButton.setBounds(320, 280, 100, 50);
        quitButton.setFocusPainted(false);
        quitButton.setContentAreaFilled(false);
        quitButton.setBorderPainted(false);
        background.add(quitButton);



        // Button Actions
        loginButton.addActionListener(e -> {
            String user = name.getText();
            if (!user.isEmpty()) {
                dispose();
                new Menu();
            } else {
                JOptionPane.showMessageDialog(this, "Please enter your name");
            }
        });

        quitButton.addActionListener(e -> System.exit(0));

        setVisible(true);
        backgroundMusic.playSound("data/background.wav", true);
    }
}
