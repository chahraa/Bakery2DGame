
package game;

import city.cs.engine.UserView;
import javax.swing.*;
import java.awt.*;
import java.util.Map;

/**
 * The View class handles drawing the game's background and ingredient progress bars.
 */
public class View extends UserView {
    private final Image background;
    private final CollisionsControl collisionsControl;

    /**
     * Constructs a View displaying the given world with a background image and ingredient progress.
     *
     * @param world The current game level world.
     * @param width Width of the view.
     * @param height Height of the view.
     * @param collisionsControl Controls ingredient collection status.
     * @param backgroundPath Path to the background image.
     */
    public View(Gamelevels world, int width, int height, CollisionsControl collisionsControl, String backgroundPath) {
        super(world, width, height);
        this.background = new ImageIcon(backgroundPath).getImage();
        this.collisionsControl = collisionsControl;
    }


    /**
     * Paints the background image of the view.
     *
     * @param g Graphics2D object for painting.
     */
    @Override
    protected void paintBackground(Graphics2D g) {
        g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
    }


    /**
     * Paints the foreground, including ingredient progress bars.
     *
     * @param g Graphics2D object for painting.
     */
    @Override
    protected void paintForeground(Graphics2D g) {
        super.paintForeground(g);
        Map<String, Integer> ingredientProgress = collisionsControl.getIngredientProgress();
        g.setFont(new Font("Arial", Font.BOLD, 13));
        g.setColor(Color.BLACK);

        int xPos = 10;
        int yPos = 10;
        for (String ingredient : ingredientProgress.keySet()) {
            g.setColor(Color.BLACK);
            int progress = ingredientProgress.get(ingredient);
            String ingredientName = ingredient.split("/")[1].replace(".png", "");
            g.drawString(ingredientName + ": " + progress + "/1", xPos, yPos);
            yPos += 5;
            int barWidth = 50;
            int barHeight = 15;
            int progressWidth = (int) (barWidth * (progress / 1.0));
            g.setColor(Color.ORANGE);
            g.fillRect(xPos, yPos, barWidth, barHeight);
            g.setColor(Color.WHITE);
            g.fillRect(xPos, yPos, progressWidth, barHeight);
            yPos += 30;
        }
    }
}
