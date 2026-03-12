package inkball;

import java.nio.channels.Pipe;

import processing.core.PImage;
import processing.core.PVector;

public class Ball extends BoardObject {
    
    private String colour;
    public PVector velocity;

    public static int RADIUS = 10;

    private float spawnerCoordX; 
    private float spawnerCoordY;

    private boolean stop;

    public static float SPEED = (float) Math.sqrt(8);

    private float drawWidth = 24;
    private float drawHeight = 24;

    public Ball(float x, float y, String colour) {
        super(x, y);
        this.colour = colour;
        this.stop = false;
    }

    /**
     * Returns the colour of the ball
     * @return colour
     */
    public String getColour() {
        return this.colour;
    }


    /**
     * Sets the colour of the ball
     * @param colour, colour
     */
    public void setColour(String colour) {
        this.colour = colour;
    }



    /**
     * Sets the x and y coordinates of the ball
     * @param x, x coordinate
     * @param y, y coordinate
     */
    public void setCoord(float x, float y) {
        this.x = x;
        this.y = y;
    }



    /**
     * Sets the velocity vector of the ball
     * @param i, x component
     * @param j, y component
     */
    public void setVelocity(float i, float j) {
        this.velocity = new PVector(i, j);
        this.velocity.normalize();
        this.velocity.mult(Ball.SPEED);
    }


    /**
     * Returns the x component of the balls velocity
     * @return x velocity
     */
    public float xVelocity() {
        return velocity.x;
    }


    /**
     * Returns the y component of the balls velocity
     * @return y velocity
     */
    public float yVelocity() {
        return velocity.y;
    }


    /**
     * Moves the ball based off of its velocity
     */
    public void move() {
        this.x += velocity.x/App.FPS;
        this.y -= velocity.y/App.FPS;

    }

    
    /**
     * Increases the velocity vector of the ball
     * @param force, force vector
     */
    public void accelerate(PVector force) {
        velocity.x += force.x;
        velocity.y -= force.y;
    }


    /**
     * Sets the x coordinate onto the spawner the ball will spawn on
     * @param spawnerCoordX, x coordinate
     */
    public void setSpawnerCoordX(float spawnerCoordX) {
        this.spawnerCoordX = spawnerCoordX;
    }


    /**
     * Returns the x spawner coordinate
     * @return spawnerCoordX
     */
    public float getSpawnerCoordX() {
        return this.spawnerCoordX;
    }


    /**
     * Returns the y spawner coordinate
     * @return spawnerCoordY
     */
    public float getSpawnerCoordY() {
        return this.spawnerCoordY;
    }

    /**
     * Sets the y coordinate onto the spawner the ball will spawn on
     * @param spawnerCoordY, y coordinate
     */
    public void setSpawnerCoordY(float spawnerCoordY) {
        this.spawnerCoordY = spawnerCoordY;
    }



    /**
     * Returns the next frame coordinates of the ball
     * @return nextFrameCoords
     */
    public float[] getNextFrameCoords() {
        return new float[]{(x+(velocity.x/App.FPS))*App.CELLSIZE, (y-(velocity.y/App.FPS))*App.CELLSIZE};
    }


    /**
     * Returns the next coordinates of the ball in the next three frames
     * @return next3FrameCoords
     */
    public float[] getNext3FrameCoords() {
        return new float[]{(x+(velocity.x/10))*App.CELLSIZE, (y-(velocity.y/10))*App.CELLSIZE};
    }
 

    /**
     * Sets the stop flag to true
     */
    public void setStop() {
        this.stop = true;
    }


    /**
     * Returns the stop flag
     */
    public boolean getStop() {
        return this.stop;
    }


    /**
     * Unsets the stop flag to false
     */
    public void unsetStop() {
        this.stop = false;
    }


    /**
     * Reflects the balls x velocity
     */
    public void reflectX() {
        velocity.x *= -1;
    }


    /**
     * Reflects the balls y velocity
     */
    public void reflectY() {
        // this.j *= -1;
        velocity.y *= -1;
    }


    /**
     * Sets the scale the ball will be drawn at
     * @param size, the pixel size
     */
    public void setSize(float size) {
        this.drawWidth = size;
        this.drawHeight = size;
    }


    /**
     * Draws the ball on the grid
     * @param app, App object
     */
    public void draw(App app) {

        if (!stop)
            move();
        
        if (colour.equals("grey")) {
            PImage greyBall = app.getSprite("ball0");
            app.image(greyBall, x*App.CELLSIZE, y*App.CELLSIZE + App.TOPBAR, drawWidth, drawHeight);
        }

        if (colour.equals("orange")) {
            PImage orangeBall = app.getSprite("ball1");
            app.image(orangeBall, x*App.CELLSIZE, y*App.CELLSIZE + App.TOPBAR, drawWidth, drawHeight);
        }

        if (colour.equals("blue")) {
            PImage blueBall = app.getSprite("ball2");
            app.image(blueBall, x*App.CELLSIZE, y*App.CELLSIZE + App.TOPBAR, drawWidth, drawHeight);
        }

        if (colour.equals("green")) {
            PImage greenBall = app.getSprite("ball3");
            app.image(greenBall, x*App.CELLSIZE, y*App.CELLSIZE + App.TOPBAR, drawWidth, drawHeight);
        }

        if (colour.equals("yellow")) {
            PImage yellowBall = app.getSprite("ball4");
            app.image(yellowBall, x*App.CELLSIZE, y*App.CELLSIZE + App.TOPBAR, drawWidth, drawHeight);
        }


    }


    /**
     * Draws the ball onto the spawner slot
     * @param app, App object
     */
    public void drawOnSpawner(App app) {
        if (colour.equals("grey")) {
            PImage greyBall = app.getSprite("ball0");
            app.image(greyBall, spawnerCoordX, spawnerCoordY);
        }

        if (colour.equals("orange")) {
            PImage orangeBall = app.getSprite("ball1");
            app.image(orangeBall, spawnerCoordX, spawnerCoordY);
        }

        if (colour.equals("blue")) {
            PImage blueBall = app.getSprite("ball2");
            //System.out.println(x + " " + y);
            app.image(blueBall, spawnerCoordX, spawnerCoordY);
        }

        if (colour.equals("green")) {
            PImage greenBall = app.getSprite("ball3");
            app.image(greenBall, spawnerCoordX, spawnerCoordY);
        }

        if (colour.equals("yellow")) {
            PImage yellowBall = app.getSprite("ball4");
            app.image(yellowBall, spawnerCoordX, spawnerCoordY);
        }
    }


}
