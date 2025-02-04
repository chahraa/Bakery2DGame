package game;

import city.cs.engine.*;
import city.cs.engine.Shape;
import org.jbox2d.common.Vec2;

import javax.swing.JFrame;

import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.util.Random;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

/**
 * Your main game entry point
 */
public class Game {


    /** Initialise a new Game. */
    public Game() {

        //1. make an empty game world
        World world = new World();

        Random ran  = new Random();


        //2. populate it with bodies (ex: platforms, collectibles, characters)

        //make the ground
        Shape shape = new BoxShape(11, 0.5f);
        StaticBody ground = new StaticBody(world, shape);  // in order to create a body it needs to be places in the used world and be given its shape (two parameters)
        ground.setPosition(new Vec2(0f, -11.5f)); // the  numbers are raped into objects in order to get into position

        // make a platform
        Shape platformShape = new BoxShape(3.5f, 0.5f);
        StaticBody platform1 = new StaticBody(world, platformShape);
        platform1.setPosition(new Vec2(-5, 5.5f));
        platform1.rotateDegrees(135);

        // other added platforms
        Shape platformshape2 = new BoxShape(6.5f, 0.5f);
        StaticBody platform3 = new StaticBody(world, platformShape);
        platform3.setPosition(new Vec2(8, 5.5f));

        StaticBody platform4 = new StaticBody(world, platformshape2);
        platform4.setPosition(new Vec2(-10.5f, -4.5f));
        platform4.rotateDegrees(90);

        StaticBody platform5 = new StaticBody(world, platformshape2);
        platform5.setPosition(new Vec2(10.5f, -4.5f));
        platform5.rotateDegrees(-90);


        // this is the ball
        Shape ball = new CircleShape(1.5f);
        StaticBody ball1 = new StaticBody(world, ball);
        ball1.setFillColor(Color.RED);
        ball1.setPosition(new Vec2(-4, 7.3f));

        world.addStepListener(new StepListener() {
            int t=0;
            @Override
            public void preStep(StepEvent stepEvent) {
                if (t%180==0) {
                    DynamicBody ball2 = new DynamicBody(world, ball);
                    int j = ran.nextInt(-10,0);
                    ball2.setPosition(new Vec2(j, 20));
                }
                t++;
            }

            @Override
            public void postStep(StepEvent stepEvent) {

            }
        });




        // make a character (with an overlaid image)
        Shape studentShape = new BoxShape(1,2); // the height that is here is double the height that should be in the image
        Walker student = new Walker(world, studentShape);
        student.setPosition(new Vec2(9,-9));
        student.addImage(new BodyImage("data/student.png", 4));

        // student.setLinearVelocity(new Vec2(0, 10f));/**/
        // how to make him jump with pressing mouse or keyboard
        // student.setAngularVelocity(20.5f);

        // the bodies could be replaced with images instead of their actual shapes
        // the height parameter given to the image is double the half height given to the shape


        // this method helps put the shape in an outline or a box in order to see the size of it compared to the image provided
        student.setAlwaysOutline(true);

        // all these objects and bodies are only created in memory and have memory locations that's why a view is needed in order to view them in the user interface


       Shape smallbox = new BoxShape(0.4f,0.2f);
       DynamicBody small = new DynamicBody(world, smallbox);
       small.setFillColor(Color.BLUE);
       small.setPosition(new Vec2(4.0f,-11));

        // a loop to create stack of boxes
        for(float i=0 ; i<4;i++){
           DynamicBody small2 = new DynamicBody(world, smallbox);
            small2.setFillColor(Color.BLUE);
            small2.putOn(4,small);
      }


        // creating domino effect
        Shape dominobox = new BoxShape(3.5f, 0.5f);
        for(int i=6;i>-7;i-=3){
            DynamicBody domino = new DynamicBody(world,dominobox);
            domino.rotateDegrees(-90);
            domino.setPosition(new Vec2(i, -7.5f));
            if(i==-6)
            {
                domino.rotateDegrees(-40);
            }
        }


        //3. make a view to look into the game world
        UserView view = new UserView(world, 500, 500);

        // this is a way to centre the view in the student body
        // view.setCentre(new Vec2(7, -9));

        // a way to zoom the view to capture more of the world
        //view.setZoom(14.0f);



        //optional: draw a 1-metre grid over the view
        // view.setGridResolution(1);


        //4. create a Java window (frame) and add the game
        //   view to it
        final JFrame frame = new JFrame("City Game");
        frame.add(view);
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                super.keyPressed(e);
                if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                    student.jump(10);
                }
            }
        });
        // enable the frame to quit the application
        // when the x button is pressed
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationByPlatform(true);
        // don't let the frame be resized
        frame.setResizable(false);
        // size the frame to fit the world view
        frame.pack();
        // finally, make the frame visible
        frame.setVisible(true);

        //optional: uncomment this to make a debugging view
        //  JFrame debugView = new DebugViewer(world, 500, 500);

        // start our game world simulation!
        world.start();
    }

    /** Run the game. */
    public static void main(String[] args) {

        new Game();
    }
}
