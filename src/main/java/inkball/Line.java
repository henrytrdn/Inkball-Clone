package inkball;

import processing.core.PVector;
import java.util.*;


public class Line {
    ArrayList<PVector> vectors;

    public Line() {
        vectors = new ArrayList<>();
    }


    /**
     * Adds a point to the vectors ArrayList
     * @param x, x coordinate
     * @param y, y coordinate
     */
    public void addPoint(float x, float y) {
        PVector vector = new PVector(x, y);
        vectors.add(vector);
    }


    /**
     * Returns the vectors ArrayList
     * @return vectors
     */
    public ArrayList<PVector> getVectors() {
        return vectors;
    }


    /**
     * Distance formula between two points
     * @param A, Point A
     * @param B, Point B
     * @return distance 
     */
    public double distance(PVector A, PVector B) {
        double Ax = A.x;
        double Ay = A.y;

        double Bx = B.x;
        double By = B.y;

        double distance = Math.sqrt(Math.pow(Bx-Ax, 2) + Math.pow(By-Ay, 2));

        return distance;
    }  


    /**
     * Changes the trajectory of the collided ball 
     * @param P1, Point P1
     * @param P2, Point P2
     * @param ballVelocity, Ball's velocity vector
     * @param nextFrameVector, Next frame vector point of the ball
     * @return final velocity
     */
    public PVector changeTrajectory(PVector P1, PVector P2, PVector ballVelocity, PVector nextFrameVector) {
        float x2 = P2.x;
        float x1 = P1.x;
        float y2 = P2.y;
        float y1 = P1.y;
        
        float dx = x2-x1;
        float dy = y2-y1;

        PVector N1 = new PVector(-dy, dx); 
        PVector N2 = new PVector(dy, -dx);

        // Normalising Normal vectors N1 N2
        PVector unitN1 = N1.normalize();
        PVector unitN2 = N2.normalize();

        // Find the normal vector closest to the ball

        PVector midpoint = midpoint(P1, P2);

        PVector midpointN1 = midpoint.copy().add(N1);
        PVector midpointN2 = midpoint.copy().add(N2);

        PVector normalVector;
        if (PVector.dist(midpointN1, nextFrameVector) < PVector.dist(midpointN2, nextFrameVector)) {
            normalVector = unitN1;
        }
        else {
            normalVector = unitN2;
        }

        // Calculating new trajectory

        float dotProduct = 2 * PVector.dot(ballVelocity, normalVector);
        PVector finalVelocity = ballVelocity.copy().sub(normalVector.copy().mult(dotProduct));

        return finalVelocity;

    }



    /**
     * Calculates the midpoint between two points
     * @param P1, Point P1
     * @param P2, Point P2
     * @return midpoint
     */
    public PVector midpoint(PVector P1, PVector P2) {

        PVector midpoint = new PVector((P1.x + P2.x)/2, (P1.y + P2.y)/2);

        return midpoint;

    }

    
    /**
     * Checks if a ball collides with the line
     * @param P1, Point P1
     * @param P2, Point P2
     */
    public void checkCollision(PVector P1, PVector P2) {
        ArrayList<Ball> balls = App.tileBalls;

        for (Ball curBall: balls) {
            float[] nextFrame = curBall.getNextFrameCoords();

            PVector nextFrameVector = new PVector(nextFrame[0], nextFrame[1]);
            // System.out.println(curBall.x*App.CELLSIZE + " " + curBall.y*App.CELLSIZE + " " + curBall.velocity + " " + nextFrameVector);

            if (distance(P1, nextFrameVector) + distance(P2, nextFrameVector) < distance(P1, P2) + Ball.RADIUS) { // Collision detected
                
                PVector finalVelocity = changeTrajectory(P1, P2, curBall.velocity, nextFrameVector);
                curBall.setVelocity(finalVelocity.x, finalVelocity.y);
                
                App.linesToBeRemoved.add(this);

                break;

            }

        }

    }


    /**
     * Draws the line object
     * @param app, App object
     */
    public void draw(App app) {
        app.stroke(0);
        app.strokeWeight(10);

        for (int i = 0; i < vectors.size()-1; i++) {
            PVector P1 = vectors.get(i);
            PVector P2 = vectors.get(i+1);
            
            checkCollision(P1, P2);
            
            app.line(P1.x, P1.y+App.TOPBAR, P2.x, P2.y+App.TOPBAR);

        }


    }


}
