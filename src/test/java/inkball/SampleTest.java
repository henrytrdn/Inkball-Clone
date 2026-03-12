package inkball;

import processing.core.PApplet;
import org.junit.jupiter.api.Test;

import com.jogamp.newt.event.KeyEvent;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;

public class SampleTest {

    App app;

    @BeforeEach
    public void setup() {
        app = new App();
        app.loop();
        PApplet.runSketch(new String[] {"App"}, app);
    }


    @Test
    public void testFrameRate() {
        /*App app = new App();
        app.loop();
        PApplet.runSketch(new String[] { "App" }, app);
        app.setup();
        app.delay(1000);*/ // delay is to give time to initialise stuff before drawing begins

        app.setup();
        assertTrue(
            App.FPS - 2 <= app.frameRate && 
            App.FPS + 2 >= app.frameRate);

    }

    


}

// gradle run						Run the program
// gradle test						Run the testcases

// Please ensure you leave comments in your testcases explaining what the testcase is testing.
// Your mark will be based off the average of branches and instructions code coverage.
// To run the testcases and generate the jacoco code coverage report: 
// gradle test jacocoTestReport
