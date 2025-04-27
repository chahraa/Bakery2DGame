package game;
import city.cs.engine.BodyImage;
import org.jbox2d.common.Vec2;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

// This class Controls the baker using the keyboard (key listener)
/**
 * The BakerController class handles player keyboard input to control the baker's movement.
 * Supports walking, running, jumping, falling, and flipping directions.
 */
public class BakerController implements KeyListener {
    private static final float walk = 4.5f; // the walking speed
    private static final float run = 8.0f; // the running speed
    private static final float jump = 11f; // how much power does he have when he jumps
    private final Baker baker;
    private boolean running = false; // control of the baker when using Shift
    private boolean facingRight = true; // Control of the baker to flip when he turns left and right
    private final BodyImage right = new BodyImage("data/baker2.png", 4.8f);
    private final BodyImage left = new BodyImage("data/baker2flipped.png", 4.8f);  // both images of baker when switching between left and right

    /**
     * Creates a new BakerController for controlling the specified baker.
     *
     * @param b The baker character to control.
     */
    public BakerController(Baker b) {
        this.baker = b;
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        // shift button to run
        switch (code) {
            case KeyEvent.VK_SHIFT:
                running = true;
                break;
                // left button to go left
            case KeyEvent.VK_LEFT:
                moveBaker(-1);
                break;
                // right button to go right
            case KeyEvent.VK_RIGHT:
                moveBaker(1);
                break;
                // space button to jump
            case KeyEvent.VK_SPACE:
                performJump();
                break;
                // down button to go down
            case KeyEvent.VK_DOWN:
                Vec2 velocity = baker.getLinearVelocity();
                baker.setLinearVelocity(new Vec2(velocity.x, -15f)); // strong fast fall down
                break;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();
        // control of tge running
        switch (code) {
            case KeyEvent.VK_SHIFT:
                running = false;
                break;
                // control of switch between left and right
            case KeyEvent.VK_LEFT :
            case KeyEvent.VK_RIGHT:
                baker.stopWalking();
                break;
        }
    }

    /**
     * Moves the baker left or right based on current running or walking speed.
     *
     * @param direction Direction of movement
     */
    // a method to control the speed of tha baker when he walks and runs
    private void moveBaker(int direction) {
        float speed = running ? run : walk;
        baker.startWalking(direction * speed);
        if (direction > 0 && !facingRight) {
            flipBaker(true);
        } else if (direction < 0 && facingRight) {
            flipBaker(false);
        }
    }
    // a method to switch between images between left and right
    /**
     * Flips the baker's image based on direction.
     *
     * @param faceRight True if facing right, false if facing left.
     */
    private void flipBaker(boolean faceRight) {
        facingRight = faceRight;
        baker.removeAllImages();
        if (faceRight) {
            baker.addImage(right);
        } else {
            baker.addImage(left);
        }
    }

    /**
     * Makes the baker perform a jump.
     * Adds a small boost if running and shift button is hit.
     */
    private void performJump() {
        Vec2 currentVelocity = baker.getLinearVelocity();
        float boost = running ? 2f : 0f;
        baker.setLinearVelocity(new Vec2(currentVelocity.x, jump + boost));
    }





}
