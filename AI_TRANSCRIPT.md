AI Transcript

This document summarizes AI assistance used for the following parts of the project. The prompts below are polished reconstructions of the requests and assistance, not verbatim quotations.

Maven Setup

MY PROMPT: 
Help me set up the Java and Maven toolchain on Windows, diagnose any environment or build configuration issues, and verify that the project compiles and its tests run successfully.

- Helped identify that Java and Maven were unavailable on the terminal's PATH, and installed JDK 17 and Maven for the current Windows user.
- Helped move the application and tests into Maven's standard `src/main/java` and `src/test/java` directories so Maven could compile and discover them.
- Helped troubleshoot an existing PowerShell terminal that did not recognize `mvn` by refreshing its PATH and `JAVA_HOME`.
- Used `mvn test` to compile the project and run its JUnit tests.

Test Cases

MY PROMPT: 
Help create and refine repeatable JUnit tests for board movement, piece capture rules, and simulation outcomes. Use controlled coin tosses and dice rolls to verify expected results, including edge cases.

- Helped implement and adjust JUnit tests for board movement, capture rules, and game outcomes. For example, a test checks that moving right two squares from `h1` wraps around to `b1`.
- Helped use predetermined coin tosses and dice rolls to make simulation tests repeatable. For example, a heads toss and dice totaling seven move the rook from `h1` to `h8`, where the bishop captures it.
- Helped correct test expectations for rook and bishop captures and for a two-round movement sequence.
- Added analyzer tests for mixed results, no captures, and invalid simulation or round counts. The mixed-results test checks that two wins in four games produce 50% win and survival rates.

Win Rate Analyzer

MY PROMPT: 
Add a separate Monte Carlo summary mode that uses `IntStream.range` to run 100,000 independent simulations without per-round output. Report the rook's survival rate, the bishop's win rate, and the average capture round, while preserving the original single-game mode.

- Helped add a separate `--summary` mode while keeping the original single-game mode as the default.
- Helped implement the analyzer using `IntStream.range` to run 100,000 independent games through the existing simulation engine without printing each round.
- Helped calculate the rook's survival rate, the bishop's win rate, and the average capture round among bishop wins. When no captures occur, the summary reports `N/A` for the average.