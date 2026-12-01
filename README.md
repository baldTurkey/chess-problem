# Chess Problem

A Java simulation of a black rook trying to survive against a white bishop.
The rook starts at `h1` and the bishop at `c3`. Each round, a coin toss
selects whether the rook moves up or down by the sum of two dice; movement
wraps around the board. The bishop wins if the rook lands on its diagonal.
The rook wins if it survives 15 rounds.

## Requirements

- JDK 17 or newer, with `java` and `javac` on your PATH.
- Apache Maven 3, with `mvn` on your PATH.
- Internet access on the first Maven run to download dependencies, including
	JUnit Jupiter 5.10.2 for tests. The application has no external runtime dependencies.

Check your installation with `java -version`, `javac -version`, and `mvn -version`.
Run the following commands from the project root (the folder containing `pom.xml`).

## Build and Test

```sh
mvn test
```

## Run

First, compile the project with `mvn test` or `mvn compile`. Then choose one of
the following modes:

### Normal Mode

Run one simulation and print each round's coin toss, dice roll, and rook
position, followed by the winner:

```sh
java -cp target/classes com.chess.Main
```

### Summary Mode

Run 100,000 independent simulations without printing individual rounds:

```sh
java -cp target/classes com.chess.Main --summary
```

The analyzer uses the same game rules as normal mode and reports the rook's
survival rate, the bishop's win rate, and the average capture round among games
won by the bishop. The average is `N/A` if there are no captures. Results vary
because each game uses random rolls.

## Project Layout

- `pom.xml`: Java version, test dependency, and Maven build configuration.
- `src/main/java/com/chess/Main.java`: command-line entry point and run modes.
- `src/main/java/com/chess/engine/`: game simulation, round and result records, and win-rate analyzer.
- `src/main/java/com/chess/model/`: board, pieces, colors, and positions.
- `src/main/java/com/chess/random/`: coin and dice types and injectable random sources.
- `src/test/java/com/chess/`: JUnit tests for the game and analyzer.
- `AI_TRANSCRIPT.md`: requested summary of AI assistance.



Dear Zus Team:

Thank you for your consideration. This was a really cool assignment. In my
experience with job searches, I have become accustomed to employers sending
online assessments, so this was a breath of fresh air. I have extensive web
development experience, and with more time, I would have liked to build a web
interface and host this project online.
