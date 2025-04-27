
package game;
import city.cs.engine.*;
import org.jbox2d.common.Vec2;

// This class controls the enemy flow in the world
/**
 * The EnemyController class handles the  movement of an enemy
 *
 * It makes the enemy move back and forth across a platform.
 */
public class EnemyController implements StepListener {
    private final Enemy enemy;
    private final float left, right; // both end stops of the enemy
    private final float speed = 2.0f; // Movement speed
    private  int direction = 1; // 1 = Right, -1 = Left

    /**
     * Constructs an EnemyController for a specific enemy and boundaries.
     *
     * @param enemy The enemy to control.
     * @param leftBoundary The left limit of enemy movement.
     * @param rightBoundary The right limit of enemy movement.
     */
    public EnemyController(Enemy enemy, float leftBoundary, float rightBoundary) {
        this.enemy = enemy;
        this.left = leftBoundary;
        this.right = rightBoundary;

        // Add the controller to the world step listener
        enemy.getWorld().addStepListener(this);
    }


    /**
     * Updates the enemy's horizontal movement every step.
     * Reverses direction when reaching boundaries.
     *
     * @param e The step event.
     */
    @Override
    // a method to move the enemy horizontally on top of the platform back and forth
    public void preStep(StepEvent e) {
        // Move the enemy horizontally
        enemy.setLinearVelocity(new Vec2(speed * direction, 0));
        // Get current position
        float currentX = enemy.getPosition().x;
        // Check if the enemy reaches the boundaries and reverse direction
        if (currentX >= right) {
            direction = -1; // Move left
        } else if (currentX <= left) {
            direction = 1; // Move right
        }
    }

    /**
     * Not used but required by the StepListener interface.
     *
     * @param e The step event.
     */
    @Override
    public void postStep(StepEvent e) {
        // Not needed, but must be implemented
    }
}
