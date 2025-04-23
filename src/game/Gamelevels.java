package game;

import city.cs.engine.World;

public abstract class Gamelevels extends World {
    private Game game;

    public Gamelevels(Game game) {
            this.game = game;
        }

        public abstract boolean isCompleted();
        public abstract Baker getBaker();

        public abstract Enemy getEnemy();

        public abstract CollisionsControl getCollisionsControl();


}