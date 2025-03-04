package game;

import city.cs.engine.Body;
import city.cs.engine.BodyImage;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.HashMap;

public class BakerController implements KeyListener {

    private static final float WALKING_SPEED = 3;

    private Baker baker;

    private HashMap<Body, BodyImage> hiddenImages = null;

    public BakerController(Baker b){
        baker = b;
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        // other key commands omitted
        if (code == KeyEvent.VK_LEFT) {
            baker.startWalking(-WALKING_SPEED);
        } else if (code == KeyEvent.VK_RIGHT) {
            baker.startWalking(WALKING_SPEED*2);
        }
        else if (code == KeyEvent.VK_UP){
            baker.jump(15);
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == KeyEvent.VK_LEFT) {
            baker.stopWalking();
        } else if (code == KeyEvent.VK_RIGHT) {
            baker.stopWalking();
        }
    }
}