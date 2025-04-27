package game;

import javax.swing.*;
import java.awt.*;


public class Firstwindow extends JFrame {
    private JTextField username;
    private JPasswordField password;
    SoundController backgroundMusic = new SoundController();

    public Firstwindow() {
        setTitle("Login to Start Game");
        setSize(600, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Main panel
        Container pane = getContentPane();
        pane.setLayout(new BorderLayout());

        JPanel top = new JPanel();
        top.setBackground(Color.GRAY);
        JLabel title = new JLabel("Welcome to your favorite bakery");
        title.setFont(new Font("Serif", Font.BOLD, 20));
        title.setForeground(Color.WHITE);
        top.add(title);

        JPanel body = new JPanel(new GridLayout(2, 2, 10, 10));
        body.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        body.setBackground(Color.getHSBColor(113,22,33));
        body.setBorder(BorderFactory.createLineBorder(Color.black));

        username = new JTextField();
        username.setBackground(Color.white);
        password = new JPasswordField();
        password.setBackground(Color.white);

        body.add(new JLabel("Username:"));
        body.add(username);
        body.add(new JLabel("Password:"));
        body.add(password);

        // Buttons
        JPanel buttons = new JPanel();
        JButton loginButton = new JButton("Start");
        buttons.setBackground(Color.GRAY);
        buttons.add(loginButton);

        JButton quit = new JButton("Quit Game");
        buttons.setBackground(Color.GRAY);
        buttons.add(quit);


        // Add panel to frame
        pane.add(top, BorderLayout.NORTH);
        pane.add(body, BorderLayout.CENTER);
        pane.add(buttons, BorderLayout.SOUTH);

        // Action for login
        loginButton.addActionListener(e -> {
            String user = username.getText();
            char[] pass = password.getPassword();

            if (!user.isEmpty() && pass.length > 0) {
                dispose();
                new Menu(); // launch the menu once log in successful
            } else {
                JOptionPane.showMessageDialog(this, "Please enter both username and password");
            }
        });

        // Action to quit
        quit.addActionListener(e -> {
            System.exit(0);
        });

        setVisible(true);
        backgroundMusic.playSound("data/background.wav", true); // true = loop forever
    }
}
