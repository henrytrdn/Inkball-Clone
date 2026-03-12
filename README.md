# Inkball Game

A Java-based puzzle game built with the Processing library where players draw lines to guide colored balls into matching holes while managing a scoring system and progressing through multiple levels.

## Project Overview

Inkball is a tile-based puzzle game featuring:
- **Ball Physics**: Balls spawn at the top and move down the board with realistic gravity and collision detection
- **Line Drawing**: Players draw lines on the board to redirect balls toward their target holes
- **Tile System**: Multiple tile types including walls, blank tiles, acceleration tiles, and holes
- **Multi-Level Gameplay**: Progress through multiple levels with increasing difficulty
- **Scoring System**: Points awarded for correct ball placement, penalties for wrong holes
- **Time Limits**: Complete each level before time runs out

## Project Structure

```
src/main/java/inkball/          # Main game source code
├── App.java                    # Main application class
├── Ball.java                   # Ball physics and behavior
├── Line.java                   # Line drawing mechanics
├── BoardObject.java            # Base class for board elements
├── Hole.java                   # Hole object for ball capture
├── Wall.java                   # Wall collision objects
├── BlankTile.java              # Empty playable tiles
├── AccelerationTile.java       # Speed-boosting tiles
├── Spawner.java                # Ball spawning mechanism
└── ...

src/test/java/inkball/          # Unit tests
config.json                      # Game configuration
level1.txt - level4.txt          # Level definitions
```

## Building the Project

### Requirements
- Java 11 or higher
- Gradle 7.0 or higher

### Build Commands

```bash
# Build the project
./gradlew build

# Run the game
./gradlew run

# Run tests
./gradlew test

# Generate test report
./gradlew test --info
```

## Running the Game

```bash
# Using Gradle
./gradlew run

# Or directly run the built JAR
java -jar build/libs/inkball_scaffold.jar
```

## Game Controls

- **Draw Lines**: Click and drag to draw lines on the board
- **Erase Lines**: Lines disappear after colliding with balls or time passes
- **Navigate Levels**: Progress through levels by capturing all balls in correct holes

## Configuration

Edit `config.json` to customize:
- Game window dimensions
- Ball spawn intervals
- Scoring modifiers
- Level layout paths

## Level Format

Level files (e.g., `level1.txt`) define the board layout using characters:
- `X` - Wall
- `O` - Hole
- `A` - Acceleration tile
- ` ` (space) - Blank tile
- `S` - Spawner

## Testing

Unit tests are included for core game mechanics:
- Ball physics and collisions (`ballTest.java`)
- Line operations (`lineTest.java`)

Run tests with:
```bash
./gradlew test
```

View test reports in `build/reports/tests/test/index.html`

## Features

- ✓ Physics-based ball movement with gravity
- ✓ Collision detection with walls and tiles
- ✓ Line drawing and line-ball collision
- ✓ Multi-level progression system
- ✓ Scoring and win/loss conditions
- ✓ Level win animations
- ✓ Configurable game parameters

## Development

This is a Gradle project using Java and the Processing library for graphics rendering. The game follows an object-oriented design with board objects that handle their own rendering and physics updates.

## Notes

- The board is 18x18 cells with a 64-pixel top bar for UI
- Each cell is 32 pixels
- Game runs at 30 FPS
- Ball velocities are affected by tile types (acceleration, friction, etc.)
