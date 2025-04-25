package game;
import city.cs.engine.*;
import org.jbox2d.common.Vec2;
import javax.swing.*;
import java.awt.geom.Arc2D;
import java.util.ArrayList;
import java.util.List;

// This is the main character class , the baker , once the game is run the baker is set into the view
public class Baker extends Walker {
    private static final Shape shape = new PolygonShape(-0.14f,1.6f, -0.56f,0.17f, -0.26f,-1.71f, 0.36f,-1.72f, 0.7f,0.15f, -0.14f,1.6f);
    // polygon editor is used in order to create a complex shape for the baker
    private static final BodyImage image =
            new BodyImage("data/baker2.png", 5.9f);
    // An image is added from the web for him
    private List<StaticBody> hearts; // The lives of the baker are stored in an array list in order to keep track of them
    private int health; // the number of these lives as well

    public Baker(World world, float posx, float posy,int level ) {
        super(world, shape);
        addImage(image);
        health = 3;
        setPosition(new Vec2(posx, posy));
        // List to store heart images
        hearts = new ArrayList<>();
        if(level==1) {
            // Create hearts and add to world
            createHearts(world);
        }

    }

    // hearts created in the view to keep track of the life of the user
    private void createHearts(World world) {
        for (int i = 0; i < health; i++) {
            StaticBody heart = new StaticBody(world, new CircleShape(0.5f));
            heart.addImage(new BodyImage("data/heart.png", 1.0f));
            heart.setPosition(new Vec2(-10.5f + i * 2f, 3.5f)); // Positioning hearts on the top-left corner
            hearts.add(heart);
        }
    }

    // once the knife is touched the health of the user decreases by one heart until he dies when there are 0 hearts left (created this by the help of AI)
    public void decreaseHealth(int amount) {
        if (health > 0) {
            health -= amount;
            if (hearts.size() > 0) {
                StaticBody heart = hearts.remove(hearts.size() - 1);
                heart.destroy(); // Destroy the heart body from the world
            }
            // If health reaches 0, the player dies
            if (health <= 0) {
                JOptionPane.showMessageDialog(null, "Game Over! The baker was has no more chances to bake!");
                System.exit(0);
            }
        }
    }

    public List<StaticBody> getHearts() {
        return hearts;
    }

}