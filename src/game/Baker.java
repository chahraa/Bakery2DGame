package game;
import city.cs.engine.*;

public class Baker extends DynamicBody {
    private static final Shape shape = new BoxShape(1,2);

    private static final BodyImage image =
            new BodyImage("data/student.png", 4f);

    public Baker(World world) {
        super(world,shape);
        addImage(image);
    }



}