# FitnessONE

[![Java CI](https://github.com/hyeungac/fitness-one/actions/workflows/gradle.yml/badge.svg?branch=master)](https://github.com/hyeungac/fitness-one/actions/workflows/gradle.yml)
[![JUnit tests in this snapshot](https://img.shields.io/badge/JUnit_5-114_tests-126b58)](#tests-and-coverage)
[![JaCoCo line coverage in this snapshot](https://img.shields.io/badge/JaCoCo-58%25_lines-23558a)](#tests-and-coverage)

**FitnessONE is a Java 17 command-line app for coaches.** Keep a roster, plan training sessions, log exercises and see which athletes have completed their work. The app saves changes locally after each successful command.

I’m Gordon Yeung. I built the session creation, session deletion and leaderboard commands as part of a five-person team at NUS. This is my personal fork of [the CS2113 team project](https://github.com/AY2526S1-CS2113-W14-1/NUS_Project-CLI_Fitness_Tracker).

[My contributions](docs/team/hyeungac.md) · [User guide](docs/UserGuide.md) · [Developer guide](docs/DeveloperGuide.md) · [Team release v2.1](https://github.com/AY2526S1-CS2113-W14-1/NUS_Project-CLI_Fitness_Tracker/releases/tag/v2.1)

![Terminal walkthrough showing two athletes, a strength session, a completed exercise and the resulting leaderboard](docs/demo/fitness-one.gif)

*Selected CLI output from a fresh roster with fictional athletes. Leo earns one point for completing an exercise and another for completing the session. [View the commands as text](docs/demo/commands.txt).*

## My contributions

| Feature | Implementation | Team pull request |
| --- | --- | --- |
| Training sessions | Added [session creation](src/main/java/seedu/fitnessone/command/NewSessionCommand.java) and [deletion](src/main/java/seedu/fitnessone/command/DeleteSessionCommand.java) with athlete and session ID checks. | [#40](https://github.com/AY2526S1-CS2113-W14-1/NUS_Project-CLI_Fitness_Tracker/pull/40) |
| Athlete rankings | Implemented [the leaderboard command](src/main/java/seedu/fitnessone/command/LeaderboardCommand.java), score calculation and descending ranking. | [#69](https://github.com/AY2526S1-CS2113-W14-1/NUS_Project-CLI_Fitness_Tracker/pull/69) |
| Testing and validation | Added 13 JUnit tests for session commands and tightened argument validation after peer testing. | [#67](https://github.com/AY2526S1-CS2113-W14-1/NUS_Project-CLI_Fitness_Tracker/pull/67) · [#167](https://github.com/AY2526S1-CS2113-W14-1/NUS_Project-CLI_Fitness_Tracker/pull/167) |
| Documentation | Authored nine PlantUML sequence diagrams and documented command behaviour for users and developers. | [#103](https://github.com/AY2526S1-CS2113-W14-1/NUS_Project-CLI_Fitness_Tracker/pull/103) · [#104](https://github.com/AY2526S1-CS2113-W14-1/NUS_Project-CLI_Fitness_Tracker/pull/104) |

**In this fork** I added seven leaderboard tests, JaCoCo coverage reports and a cross-platform check that runs the packaged application twice to verify that scores persist. The [team credits](docs/AboutUs.md) and [original release](https://github.com/AY2526S1-CS2113-W14-1/NUS_Project-CLI_Fitness_Tracker/releases/tag/v2.1) document the shared project.

## Try it

For the original classroom release, download the [team’s v2.1 JAR](https://github.com/AY2526S1-CS2113-W14-1/NUS_Project-CLI_Fitness_Tracker/releases/download/v2.1/CS2113-W14-1.FitnessONE.jar) and run it in a new folder with Java 17.

```sh
java -jar CS2113-W14-1.FitnessONE.jar
```

To build this fork, install **JDK 17** and use the included Gradle wrapper. Start in a fresh working directory so the example IDs match. The roster lives in `data/athletes_export.txt` relative to the directory where you launch the JAR.

```sh
git clone https://github.com/hyeungac/fitness-one.git
cd fitness-one
./gradlew shadowJar
mkdir practice
cd practice
java -jar ../build/libs/FitnessONE.jar
```

On Windows, use `gradlew.bat` in place of `./gradlew`. Enter the following commands one at a time. Use `/help` for the full command list and `bye` to quit.

```text
/newathlete Maya Chen
/newathlete Leo Lau
/newsession 0002 Strength
/newexercise 0002 001 Squats 3 10
/completeexercise 0002 001 01
/completesession 0002 001
/leaderboard
bye
```

Run the JAR again in the same folder and enter `/leaderboard`. Leo should still have two points and Maya zero. Use a separate working folder for each roster and keep athlete data out of version control.

## How a command runs

```mermaid
flowchart LR
    UI[Terminal UI] -->|input| App[FitnessONE]
    App -->|parse| Parser
    Parser -->|creates| Command
    App -->|execute| Command
    Command -->|update or query| Coach
    Coach --> Roster[Athletes and sessions]
    Command -->|output| UI
    App -->|load and save| Storage[StorageManager]
    Storage --> File[Local text file]
```

Each command implements a common [interface](src/main/java/seedu/fitnessone/command/Command.java). For `/leaderboard`, [Coach](src/main/java/seedu/fitnessone/controller/Coach.java) collects current scores from [Athlete](src/main/java/seedu/fitnessone/model/Athlete.java) and sorts a separate list. Tied athletes keep their roster order. Undoing a completion or deleting a session changes the next score without changing the original roster order.

[Team architecture diagram](docs/diagrams/architecture.png) · [Leaderboard sequence diagram](docs/diagrams/Leaderboard_sequence.png) · [PlantUML source](docs/diagrams/Leaderboard_sequence.puml)

## Tests and coverage

From the repository root, run the full check or just the leaderboard tests.

```sh
./gradlew clean check
./gradlew test --tests '*LeaderboardCommandTest'
```

The full command builds the executable JAR, checks style, runs JUnit and the original terminal transcript, and generates HTML and XML coverage reports. Inspect `build/reports/tests/test/index.html` and `build/reports/jacoco/test/html/index.html`. Run the full check before comparing coverage, since a filtered test run covers fewer classes.

| Local verification snapshot | Result |
| --- | --- |
| JUnit suite | 114 passed, including 7 new [leaderboard tests](src/test/java/seedu/fitnessone/command/LeaderboardCommandTest.java) |
| JaCoCo line coverage across the application | 704 of 1,213 lines (58.0%) |
| JaCoCo coverage of the LeaderboardCommand class | 16 of 16 lines and 2 of 2 branches |

The badge tracks [Java CI](https://github.com/hyeungac/fitness-one/actions/workflows/gradle.yml), which runs on Ubuntu and Windows for pushes and pull requests. The Linux job publishes the JUnit and JaCoCo reports as `fitness-one-reports`. The figures above are a local snapshot.

To run the same checks on macOS, open [Java 17 on macOS (manual)](https://github.com/hyeungac/fitness-one/actions/workflows/macos.yml), select **Run workflow**, choose a branch and confirm. This separate run has no effect on the Java CI badge.
