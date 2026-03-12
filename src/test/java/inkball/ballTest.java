package inkball;

import processing.core.PApplet;
import org.junit.jupiter.api.Test;

import com.jogamp.newt.event.KeyEvent;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;

public class ballTest {

    App app;
    Ball ball;

    @BeforeEach
    public void setup() {
        app = new App();
        app.loop();
        PApplet.runSketch(new String[] {"App"}, app);
        ball = new Ball(0, 0, "green");
        ball.setVelocity(2, 2);
    }


    @Test
    public void testColour() {
        /*App app = new App();
        app.loop();
        PApplet.runSketch(new String[] { "App" }, app);
        app.setup();
        app.delay(1000);*/ // delay is to give time to initialise stuff before drawing begins

        assertEquals("green", ball.getColour());

    }

    @Test
    public void testXVelocity() {
        assertEquals(2, ball.xVelocity());
    }
    
    @Test
    public void testXYelocity() {
        assertEquals(2, ball.yVelocity());
    }




}

// gradle run						Run the program
// gradle test						Run the testcases

// Please ensure you leave comments in your testcases explaining what the testcase is testing.
// Your mark will be based off the average of branches and instructions code coverage.
// To run the testcases and generate the jacoco code coverage report: 
// gradle test jacocoTestReport
