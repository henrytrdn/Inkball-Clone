package inkball;

import processing.core.PImage;
import java.util.*;

public class Wall extends BoardObject {

    private String colour;
    public int WIDTH;
    public int HEIGHT;
    private String originalColour;

    public int collisionBuffer = 0;

    boolean xDetectedFirst = false;
    boolean yDetectedFirst = false;
    boolean detectionFlag = false;

    public Wall (int x, int y, String colour) {
        super(x, y);
        this.colour = colour;
        this.originalColour = colour;
        this.WIDTH = 32;
        this.HEIGHT = 32;
    }

    /**
     * Returns the colour of the wall
     * @return colour
     */
    public String getColour() {
        return this.colour;
    }


    /**
     * Sets the colour of the wall
     * @param colour, colour
     */
    public void setColour(String colour) {
        this.colour = colour;
    }


    /**
     * Sets the colour of the wall to its original colour
     */
    public void setOriginalColour() {
        this.colour = originalColour;
    }


    /**
     * Returns the x coordinate
     * @return x
     */
    public float getX() {
        return this.x;
    }


    /**
     * Returns the y coordinate
     * @return y
     */
    public float getY() {
        return this.y;
    }


    /**
     * Checks for any collisions with a ball object
     */
    public void checkCollision() {
        ArrayList<Ball> balls = App.tileBalls;

        for (Ball curBall: balls) {

            float[] nextFrameCoords = curBall.getNextFrameCoords();
            float nextX = nextFrameCoords[0];
            float nextY = nextFrameCoords[1];
            
            //if (collisionBuffer % curBall.xVelocity() == 0.0) {

                if ((x * App.CELLSIZE) + WIDTH > nextX && x * App.CELLSIZE < nextX + (2 * Ball.RADIUS) && !detectionFlag) {
                    xDetectedFirst = true;
                    detectionFlag = true;

                    float[] next10FrameCoords = curBall.getNext3FrameCoords();
                    float next10X = next10FrameCoords[0];
                    float next10Y = next10FrameCoords[1];

                    if (!((x * App.CELLSIZE) + WIDTH > next10X &&
                    x * App.CELLSIZE < next10X + (2 * Ball.RADIUS) &&      
                    (y * App.CELLSIZE) + HEIGHT > next10Y &&                  
                    y * App.CELLSIZE < next10Y + (2 * Ball.RADIUS))) {
                        
                        detectionFlag = false;
                        xDetectedFirst = false;
                    }
                
                } else if ((y * App.CELLSIZE) + HEIGHT > nextY && y * App.CELLSIZE < nextY + (2 * Ball.RADIUS) && !detectionFlag) {
                    yDetectedFirst = true;
                    detectionFlag = true;

                    float[] next10FrameCoords = curBall.getNext3FrameCoords();
                    float next10X = next10FrameCoords[0];
                    float next10Y = next10FrameCoords[1];

                    if (!((x * App.CELLSIZE) + WIDTH > next10X &&
                    x * App.CELLSIZE < next10X + (2 * Ball.RADIUS) &&      
                    (y * App.CELLSIZE) + HEIGHT > next10Y &&                  
                    y * App.CELLSIZE < next10Y + (2 * Ball.RADIUS))) {
                        
                        detectionFlag = false;
                        yDetectedFirst = false;
                    }
                }


                if((x * App.CELLSIZE) + WIDTH > nextX &&                    // Overlaps right side
                    x * App.CELLSIZE < nextX + (2 * Ball.RADIUS) &&      // Overlaps left side
                    (y * App.CELLSIZE) + HEIGHT > nextY &&                  // Overlaps bottom 
                    y * App.CELLSIZE < nextY + (2 * Ball.RADIUS)) {      // Overlaps top
                    
                    //collisionBuffer = 1;
                    
                    if (xDetectedFirst) {
                        curBall.reflectY();
                    }

                    else if (yDetectedFirst) {
                        curBall.reflectX();
                    }

                    if (colour.equals("orange")) {
                        curBall.setColour(colour);
                    }
                    else if (colour.equals("blue")) {
                        curBall.setColour(colour);
                    }
                    else if (colour.equals("green")) {
                        curBall.setColour(colour);
                    }
                    else if (colour.equals("yellow")) {
                        curBall.setColour(colour);
                    }
                    
                    detectionFlag = false;
                    xDetectedFirst = false;
                    yDetectedFirst = false;

                    // // Check for left collision first
                    // if (nextX+12 < (x * App.CELLSIZE)) {
                    //     curBall.reflectX();
                    //     //System.out.println(curBall.getColour() + "LEFT collision" + (nextX + 12) + " " + (x*App.CELLSIZE) + " " + x + " " + y);
                    // }

                    // else if ((nextX + 12) > (x * App.CELLSIZE) + WIDTH) {  
                    //     curBall.reflectX();
                    //     //System.out.println(curBall.getColour() + "RIGHT collision" + (nextX + 12) + " " + ((x*App.CELLSIZE) + WIDTH) + " " + x + " " + y);
                    // }

                    // else {
                    //     curBall.reflectY();
                    // }

                }
            
            //} else {
              //  collisionBuffer++;
            //}

        }


    }


    /**
     * Draws the wall object onto the board
     * @param app, App object
     */
    public void draw(App app) {
        
        if (colour.equals("grey")) {
            PImage emptyWall = app.getSprite("wall0");
            app.image(emptyWall, x*App.CELLSIZE, y*App.CELLSIZE + App.TOPBAR);
        }

        if (colour.equals("orange")) {
            PImage orangeWall = app.getSprite("wall1");
            app.image(orangeWall, x*App.CELLSIZE, y*App.CELLSIZE + App.TOPBAR);
        }

        if (colour.equals("blue")) {
            PImage blueWall = app.getSprite("wall2");
            app.image(blueWall, x*App.CELLSIZE, y*App.CELLSIZE + App.TOPBAR);
        }

        if (colour.equals("green")) {
            PImage greenWall = app.getSprite("wall3");
            app.image(greenWall, x*App.CELLSIZE, y*App.CELLSIZE + App.TOPBAR);
        }

        if (colour.equals("yellow")) {
            PImage yellowWall = app.getSprite("wall4");
            app.image(yellowWall, x*App.CELLSIZE, y*App.CELLSIZE + App.TOPBAR);
        }

        checkCollision();

    }


    
}
