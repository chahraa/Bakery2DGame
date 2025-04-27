package game;
import javax.swing.*;
import java.awt.*;

/**
 * the BackgroundPanel Class allows adding a background to any panel component
 */
public class BackgroundPanel extends JPanel {
    private Image backgroundImage;

    /**
     * creates a new background for panels
     * @param path
     */
    public BackgroundPanel(String path) {
        backgroundImage = new ImageIcon(path).getImage();
    }

    /**
     * adds the background to the frame
     * @param g the <code>Graphics</code> object to protect
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
    }
}
