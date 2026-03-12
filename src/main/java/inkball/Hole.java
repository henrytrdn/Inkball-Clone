package inkball;

import processing.core.PImage;
import processing.core.PVector;

import java.util.*;

public class Hole extends BoardObject {
    
    private String colour;
    public static int WIDTH = 64;
    public static int HEIGHT = 64;

    public Hole(int x, int y, String colour) {
        super(x, y);
        this.colour = colour;
    }

    /**
     * Returns the colour of the hole
     * @return colour
     */
    public String getColour() {
        return this.colour;
    }


    /**
     * Checks if a ball object is above this hole
     */
    public void checkBall() {
        ArrayList<Ball> balls = App.tileBalls;

        for (Ball curBall: balls) {

            PVector centrePoint = new PVector(curBall.getX()*App.CELLSIZE + Ball.RADIUS, curBall.getY()*App.CELLSIZE + Ball.RADIUS);
            PVector centreHole = new PVector(x*App.CELLSIZE + (WIDTH/2), y*App.CELLSIZE + (HEIGHT/2));
            float distanceToHole = PVector.dist(centrePoint, centreHole);

            if (distanceToHole <= 32) { // Ball is now attracted
                PVector distanceVector = PVector.sub(centreHole, centrePoint);
                PVector forceVector = distanceVector.copy().mult(0.005f);
                
                curBall.accelerate(forceVector);

                float resizedImage = App.map(distanceToHole, 0, 32, 0, 24);

                curBall.setSize(resizedImage);

                if (distanceToHole >= 0 && distanceToHole <= 10) { // Ball is considered captured
                    
                    if (curBall.getColour().equals(colour) || curBall.getColour().equals("grey") || colour.equals("grey")) {
                        App.ballsToBeRemoved.add(curBall);

                       
                        int newScore = (int) (((int) App.score_increase_from_hole_capture.get(curBall.getColour())) * App.score_increase_from_hole_capture_modifier);
                        App.score += newScore;
                    }
                    else {
                        App.ballsToBeRemoved.add(curBall);
                        
                        // Assigning coordinates to the spawn on the spawner
                        int size = App.spawnerBalls.size();
                        int spawnerCoordX = 20 + (30*size);
                        int spawnerCoordY = 20;

                        App.ballSpawned = false;
                        curBall.setSpawnerCoordX(spawnerCoordX);
                        curBall.setSpawnerCoordY(spawnerCoordY);

                        // Assigning a random spawner to spawn from
                        int[] randomCoord = App.getRandomSpawnerCoord();
                        int x = randomCoord[0];
                        int y = randomCoord[1];

                        curBall.setCoord(x, y);

                        // Reseting the ball size
                        curBall.setSize(24);

                        App.spawnerBalls.add(curBall);

                        int newScore = (int) (((int) App.score_decrease_from_wrong_hole.get(curBall.getColour())) * App.score_decrease_from_wrong_hole_modifier);
                        App.score -= newScore;

                    }


                }


            }

        }


    }



    /**
     * Draws the hole object onto the grid
     * @param app, App object
     */
    public void draw(App app) {
        
        if (colour.equals("grey")) {
            PImage whiteHole = app.getSprite("hole0");
            app.image(whiteHole, x*App.CELLSIZE, y*App.CELLSIZE + App.TOPBAR);
        }

        if (colour.equals("orange")) {
            PImage orangeHole = app.getSprite("hole1");
            app.image(orangeHole, x*App.CELLSIZE, y*App.CELLSIZE + App.TOPBAR);
        }

        if (colour.equals("blue")) {
            PImage blueHole = app.getSprite("hole2");
            app.image(blueHole, x*App.CELLSIZE, y*App.CELLSIZE + App.TOPBAR);
        }

        if (colour.equals("green")) {
            PImage greenHole = app.getSprite("hole3");
            app.image(greenHole, x*App.CELLSIZE, y*App.CELLSIZE + App.TOPBAR);
        }

        if (colour.equals("yellow")) {
            PImage yellowHole = app.getSprite("hole4");
            app.image(yellowHole, x*App.CELLSIZE, y*App.CELLSIZE + App.TOPBAR);
        }

        checkBall();


    }

}
