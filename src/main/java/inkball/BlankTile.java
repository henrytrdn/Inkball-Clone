package inkball;

import processing.core.PImage;

public class BlankTile extends BoardObject {

    private boolean greyBallSpawn;
    private boolean orangeBallSpawn;
    private boolean blueBallSpawn;
    private boolean greenBallSpawn;
    private boolean yellowBallSpawn;

    public BlankTile(int x, int y) {
        super(x, y);
        greyBallSpawn = false;
        blueBallSpawn = false;
        orangeBallSpawn = false;
        greenBallSpawn = false;
        yellowBallSpawn = false;
    }

    /**
     * Draws the blank tile object
     * @param app, App object
     */
    public void draw(App app) {
        PImage blankTile = app.getSprite("tile");

        app.image(blankTile, x*App.CELLSIZE, y*App.CELLSIZE + App.TOPBAR);
    }


    /**
     * Returns whether a grey ball will spawn on this tile
     * @return greyBallSpawn
     */
    public boolean getgreyBallSpawn() {
        return this.greyBallSpawn;
    }

    /**
     * Sets greyBallSpawn to true
     */
    public void setgreyBallSpawn() {
        this.greyBallSpawn = true;
    }


    /**
     * Returns whether an orange ball will spawn on this tile
     * @return orangeBallSpawn
     */
    public boolean getorangeBallSpawn() {
        return this.orangeBallSpawn;
    }


    /**
     * Sets orangeBallSpawn to true
     */
    public void setorangeBallSpawn() {
        this.orangeBallSpawn = true;
    }


    /**
     * Returns whether a blue ball will spawn on this tile
     * @return blueBallSpawn
     */
    public boolean getblueBallSpawn() {
        return this.blueBallSpawn;
    }


    /**
     * Sets blueBallSpawn to true
     */
    public void setblueBallSpawn() {
        this.blueBallSpawn = true;
    }


    /**
     * Returns whether a green ball will spawn on this tile
     * @return greenBallSpawn
     */
    public boolean getgreenBallSpawn() {
        return this.greenBallSpawn;
    }


    /**
     * Sets greenBallSpawn to true
     */
    public void setgreenBallSpawn() {
        this.greenBallSpawn = true;
    }

    /**
     * Returns whether a yellow ball will spawn on this tile
     * @return yellowBallSpawn
     */
    public boolean getyellowBallSpawn() {
        return this.yellowBallSpawn;
    }

    /**
     * Sets yellowBallSpawn to true
     */
    public void setyellowBallSpawn() {
        this.yellowBallSpawn = true;
    }

    
}
