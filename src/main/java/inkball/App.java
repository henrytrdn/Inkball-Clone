package inkball;

import processing.core.PApplet;
import processing.core.PImage;
import processing.core.PVector;
import processing.data.JSONArray;
import processing.data.JSONObject;
import processing.event.KeyEvent;
import processing.event.MouseEvent;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

import java.io.*;
import java.util.*;

public class App extends PApplet {

    public static final int CELLSIZE = 32; 
    public static final int CELLHEIGHT = 32;

    public static final int CELLAVG = 32;
    public static final int TOPBAR = 64;
    public static int WIDTH = 576;                          //CELLSIZE*BOARD_WIDTH;
    public static int HEIGHT = 640;                         //BOARD_HEIGHT*CELLSIZE+TOPBAR;
    public static final int BOARD_WIDTH = WIDTH/CELLSIZE;
    public static final int BOARD_HEIGHT = 20;

    public static final int INITIAL_PARACHUTES = 1;

    public static final int FPS = 30;
    public int frame = 0;

    public String configPath;

    /**
     * Determines if the game just started
     */
    public boolean start = true;

    /**
     * Determines when a ball from the spawner slot spawns into the game
     */
    public static boolean ballSpawned = false;

    public static Random random = new Random();

    public String layout;
    public int time;
    public float spawn_interval;
    public float SPAWN_INTERVAL;
    public static float score_increase_from_hole_capture_modifier;
    public static float score_decrease_from_wrong_hole_modifier;

    /**
     * Holds all ball objects in the spawner slot
     */
    public static ArrayList<Ball> spawnerBalls = new ArrayList<>(); 
    
    /**
     * Holds all ball objects that exist on the grid
     */
    public static ArrayList<Ball> tileBalls = new ArrayList<>(); 
    
    /**
     * Holds all ball objects that are ready to be removed from the tileBalls ArrayList
     */
    public static ArrayList<Ball> ballsToBeRemoved = new ArrayList<>(); 

    /**
     * Stores the coordinates of all the spawners on the grid
     */
    public static ArrayList<int[]> spawnerCoordinates = new ArrayList<>(); 

    Line curLine;
    public static ArrayList<Line> drawnLines;
    public static ArrayList<Line> linesToBeRemoved;

    public static int score = 0;
    public static JSONObject score_increase_from_hole_capture;
    public static JSONObject score_decrease_from_wrong_hole;

    public int timerFrame = 0;

    public static boolean gameLost = false;
    public static boolean gameWon = false;
    public static boolean levelWon = false;

    public int levelsCompleted = 0;
    public int numLevels;
    public boolean animationComplete = false;
    public boolean stopAnimation = false;
    
    public boolean addingToRow = false;
    public boolean subtractingToRow = false;
    public boolean addingToColumn = true;
    public boolean subtractingToColumn = false;

    public int rowTopleft = 0;
    public int columnTopleft = 0;


	

    public App() {
        this.configPath = "config.json";
    }


    /**
     * Initialise the setting of the window size.
     */
	@Override
    public void settings() {
        size(WIDTH, HEIGHT);

    }
    



    public static BoardObject[][] board;
    public char[][] layoutArray;
    public HashMap<String, PImage> sprites = new HashMap<>();

    /**
     * Returns the PImage of a sprite given the name of the sprite
     * @param s, String name of the sprite
     * @return result
     */
    public PImage getSprite(String s) {
        PImage result = sprites.get(s);

        if (result == null) {
            result = loadImage(this.getClass().getResource(s+".png").getPath().toLowerCase(Locale.ROOT).replace("%20", " "));
            sprites.put(s, result);
        }

        return result;

    }





    /**
     * Reads the level text files and converts the grid layout of the level
     * into an array of characters
     * @param layout, String path to the layout file
     * @return layoutArray
     */
    public char[][] layoutArray(String layout) {
        char[][] layoutArray = new char[(HEIGHT-TOPBAR)/CELLSIZE][WIDTH/CELLSIZE];
        
        try {
            File layoutFile = new File(layout);
            Scanner reader = new Scanner(layoutFile);

            for (int i = 0; i < 18; i++) {
                String line = reader.nextLine();

                for (int j = 0; j < 18; j++) {
                    char character = line.charAt(j);
                    layoutArray[i][j] = character;

                }
            }
            reader.close();
        }

        catch (FileNotFoundException e) {
            System.out.println("Error occured");
            e.printStackTrace();
        }

        return layoutArray;
    }





    /**
     * Load all resources such as images. Initialise the elements such as the player and map elements.
     */
	@Override
    public void setup() {
        frameRate(FPS);
		curLine = null;
        drawnLines = new ArrayList<>();
        linesToBeRemoved = new ArrayList<>();
        
        //See PApplet javadoc:
		//loadJSONObject(configPath)
		// the image is loaded from relative path: "src/main/resources/inkball/..."
		/*try {
            result = loadImage(URLDecoder.decode(this.getClass().getResource(filename+".png").getPath(), StandardCharsets.UTF_8.name()));
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }*/  
        
        // Reading Config File 
        JSONObject config = loadJSONObject(configPath);
        JSONArray levelsArray = config.getJSONArray("levels");
        this.numLevels = levelsArray.size();
        
        JSONObject level = levelsArray.getJSONObject(levelsCompleted); 
        this.score_increase_from_hole_capture = config.getJSONObject("score_increase_from_hole_capture");
        this.score_decrease_from_wrong_hole = config.getJSONObject("score_decrease_from_wrong_hole");


        // Setting the information
        this.layout = level.getString("layout");
        this.time = level.getInt("time");
        this.spawn_interval = level.getInt("spawn_interval");
        this.SPAWN_INTERVAL = spawn_interval;
        this.score_increase_from_hole_capture_modifier = level.getFloat("score_decrease_from_wrong_hole_modifier");
        this.score_decrease_from_wrong_hole_modifier = level.getFloat("score_decrease_from_wrong_hole_modifier");

        JSONArray balls = level.getJSONArray("balls");
    

        // Adding PImages into sprites
        String[] sprites = {
            "entrypoint",
            "inkball_spritesheet",
            "tile",
            "accelerationdown",
            "accelerationleft",
            "accelerationright",
            "accelerationup"
        };

        for (int i = 0; i < sprites.length; i++) {
            getSprite(sprites[i]);
        }

        for (int i = 0; i < 5; i++) {
            getSprite("ball" + i);
            getSprite("hole" + i);
            getSprite("wall" + i);
        }

        this.board = new BoardObject[(HEIGHT-TOPBAR)/CELLSIZE][WIDTH/CELLSIZE];
        this.layoutArray = layoutArray(this.layout);
        boolean flag = false;

        for (int i = 0; i < this.board.length; i++) {
            for (int j = 0; j < this.board[i].length; j++) {                

                if (layoutArray[i][j] == 'h' || flag) {
                    if (flag) 
                        flag = false;

                    continue;
                }

                if (layoutArray[i][j] == 'U') {
                    this.board[i][j] = new AccelerationTile(j, i, "up");
                }

                if (layoutArray[i][j] == 'D') {
                    this.board[i][j] = new AccelerationTile(j, i, "down");
                }

                if (layoutArray[i][j] == 'L') {
                    this.board[i][j] = new AccelerationTile(j, i, "left");
                }

                if (layoutArray[i][j] == 'R') {
                    this.board[i][j] = new AccelerationTile(j, i, "right");
                }



                if (layoutArray[i][j] == 'X') {
                    this.board[i][j] = new Wall(j, i, "grey");
                }

                if (layoutArray[i][j] == '1') { // Orange Wall
                    this.board[i][j] = new Wall(j, i, "orange");
                }

                if (layoutArray[i][j] == '2') { // Blue Wall
                    this.board[i][j] = new Wall(j, i, "blue");
                }

                if (layoutArray[i][j] == '3') { // Green Wall
                    this.board[i][j] = new Wall(j, i, "green");
                }
                
                if (layoutArray[i][j] == '4') { // Yellow Wall
                    this.board[i][j] = new Wall(j, i, "yellow");
                }

                if (layoutArray[i][j] == 'S') { // Spawner/Entrypoint
                    this.board[i][j] = new Spawner(j, i);
                    int[] coord = {j, i};
                    this.spawnerCoordinates.add(coord);
                }

                if (layoutArray[i][j] == 'H') { 
                    if (layoutArray[i][j+1] == '0') { // White Hole
                        this.board[i][j] = new Hole(j, i, "grey");
                        settingHole(i, j);

                    }

                    if (layoutArray[i][j+1] == '1') { // Orange Hole
                        this.board[i][j] = new Hole(j, i, "orange");
                        settingHole(i, j);

                    }
                    if (layoutArray[i][j+1] == '2') { // Blue Hole
                        this.board[i][j] = new Hole(j, i, "blue");
                        settingHole(i, j);

                    }
                    if (layoutArray[i][j+1] == '3') { // Green Hole
                        this.board[i][j] = new Hole(j, i, "green");
                        settingHole(i, j);

                    }
                    if (layoutArray[i][j+1] == '4') { // Yellow Hole
                        this.board[i][j] = new Hole(j, i, "yellow");
                        settingHole(i, j);

                    }

                }

                if (layoutArray[i][j] == 'B') {
                    this.board[i][j] = new BlankTile(j, i);
                    this.board[i][j+1] = new BlankTile(j+1, i);
                    flag = true;

                    if (layoutArray[i][j+1] == '0') { // Grey Ball
                        ((BlankTile) this.board[i][j]).setgreyBallSpawn();
                    }
                    if (layoutArray[i][j+1] == '1') { // Orange Ball
                        ((BlankTile) this.board[i][j]).setorangeBallSpawn();
                    }
                    if (layoutArray[i][j+1] == '2') { // Blue Ball
                        ((BlankTile) this.board[i][j]).setblueBallSpawn();
                    }
                    if (layoutArray[i][j+1] == '3') { // Green Ball
                        ((BlankTile) this.board[i][j]).setgreenBallSpawn();
                    }
                    if (layoutArray[i][j+1] == '4') { // Yellow Ball
                        ((BlankTile) this.board[i][j]).setyellowBallSpawn();
                    }
                }

                if (layoutArray[i][j] == ' ') {
                    this.board[i][j] = new BlankTile(j, i);
                }

            }
        }

        // Initialising ArrayList of balls spawned from the Spawner
        for (int i = 0; i < balls.size(); i++) {
            String colour = balls.getString(i);
            int[] randomSpawnerCoord = getRandomSpawnerCoord();

            int x = randomSpawnerCoord[0];
            int y = randomSpawnerCoord[1];

            Ball ballObj = new Ball(x, y, colour);
            
            this.spawnerBalls.add(ballObj);
        }

        createBallArray(); // Initialising Balls Array
        setBallVelocity(); // Intialises Ball velocity

        int xCoord = 20;
        for (int i = 0; i < spawnerBalls.size(); i++) {
            spawnerBalls.get(i).setSpawnerCoordX(xCoord);
            spawnerBalls.get(i).setSpawnerCoordY(20);
            //spawnerBalls.get(i).drawOnSpawner(this); 

            xCoord += 30;
        }

    }


    /**
     * Fills up the three adjacent spots to the hole with a redundant object
     * @param i, x coordinate of the hole 
     * @param j, y coordinate of the hole
     */
    public void settingHole(int i, int j) {

        this.board[i][j+1] = null;
        this.board[i+1][j] = null;
        this.board[i+1][j+1] = null;

        layoutArray[i][j+1] = 'h';
        layoutArray[i+1][j] = 'h';
        layoutArray[i+1][j] = 'h';
        layoutArray[i+1][j+1] = 'h';

    }




    /**
     * From the coordinates available in the spawnerCoordinates ArrayList,
     * the function returns a random coordinate
     * @return randomCoordinate
     */
    public static int[] getRandomSpawnerCoord() {

        int randomIndex = random.nextInt(spawnerCoordinates.size());
        return spawnerCoordinates.get(randomIndex);
    }




    /**
     * Checks the board for any balls that are spawning when the game starts
     * and adds the ball to the board
     */
    public void createBallArray() {
        
        for (int i = 0; i < this.board.length; i++) {
            for (int j = 0; j < this.board[i].length; j++) {
                
                if (this.board[i][j] instanceof BlankTile) {

                    if (((BlankTile) this.board[i][j]).getgreyBallSpawn()) {
                        Ball greyBall = new Ball(j, i, "grey");
                        tileBalls.add(greyBall);
                    }
            
                    else if (((BlankTile) this.board[i][j]).getorangeBallSpawn()) {
                        Ball orangeBall = new Ball(j, i, "orange");
                        tileBalls.add(orangeBall);
                    }
            
                    else if (((BlankTile) this.board[i][j]).getblueBallSpawn()) {
                        Ball blueBall = new Ball(j, i, "blue");
                        tileBalls.add(blueBall);
                    }
            
                    else if (((BlankTile) this.board[i][j]).getgreenBallSpawn()) {
                        Ball greenBall = new Ball(j, i, "green");
                        tileBalls.add(greenBall);
                    }
            
                    else if (((BlankTile) this.board[i][j]).getyellowBallSpawn()) {
                        Ball yellowBall = new Ball(j, i, "yellow");
                        tileBalls.add(yellowBall);
                    }
                }

            }

        }

    }



    /**
     * Allocating random velocity components of x and y to all the balls
     * on the board
     */
    public void setBallVelocity() {
        for (int i = 0; i < tileBalls.size(); i++) {
            int x = random.nextBoolean() ? 2 : -2;
            int y = random.nextBoolean() ? 2 : -2;

            tileBalls.get(i).setVelocity(x, y);
        }
    }


    /**
     * Receive key pressed signal from the keyboard.
     */
    boolean ctrlPressed = false;
    boolean paused = false;
	@Override
    public void keyPressed(KeyEvent event){
        
        if (event.getKeyCode() == 17) { // Ctrl
            ctrlPressed = true;
        }

        else if (event.getKey() == 'r') {
            
            if (gameWon) {
                levelsCompleted = 0;
                score = 0;
                gameWon = false;
                setup();
            }
            
            else {
                gameLost = false;
                score = 0;
                tileBalls.clear();
                spawnerBalls.clear();
                ballSpawned = false;
                setup();
            }

        }
        
        else if (event.getKeyCode() == 32) { // Space
            paused = !paused;

        }

    }




    /**
     * Receive key released signal from the keyboard.
     */
	@Override
    public void keyReleased(KeyEvent event){
        
        if (event.getKeyCode() == 17) {
            ctrlPressed = false;
        }

    }



    /**
     * Receive mouse pressed signal from the mouse.
     */
    @Override
    public void mousePressed(MouseEvent e) {
        // create a new player-drawn line object
        
        if (e.getButton() == LEFT && ctrlPressed) {
            PVector clickPoint = new PVector(mouseX, mouseY-TOPBAR);

            for (Line line: drawnLines) {

                ArrayList<PVector> vectors = line.getVectors();

                for (PVector vector: vectors) {
                    if (PVector.dist(vector, clickPoint) < 10) {
                        linesToBeRemoved.add(line);
                    }

                }

            }
        }

        else if (e.getButton() == LEFT) {
            curLine = new Line();
            curLine.addPoint(mouseX, mouseY-TOPBAR); 
        }

        else if (e.getButton() == RIGHT) {
            PVector clickPoint = new PVector(mouseX, mouseY-TOPBAR);

            for (Line line: drawnLines) {

                ArrayList<PVector> vectors = line.getVectors();

                for (PVector vector: vectors) {
                    if (PVector.dist(vector, clickPoint) < 10) {
                        linesToBeRemoved.add(line);
                    }

                }

            }

        }

    }
	


    /**
     * Receives mouse dragged signal from the mouse.
     */
	@Override
    public void mouseDragged(MouseEvent e) {
        // add line segments to player-drawn line object if left mouse button is held
		
        if (!gameLost && !gameWon) {
            if (curLine != null) {
                curLine.addPoint(mouseX, mouseY-TOPBAR);
            }
        }

		// remove player-drawn line object if right mouse button is held 
		// and mouse position collides with the line
    }



    /**
     * Receives mouse released signal from the mouse.
     */
    @Override
    public void mouseReleased(MouseEvent e) {
		
        if (e.getButton() == LEFT && curLine != null) {
            drawnLines.add(curLine);
            curLine = null;
        }

    }




    /**
     * Draw all elements in the game by current frame.
     */
	@Override
    public void draw() {
        background(200,200,200);

        //----------------------------------
        //display Board for current level:
        //----------------------------------
        //TODO

        for (int i = 0; i < this.board.length; i++) {
            for (int j = 0; j < this.board[i].length; j++) {
                
                if (this.board[i][j] == null) {
                    continue;
                }

                // Drawing Walls

                if (this.board[i][j] instanceof Wall) {
                    ((Wall) this.board[i][j]).draw(this);
                }

                // Drawing Miscellaneous Objects

                if (this.board[i][j] instanceof BlankTile) {                    
                    ((BlankTile) this.board[i][j]).draw(this);
                }

                if (this.board[i][j] instanceof Spawner) {
                    ((Spawner) this.board[i][j]).draw(this);
                }

                if (this.board[i][j] instanceof AccelerationTile) {
                    ((AccelerationTile) this.board[i][j]).draw(this);
                }

                // Drawing Holes

                if (this.board[i][j] instanceof Hole) {
                    ((Hole) this.board[i][j]).draw(this);
                }

            }
        }

        // Spawn the first ball at the start
        if (start) {
            start = false;
            
            Ball ball = spawnerBalls.get(0);
            spawnerBalls.remove(ball);

            int x = random.nextBoolean() ? 2 : -2;
            int y = random.nextBoolean() ? 2 : -2;

            ball.setVelocity(x, y);

            tileBalls.add(ball);

            ballSpawned = true;
        }

        // Drawing the Spawn Interval Timer
        this.textSize(25);
        this.fill(0,0,0);

        if (spawnerBalls.size() > 0 && !gameLost && !paused) {
            if (!(spawn_interval > 0.1)) {
                spawn_interval = 0;
    
            }
            else {
                spawn_interval -= (float) (1.0 / FPS);
            }

            String spawnTimer = nf(spawn_interval, 0, 1);
            this.text(spawnTimer, 200, App.TOPBAR-20);
            
        }



        if (spawn_interval == 0) {

            if (spawnerBalls.size() > 0) {
                Ball ball = spawnerBalls.get(0);
                spawnerBalls.remove(ball);

                int x = random.nextBoolean() ? 2 : -2;
                int y = random.nextBoolean() ? 2 : -2;
    
                ball.setVelocity(x, y);

                tileBalls.add(ball);

                ballSpawned = true;

            }

            spawn_interval = SPAWN_INTERVAL; // Resetting spawn interval 
        }


        // Drawing Balls on the spawner slot
        PImage spawnerBox = createImage(153, 35, RGB);
        image(spawnerBox, 16, 16);

        for (int i = 0; i < Math.min(spawnerBalls.size(),5); i++) {
        
            if (ballSpawned) {
                frame += 1;

                for (int j = 0; j < spawnerBalls.size(); j++) {
                    float currentSpawnerCoordX = spawnerBalls.get(j).getSpawnerCoordX();
                    
                    spawnerBalls.get(j).setSpawnerCoordX(currentSpawnerCoordX - 1);
                }
                
                if (frame % 30 == 0) {
                    ballSpawned = false;
                }

            }
            spawnerBalls.get(i).drawOnSpawner(this);

        }



        // Remove any balls that are caught
        Iterator<Ball> iterator = ballsToBeRemoved.iterator();
        while (iterator.hasNext()) {
            Ball ball = iterator.next();
            tileBalls.remove(ball);  
            iterator.remove();       
        }

        // Spawning Balls from tile/spawner
        for (int i = 0; i < tileBalls.size(); i++) {
            tileBalls.get(i).draw(this);

            if (gameLost) {
                tileBalls.get(i).setStop();
            }
        }


        // Draws previous lines
        for (Line line: drawnLines) {
            line.draw(this);
        }

        // Removes any lines that have collided with a ball
        for (Line line: linesToBeRemoved) {
            drawnLines.remove(line);
        }

        // Draws the current line the mouse is tracing
        if (curLine != null) {
            curLine.draw(this);
        }

        

        //----------------------------------
        //display score & timer
        //----------------------------------
        //

        this.textSize(20);
        this.fill(0,0,0);

        this.text("Score: " + score, 450, App.TOPBAR-32);

        if (!gameLost && !levelWon && !gameWon && !paused) {
            if (timerFrame % 30 == 0) {
                time -= 1;
            }
            timerFrame += 1;
        }

        this.text("Time: " + time, 450, App.TOPBAR-8);

        // Check if the game is paused
        if (paused) {
            for (Ball ball: tileBalls) {
                ball.setStop();
            }

            this.text("*** PAUSED ***", 245, App.TOPBAR-16);
        }
        else {
            for (Ball ball: tileBalls) {
                ball.unsetStop();
            }
        }
        

		//----------------------------------
        //----------------------------------
		//display game end message

        // Game LOST
        if (time == 0 && !gameWon) {
            gameLost = true;

            this.text("=== TIME'S UP ===", 245, App.TOPBAR-16);

        }

        // Game WON
        if (gameWon) {
            this.text("=== ENDED ===", 245, App.TOPBAR-16);
        }

        // Level WON
        if (tileBalls.size() == 0 && spawnerBalls.size() == 0) {
            ballSpawned = false;
            levelWon = true;

            if (!stopAnimation) {
                animation();
            }

            if (levelsCompleted == numLevels-1 && animationComplete) {
                gameWon = true;
                animationComplete = false;
                stopAnimation = true;

            }
            else if (animationComplete) { // Move onto next level
                levelsCompleted += 1;
                score = 0;
                animationComplete = false;
                levelWon = false;
                setup();
            }


        }


    }




    /**
     * Does the animation when a player wins a level
     */
    public void animation() {
        time -= 1;
        score += 1;

        if (!animationComplete) {
            //System.out.println("TOP" + rowTopleft + " " + columnTopleft + " " + addingToColumn + " " + addingToRow);

            int rowBottomRight = 17 - rowTopleft;
            int columnBottomRight = 17 - columnTopleft;

            //System.out.println("BOTTOM" + rowBottomRight + " " + columnBottomRight + " " + addingToColumn + " " + addingToRow);

            Wall wallTop = (Wall) this.board[rowTopleft][columnTopleft];
            Wall wallBottom = (Wall) this.board[rowBottomRight][columnBottomRight];

            Wall previousWallTop = (Wall) this.board[0][0];
            Wall previousWallBottom = (Wall) this.board[17][17];

            if (addingToColumn) {

                if (columnTopleft == 0 && columnBottomRight == 17) {
                    previousWallTop = (Wall) this.board[rowTopleft+1][columnTopleft];
                    previousWallBottom = (Wall) this.board[rowBottomRight-1][columnBottomRight]; 
                }
                else {
                    previousWallTop = (Wall) this.board[rowTopleft][columnTopleft-1];
                    previousWallBottom = (Wall) this.board[rowBottomRight][columnBottomRight+1];
                }
            }
            else if (addingToRow) {

                if (rowTopleft == 0 && rowBottomRight == 17) {
                    previousWallTop = (Wall) this.board[rowTopleft][columnTopleft-1];
                    previousWallBottom = (Wall) this.board[rowBottomRight][columnBottomRight+1];
                }
                else {
                    previousWallTop = (Wall) this.board[rowTopleft-1][columnTopleft];
                    previousWallBottom = (Wall) this.board[rowBottomRight+1][columnBottomRight];
                }
            }
            else if (subtractingToColumn) {

                if (columnTopleft == 17 && columnBottomRight == 0) {
                    previousWallTop = (Wall) this.board[rowTopleft-1][columnTopleft];
                    previousWallBottom = (Wall) this.board[rowBottomRight+1][columnBottomRight]; 
                }
                else {
                    previousWallTop = (Wall) this.board[rowTopleft][columnTopleft+1];
                    previousWallBottom = (Wall) this.board[rowBottomRight][columnBottomRight-1];
                }
            }
            else {

                if (rowTopleft == 17 && rowBottomRight == 0) {
                    previousWallTop = (Wall) this.board[rowTopleft][columnTopleft+1];
                    previousWallBottom = (Wall) this.board[rowBottomRight][columnBottomRight-1];   
                }
                else {
                    previousWallTop = (Wall) this.board[rowTopleft+1][columnTopleft];
                    previousWallBottom = (Wall) this.board[rowBottomRight-1][columnBottomRight];
                }
            }

            wallTop.setColour("yellow");
            previousWallTop.setOriginalColour();

            wallBottom.setColour("yellow");
            previousWallBottom.setOriginalColour();

            if (addingToColumn) {
                columnTopleft += 1;

                if (columnTopleft == 17) {
                    addingToColumn = false;
                    addingToRow = true;
                }
            }
            else if (addingToRow) {
                rowTopleft += 1;

                if (rowTopleft == 17) {
                    addingToRow = false;
                    subtractingToColumn = true;
                }
            }
            else if (subtractingToColumn) {
                columnTopleft -= 1;

                if (columnTopleft == 0) {
                    subtractingToColumn = false;
                    subtractingToRow = true;
                }
            }
            else if (subtractingToRow) {
                rowTopleft -= 1;

                if (rowTopleft == 0) {
                    subtractingToRow = false;
                    addingToColumn = true;
                }
            }


        }

    

        if (time == 0) {
            animationComplete = true;
        }



    }


    public static void main(String[] args) {
        PApplet.main("inkball.App");        
    }

}
