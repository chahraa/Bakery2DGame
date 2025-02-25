package game;
import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class Baker extends DynamicBody {
    private static final Shape shape = new PolygonShape(-0.14f,1.6f, -0.56f,0.17f, -0.26f,-1.71f, 0.36f,-1.72f, 0.7f,0.15f, -0.14f,1.6f);

    private static final BodyImage image =
            new BodyImage("data/baker2.png", 4.5f);

    public Baker(World world) {
        super(world,shape);
        addImage(image);

    }
    public Baker getbaker(){
        return this;
    }



}