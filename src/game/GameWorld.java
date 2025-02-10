package game;
import city.cs.engine.*;
import city.cs.engine.Shape;
import org.jbox2d.common.Vec2;

import java.awt.*;

public class GameWorld extends World {
    public GameWorld() {
        super();

        //make the ground
        Shape shape = new BoxShape(11, 0.5f);
        StaticBody ground = new StaticBody(this, shape);  // in order to create a body it needs to be places in the used world and be given its shape (two parameters)
        ground.setPosition(new Vec2(0f, -11.5f)); // the  numbers are raped into objects in order to get into position

        // make a platform
        Shape platformShape = new BoxShape(3.5f, 0.5f);
        StaticBody platform1 = new StaticBody(this, platformShape);
        platform1.setPosition(new Vec2(-5, 5.5f));
        platform1.rotateDegrees(135);

        // other added platforms
        Shape platformshape2 = new BoxShape(6.5f, 0.5f);
        StaticBody platform3 = new StaticBody(this, platformShape);
        platform3.setPosition(new Vec2(8, 5.5f));

        StaticBody platform4 = new StaticBody(this, platformshape2);
        platform4.setPosition(new Vec2(-10.5f, -4.5f));
        platform4.rotateDegrees(90);

        StaticBody platform5 = new StaticBody(this, platformshape2);
        platform5.setPosition(new Vec2(10.5f, -4.5f));
        platform5.rotateDegrees(-90);


        // this is the ball
        Shape ball = new CircleShape(1.5f);
        StaticBody ball1 = new StaticBody(this, ball);
        ball1.setFillColor(Color.RED);
        ball1.setPosition(new Vec2(-4, 7.3f));

//        this.addStepListener(new StepListener() {
//            int t=0;
//            @Override
//            public void preStep(StepEvent stepEvent) {
//                if (t%180==0) {
//                    DynamicBody ball2 = new DynamicBody(this, ball);
//                    int j = ran.nextInt(-10,0);
//                    ball2.setPosition(new Vec2(j, 20));
//                }
//                t++;
//            }
//
//            @Override
//            public void postStep(StepEvent stepEvent) {
//
//            }
//        });




        // make a character (with an overlaid image)
        Student student = new Student(this);
        student.setPosition(new Vec2(7, -9));
        student.setCredits(15);


        // student.setLinearVelocity(new Vec2(0, 10f));/**/
        // how to make him jump with pressing mouse or keyboard
        // student.setAngularVelocity(20.5f);

        // the bodies could be replaced with images instead of their actual shapes
        // the height parameter given to the image is double the half height given to the shape


        // this method helps put the shape in an outline or a box in order to see the size of it compared to the image provided
        student.setAlwaysOutline(true);

        // all these objects and bodies are only created in memory and have memory locations that's why a view is needed in order to view them in the user interface


        Shape smallbox = new BoxShape(0.4f,0.2f);
        DynamicBody small = new DynamicBody(this, smallbox);
        small.setFillColor(Color.BLUE);
        small.setPosition(new Vec2(4.0f,-11));

        // a loop to create stack of boxes
        for(float i=0 ; i<4;i++){
            DynamicBody small2 = new DynamicBody(this, smallbox);
            small2.setFillColor(Color.BLUE);
            small2.putOn(4,small);
        }


        // creating domino effect
        Shape dominobox = new BoxShape(3.5f, 0.5f);
        for(int i=6;i>-7;i-=3){
            DynamicBody domino = new DynamicBody(this,dominobox);
            domino.rotateDegrees(-90);
            domino.setPosition(new Vec2(i, -7.5f));
            if(i==-6)
            {
                domino.rotateDegrees(-40);
            }
        }
    }
}