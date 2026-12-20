# Java Tic-Tac-Toe

A console-based Tic-Tac-Toe game built with Core Java. This repository documents my learning progression from a pre-inheritance implementation to an improved implementation using abstraction, inheritance, method overriding, and runtime polymorphism.

## Project Overview

The game lets a human player compete against a computer opponent that selects a random available cell. It uses a 3 × 3 board and checks for wins across rows, columns, and diagonals, as well as draw situations.

## Project Versions

### Learning files (original versions)

The `learning/` folder contains the two original Java files from my learning process:

- `learning/LaunchGame01.java` — the initial pre-inheritance attempt.
- `learning/LaunchGame_after_Inhertance.java` — the inheritance-based version as originally written.

These files are preserved unchanged as learning snapshots. They are separate from the polished, runnable implementation in `src/`.

### Final implementation

Location: `src/main/java/com/prince/tictactoe/LaunchGame.java`

The final implementation is the cleaned-up version intended to run. It introduces an abstract `Player` parent class. `HumanPlayer` and `AIPlayer` extend it and implement `makeMove()`. The game loop uses a `Player` reference to manage either player, demonstrating polymorphism.

## Features

- Human vs. computer gameplay
- 3 × 3 game board
- Random computer moves
- Input and move validation
- Row, column, and diagonal win detection
- Draw detection
- Console-based interface

## Java Concepts

- Classes and objects
- Constructors
- Methods
- Two-dimensional arrays
- Loops and conditional statements
- Abstraction
- Inheritance
- Method overriding
- Runtime polymorphism
- `Scanner` and `Random`

## Requirements

- JDK 8 or later
- Eclipse IDE, IntelliJ IDEA, or another Java IDE (optional)

## Run the final version

### Using the command line

From the repository root, compile and run:

```bash
javac -d out src/main/java/com/prince/tictactoe/LaunchGame.java
java -cp out com.prince.tictactoe.LaunchGame
```

### Using Eclipse

1. Import the repository as an existing Java project.
2. Ensure the source folder is configured as a Java source folder.
3. Open `LaunchGame.java`.
4. Select **Run As → Java Application**.

## How to play

- Enter a row and column from `1` to `3`, separated by a space.
- The human player uses `X`.
- The computer uses `O`.
- The first player to complete a row, column, or diagonal wins.
- If all cells are filled without a winner, the game is a draw.

## Future Improvements

- Add a two-human-player mode.
- Replace random AI moves with a Minimax-based opponent.
- Add replay support.
- Add automated tests with JUnit.
- Separate the game and player classes into individual source files.

## Author

**Prince Kumar**

This project was created as part of my Core Java and Object-Oriented Programming learning journey.
