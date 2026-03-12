package inkball;

public class BoardObject {
    
    protected float x;
    protected float y;

    public BoardObject (float x, float y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Returns the x coordinate of the boardobject
     * @return x
     */
    public float getX() {
        return this.x;
    }


    /**
     * Returns the y coordinate of the boardobject
     * @return y
     */
    public float getY() {
        return this.y;
    }
}
