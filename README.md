# Battleship Simulation

A terminal-based Battleship game written in Java with Gradle. The project supports human and computer players, custom ship shapes, side-by-side board rendering, ship movement, and sonar scans.

## Project Overview

This repository contains a command-line implementation of Battleship built as a multi-project Gradle application. The main game logic lives under `app/`, while the repository root provides wrapper tasks such as `installDist`, `run`, and `test`.

The game starts by asking whether Player A and Player B are human or computer players, so you can run:

- human vs. human
- human vs. computer
- computer vs. human
- computer vs. computer

## Features

- Text-based Battleship interface with side-by-side board display
- 10x20 game board with rows `A` through `T` and columns `0` through `9`
- Human and computer-controlled players
- Randomized computer ship placement and firing
- Standard rectangular ships plus custom-shaped ships
- Extra actions beyond firing: move a ship or perform a sonar scan
- JUnit test suite for the main game components

## Ship Set

Each player places the following fleet:

- 2 `Submarines` of size `1x2`
- 3 `Destroyers` of size `1x3`
- 3 `Battleships` with a custom 4-cell shape
- 2 `Carriers` with a custom 7-cell shape

Rectangular ships use:

- `H` for horizontal
- `V` for vertical

Custom-shaped ships use:

- `U` for up
- `R` for right
- `D` for down
- `L` for left

## Input Format

Coordinates use one row letter followed by one column digit, such as `A0`, `C5`, or `T9`.

Placement commands are 3 characters total:

- `A0H` for a horizontal rectangular placement
- `B4V` for a vertical rectangular placement
- `D2U` for a custom ship facing up
- `F6R` for a custom ship facing right

During the action phase, human players can enter:

- `F` to fire at a square
- `M` to move one of their ships
- `S` to perform a sonar scan

Each human player starts with:

- 3 moves
- 3 sonar scans

If both special actions are exhausted, the turn becomes a normal fire-only turn.

## How Sonar Works

A sonar scan reports how many occupied squares from each ship type fall within a diamond-shaped scan region centered on the chosen coordinate. It does not reveal exact enemy ship positions.

## Building And Running

### Requirements

- Java 21
- The Gradle wrapper included in this repository

### Run From The Repository Root

On Windows:

```powershell
.\gradlew.bat run
```

Or build the distributable launcher first:

```powershell
.\gradlew.bat installDist
.\app\build\install\battleship\bin\battleship.bat
```

On macOS or Linux:

```bash
./gradlew run
```

Or:

```bash
./gradlew installDist
./app/build/install/battleship/bin/battleship
```

## Running Tests

From the repository root:

On Windows:

```powershell
.\gradlew.bat test
```

On macOS or Linux:

```bash
./gradlew test
```

## Project Structure

- `README.md`: project documentation
- `build.gradle`: root Gradle configuration
- `settings.gradle`: multi-project setup
- `app/build.gradle`: application module configuration
- `app/src/main/java/edu/duke/rn176/battleship/`: main game source code
- `app/src/test/java/edu/duke/rn176/battleship/`: JUnit tests
- `app/src/test/resources/`: sample text inputs and outputs

## Main Classes

- `App`: entry point that creates players, runs placement, and manages turn order
- `TextPlayer`: human-player interaction and action menu
- `ComputerPlayer`: automated placement and firing behavior
- `BattleShipBoard`: board state, attacks, movement, and sonar logic
- `BoardTextView`: board rendering for terminal output
- `V1ShipFactory`: creates all ship types and orientations

## Notes

- The Gradle wrapper is in the repository root, but the application code lives under `app/`
- Computer players use seeded randomness in `App`, so default computer-vs-computer runs are reproducible
- The board renderer supports widths up to 10 and heights up to 26, and this game uses a `10x20` board
