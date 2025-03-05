package game;
import city.cs.engine.*;
import city.cs.engine.Shape;
import jdk.dynalink.beans.StaticClass;
import org.jbox2d.common.Vec2;

import java.awt.*;

public class GameWorld extends World{
    private Baker baker = new Baker(this) ;
    private Enemy enemy = new Enemy(this,-10,6.7f);

    public Baker getBaker() {
        return baker;
    }
    public Enemy getEnemy(){
        return enemy;
    }
    public GameWorld(){

        // try to make this into a loop
        Shape s1 = new BoxShape(12.5f, 1.3f);
        StaticBody plat1 = new StaticBody(this,s1);
        plat1.setPosition(new Vec2(0,-12f));
        plat1.addImage(new BodyImage("data/platform.jpg",2.7f));

        BoxShape s2 = new BoxShape(2.5f,1.2f);
        StaticBody plat2 = new StaticBody(this,s2);
        plat2.addImage(new BodyImage("data/jump.png",4f));
        plat2.setPosition(new Vec2(-6.8f,-5f));

        BoxShape s3 = new BoxShape(3.5f,1.2f);
        StaticBody plat3 = new StaticBody(this,s3);
        plat3.setPosition(new Vec2(6.8f,0f));
        plat3.addImage(new BodyImage("data/jump.png",5.5f));

        BoxShape s4 = new BoxShape(7.2f,0.6f);
        StaticBody plat4 = new StaticBody(this,s4);
        plat4.addImage(new BodyImage("data/platform.jpg",1.2f));
        plat4.setPosition(new Vec2(-9,6.5f));

        BoxShape s5 = new BoxShape(0.9f,0.8f);
        StaticBody knife = new StaticBody(this,s5);
        knife.addImage(new BodyImage("data/knife.png",2.5f));
        knife.setPosition(new Vec2(6.8f,2.2f));

        IngredientSetup spawner = new IngredientSetup(this);











    }
}
