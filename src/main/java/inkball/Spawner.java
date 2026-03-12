package inkball;

import processing.core.PImage;

public class Spawner extends BoardObject {
    
    public Spawner(int x, int y) {
        super(x, y);
    }

    /**
     * Draws the Spawner object on the board
     * @param app, App object
     */
    public void draw(App app) {
        PImage spawner = app.getSprite("entrypoint");

        app.image(spawner, x*App.CELLSIZE, y*App.CELLSIZE + App.TOPBAR);
    }
}
