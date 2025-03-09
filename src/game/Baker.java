package game;
import city.cs.engine.*;
import org.jbox2d.common.Vec2;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;


public class Baker extends Walker {
    private static final Shape shape = new PolygonShape(-0.14f,1.6f, -0.56f,0.17f, -0.26f,-1.71f, 0.36f,-1.72f, 0.7f,0.15f, -0.14f,1.6f);

    private static final BodyImage image =
            new BodyImage("data/baker2.png", 4.9f);
    private List<StaticBody> hearts; // List to store heart images
    private int health;

    public Baker(World world) {
        super(world, shape);
        addImage(image);
        health = 3;

        // List to store heart images
        hearts = new ArrayList<>();

        // Create hearts and add to world
        createHearts(world);

    }
    private void createHearts(World world) {
        for (int i = 0; i < health; i++) {
            StaticBody heart = new StaticBody(world, new CircleShape(0.5f));
            heart.setAlwaysOutline(true);
            heart.addImage(new BodyImage("data/heart.png", 1.0f));  // Ensure you have this heart image
            heart.setPosition(new Vec2(-10.5f + i * 2f, 3.5f)); // Positioning hearts on the top-left corner
            hearts.add(heart);
        }
    }

    public void decreaseHealth(int amount) {
        if (health > 0) {
            health -= amount;

            // Remove the last heart (destroy the heart body)
            if (hearts.size() > 0) {
                StaticBody heart = hearts.remove(hearts.size() - 1);
                heart.destroy(); // Destroy the heart body from the world
            }

            // If health reaches 0, the player dies (optional: you can implement a game over here)
            if (health <= 0) {
                JOptionPane.showMessageDialog(null, "Game Over! The baker was has no more chances to bake!");
                System.exit(0);
                // You can add code here to handle player death (e.g., stop the game, show Game Over screen)
            }
        }
    }


    public List<StaticBody> getHearts() {
        return hearts;
    }

}