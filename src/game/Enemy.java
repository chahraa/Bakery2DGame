package game;
import city.cs.engine.*;
import org.jbox2d.common.Vec2;

// this class creates an enemy (mad carrot) in the world
public class Enemy extends Walker {
    private static final Shape shape = new PolygonShape(-0.1f,1.7f, 1.36f,-1.34f, -1.37f,-1.35f, -0.1f,1.7f);
    private static final BodyImage image = new BodyImage("data/enemy2.png",3);



    public Enemy(World world,float x,float y) {
        super(world, shape);
        addImage(image);
        setPosition(new Vec2(x,y));


    }


}
