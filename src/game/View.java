package game;
import city.cs.engine.UserView;
import javax.swing.*;
import java.awt.*;
import java.util.Map;

// This class implements a view to be added to the world
public class View extends UserView {
    private final Image background; // background image
    private final CollisionsControl collisionsControl;

    // constructor
    public View(GameWorld world, int width, int height, CollisionsControl collisionsControl) {
        super(world, width, height);
        background = new ImageIcon("data/background.jpg").getImage();
        this.collisionsControl = collisionsControl;
    }

    // a method to display the background
    @Override
    protected void paintBackground(Graphics2D g) {
        g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
    }

    // a method to display the bars progress whenever the baker collects an ingredient (help of AI to create this)
    @Override
    protected void paintForeground(Graphics2D g) {
        super.paintForeground(g);
        Map<String, Integer> ingredientProgress = collisionsControl.getIngredientProgress();
        g.setFont(new Font("Arial", Font.BOLD, 13));
        g.setColor(Color.BLACK);
        int marginRight = 10;  // A margin from the right edge
        int xPos = getWidth() - marginRight - 80;
        int yPos = 10;
        for (String ingredient : ingredientProgress.keySet()) {
            g.setColor(Color.black);
            int progress = ingredientProgress.get(ingredient);
            String ingredientName = ingredient.split("/")[1].replace(".png", "");
            g.drawString(ingredientName + ": " + progress + "/1", xPos, yPos);
            yPos += 5;
            int barWidth = 50;
            int barHeight = 15;
            int progressWidth = (int) (barWidth * (progress / 1.0));
            g.setColor(Color.ORANGE);
            g.fillRect(xPos, yPos, barWidth, barHeight); // Empty progress bar
            g.setColor(Color.WHITE);
            g.fillRect(xPos, yPos, progressWidth, barHeight); // Filled progress bar
            yPos += 30;
        }
    }
}

