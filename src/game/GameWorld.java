package game;
import city.cs.engine.*;
import jdk.dynalink.beans.StaticClass;
import org.jbox2d.common.Vec2;

import java.awt.*;

public class GameWorld extends World{
    public GameWorld(){

        BoxShape s1 = new BoxShape(20f,1.5f);
        StaticBody plat1 = new StaticBody(this,s1);
        plat1.setPosition(new Vec2(0,-11.5f));
//        BodyImage im1 = new BodyImage("data/plat.png",20f);
//        plat1.addImage(im1);





    }
}
