package game;

import city.cs.engine.World;

/**
 * The Gamelevels class is an abstract base for all level classes in the bakery game.
 *
 * Each level must implement methods to check completion, access the baker, enemy, and collision control.
 */
public abstract class Gamelevels extends World {
    private Game game;

    /**
     * Creates a new Gamelevels world associated with the main Game controller.
     *
     * @param game The main Game instance controlling the level flow.
     */
    public Gamelevels(Game game) {
            this.game = game;
        }

        public abstract boolean isCompleted();
        public abstract Baker getBaker();

        public abstract Enemy getEnemy();

        public abstract CollisionsControl getCollisionsControl();


}