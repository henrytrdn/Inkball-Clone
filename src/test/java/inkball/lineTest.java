package inkball;

import processing.core.PApplet;
import processing.core.PVector;

import org.junit.jupiter.api.Test;

import com.jogamp.newt.event.KeyEvent;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;

public class lineTest {

    App app;
    Line line;

    @BeforeEach
    public void setup() {
        app = new App();
        app.loop();
        PApplet.runSketch(new String[] {"App"}, app);
    
        line = new Line();
        
    }


    @Test
    public void testGetVectors() {
        /*App app = new App();
        app.loop();
        PApplet.runSketch(new String[] { "App" }, app);
        app.setup();
        app.delay(1000);*/ // delay is to give time to initialise stuff before drawing begins

        assertEquals(new ArrayList<PVector>(), line.getVectors());

    }

    @Test
    public void testDistance() {
        double actualDist = line.distance(new PVector(1,1), new PVector(2,2));

        assertEquals(Math.sqrt(2), actualDist);
    }




}

// gradle run						Run the program
// gradle test						Run the testcases

// Please ensure you leave comments in your testcases explaining what the testcase is testing.
// Your mark will be based off the average of branches and instructions code coverage.
// To run the testcases and generate the jacoco code coverage report: 
// gradle test jacocoTestReport
