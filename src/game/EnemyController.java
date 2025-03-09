package game;
import city.cs.engine.*;
import org.jbox2d.common.Vec2;

// This class controls the enemy flow in the world
public class EnemyController implements StepListener {
    private final Enemy enemy;
    private final float leftBoundary, rightBoundary; // both end stops of the enemy
    private final float speed = 2.0f; // Movement speed
    private  int direction = 1; // 1 = Right, -1 = Left

    public EnemyController(Enemy enemy, float leftBoundary, float rightBoundary) {
        this.enemy = enemy;
        this.leftBoundary = leftBoundary;
        this.rightBoundary = rightBoundary;

        // Add the controller to the world step listener
        enemy.getWorld().addStepListener(this);
    }

    @Override
    // a method to move the enemy horizontally on top of the platform back and forth
    public void preStep(StepEvent e) {
        // Move the enemy horizontally
        enemy.setLinearVelocity(new Vec2(speed * direction, 0));
        // Get current position
        float currentX = enemy.getPosition().x;
        // Check if the enemy reaches the boundaries and reverse direction
        if (currentX >= rightBoundary) {
            direction = -1; // Move left
        } else if (currentX <= leftBoundary) {
            direction = 1; // Move right
        }
    }

    @Override
    public void postStep(StepEvent e) {
        // Not needed, but must be implemented
    }
}
