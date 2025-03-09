package game;

import city.cs.engine.BodyImage;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class BakerController implements KeyListener {

    private static final float WALKING_SPEED = 4.5f;
    private static final float RUNNING_SPEED = 8.0f;
    private static final float JUMP_FORCE = 11f;

    private final Baker baker;
    private boolean isRunning = false;
    private boolean isFacingRight = true;

    private final BodyImage rightImage = new BodyImage("data/baker2.png", 4.9f);
    private final BodyImage leftImage = new BodyImage("data/baker2flipped.png", 4.9f);

    public BakerController(Baker b) {
        this.baker = b;
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();

        switch (code) {
            case KeyEvent.VK_SHIFT:
                isRunning = true;
                break;

            case KeyEvent.VK_LEFT:
                moveBaker(-1);
                break;

            case KeyEvent.VK_RIGHT:
                moveBaker(1);
                break;

            case KeyEvent.VK_SPACE:
                    baker.jump(JUMP_FORCE);
                break;

            case KeyEvent.VK_DOWN:
                baker.setLinearVelocity(baker.getLinearVelocity().mul(1.5f));
                break;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();

        switch (code) {
            case KeyEvent.VK_SHIFT:
                isRunning = false;
                break;

            case KeyEvent.VK_LEFT:
            case KeyEvent.VK_RIGHT:
                baker.stopWalking();
                break;
        }
    }

    private void moveBaker(int direction) {
        float speed = isRunning ? RUNNING_SPEED : WALKING_SPEED;
        baker.startWalking(direction * speed);

        if (direction > 0 && !isFacingRight) {
            flipBaker(true);
        } else if (direction < 0 && isFacingRight) {
            flipBaker(false);
        }
    }

    private void flipBaker(boolean faceRight) {
        isFacingRight = faceRight;

        baker.removeAllImages();
        if (faceRight) {
            baker.addImage(rightImage);
        } else {
            baker.addImage(leftImage);
        }
    }

    public void decreaseHealth(int amount) {

    }
}
