package inkball;
import java.util.ArrayList;

import processing.core.PImage;
import processing.core.PVector;

public class AccelerationTile extends BoardObject{
    
    private String direction;
    int WIDTH = 32;
    int HEIGHT = 32;

    public AccelerationTile(float x, float y, String direction) {
        super(x,y);
        this.direction = direction;
    }


    /**
     * Checks if a ball is on the acceleration tile
     */
    public void checkOverlap() {
        ArrayList<Ball> balls = App.tileBalls;

        for (Ball curBall: balls) {
            
            float[] nextFrameCoords = curBall.getNextFrameCoords();
            float nextX = nextFrameCoords[0];
            float nextY = nextFrameCoords[1];

            if((x * App.CELLSIZE) + WIDTH > nextX &&                    // Overlaps right side
                    x * App.CELLSIZE < nextX + (2 * Ball.RADIUS) &&      // Overlaps left side
                    (y * App.CELLSIZE) + HEIGHT > nextY &&                  // Overlaps bottom 
                    y * App.CELLSIZE < nextY + (2 * Ball.RADIUS)) { 
                    
                    
                    if (direction.equals("up")) {
                        curBall.accelerate(new PVector(0, -1));
                    }

                    if (direction.equals("down")) {
                        curBall.accelerate(new PVector(0, 1));
                    }

                    if (direction.equals("left")) {
                        curBall.accelerate(new PVector(-1, 0));
                    }

                    if (direction.equals("right")) {
                        curBall.accelerate(new PVector(1, 0));
                    }
                    

                    
                    
                }


        }


    }



    /**
     * Draws the acceleration tile
     * @param app, App object
     */
    public void draw(App app) {

        if (direction.equals("up")) {
            PImage accelerationup = app.getSprite("accelerationup");
            app.image(accelerationup, x*App.CELLSIZE, y*App.CELLSIZE + App.TOPBAR);
        }

        if (direction.equals("down")) {
            PImage accelerationdown = app.getSprite("accelerationdown");
            app.image(accelerationdown, x*App.CELLSIZE, y*App.CELLSIZE + App.TOPBAR);   
        }

        if (direction.equals("left")) {
            PImage accelerationleft = app.getSprite("accelerationleft");
            app.image(accelerationleft, x*App.CELLSIZE, y*App.CELLSIZE + App.TOPBAR);
        }

        if (direction.equals("right")) {
            PImage accelerationright = app.getSprite("accelerationright");
            app.image(accelerationright, x*App.CELLSIZE, y*App.CELLSIZE + App.TOPBAR);
        }

        checkOverlap();


    }

}
