package game;
import city.cs.engine.BodyImage;
import org.jbox2d.common.Vec2;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

// This class Controls the baker using the keyboard (key listener)
public class BakerController implements KeyListener {
    private static final float WALKING_SPEED = 4.5f; // the walking speed
    private static final float RUNNING_SPEED = 8.0f; // the running speed
    private static final float JUMP = 11f; // how much power does he have when he jumps
    private final Baker baker;
    private boolean isRunning = false; // control of the baker when using Shift
    private boolean isFacingRight = true; // Control of the baker to flip when he turns left and right
    private final BodyImage right = new BodyImage("data/baker2.png", 5.9f);
    private final BodyImage left = new BodyImage("data/baker2flipped.png", 5.9f);
    // both images of baker when switching between left and right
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
                isRunning = true;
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
                isRunning = false;
                break;
                // control of switch between left and right
            case KeyEvent.VK_LEFT :
            case KeyEvent.VK_RIGHT:
                baker.stopWalking();
                break;
        }
    }
    // a method to control the speed of tha baker when he walks and runs
    private void moveBaker(int direction) {
        float speed = isRunning ? RUNNING_SPEED : WALKING_SPEED;
        baker.startWalking(direction * speed);
        if (direction > 0 && !isFacingRight) {
            flipBaker(true);
        } else if (direction < 0 && isFacingRight) {
            flipBaker(false);
        }
    }
    // a method to switch between images between left and right
    private void flipBaker(boolean faceRight) {
        isFacingRight = faceRight;
        baker.removeAllImages();
        if (faceRight) {
            baker.addImage(right);
        } else {
            baker.addImage(left);
        }
    }
    
    private void performJump() {
        Vec2 currentVelocity = baker.getLinearVelocity();
        float boost = isRunning ? 2f : 0f;
        baker.setLinearVelocity(new Vec2(currentVelocity.x, JUMP + boost));
    }





}
