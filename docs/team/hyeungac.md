# Gordon Yeung · FitnessONE

[GitHub profile](https://github.com/hyeungac) · [Project overview](../../README.md) · [Team](../AboutUs.md) · [My merged pull requests](https://github.com/AY2526S1-CS2113-W14-1/NUS_Project-CLI_Fitness_Tracker/pulls?q=is%3Apr+author%3Ahyeungac+is%3Amerged)

I worked on FitnessONE in a five-person team for the NUS CS2113 software engineering course. My main responsibility was helping coaches manage training sessions and compare athletes’ progress.

## Session management

I added [session creation](../../src/main/java/seedu/fitnessone/command/NewSessionCommand.java) and [deletion](../../src/main/java/seedu/fitnessone/command/DeleteSessionCommand.java). A coach supplies an athlete ID and training notes to create a session. The app assigns a session ID within that athlete’s history. To delete a session, the coach supplies both IDs.

I wrote seven [creation tests](../../src/test/java/seedu/fitnessone/command/NewSessionCommandTest.java) and six [deletion tests](../../src/test/java/seedu/fitnessone/command/DeleteSessionCommandTest.java). After peer evaluation, I tightened argument checks across command handlers and updated parser tests.

[Session commands #40](https://github.com/AY2526S1-CS2113-W14-1/NUS_Project-CLI_Fitness_Tracker/pull/40) · [JUnit tests #67](https://github.com/AY2526S1-CS2113-W14-1/NUS_Project-CLI_Fitness_Tracker/pull/67) · [Post-evaluation fixes #167](https://github.com/AY2526S1-CS2113-W14-1/NUS_Project-CLI_Fitness_Tracker/pull/167)

## Athlete leaderboard

I implemented [`/leaderboard`](../../src/main/java/seedu/fitnessone/command/LeaderboardCommand.java), which takes no arguments. Each completed exercise earns one point, and each completed session earns one more. For example, three sets of ten squats count as one completed exercise. Deleting the containing session removes both the session point and any points earned from its exercises.

The command reads the current roster and sorts a separate list of results. This keeps the coach’s original roster intact and ensures that changes to completion status are reflected on the next query.

[Leaderboard #69](https://github.com/AY2526S1-CS2113-W14-1/NUS_Project-CLI_Fitness_Tracker/pull/69) · [Sequence diagram](../diagrams/Leaderboard_sequence.png)

## Documentation

I wrote user-facing examples and documented nine workflows with PlantUML sequence diagrams.

- Completion of [exercises](../diagrams/CompleteExercise_sequence.puml) and [sessions](../diagrams/CompleteSession_sequence.puml)
- Deletion of [athletes](../diagrams/DeleteAthlete_sequence.puml), [exercises](../diagrams/DeleteExercise_sequence.puml) and [sessions](../diagrams/DeleteSession_sequence.puml)
- [Flagging](../diagrams/FlagAthlete_sequence.puml), [listing](../diagrams/ListAthlete_sequence.puml), [ranking](../diagrams/Leaderboard_sequence.puml) and [exiting](../diagrams/Exit_sequence.puml)

[User guide changes #70](https://github.com/AY2526S1-CS2113-W14-1/NUS_Project-CLI_Fitness_Tracker/pull/70) · [Developer guide #103](https://github.com/AY2526S1-CS2113-W14-1/NUS_Project-CLI_Fitness_Tracker/pull/103) · [Navigation #104](https://github.com/AY2526S1-CS2113-W14-1/NUS_Project-CLI_Fitness_Tracker/pull/104)

## Follow-up work in my personal fork

After the team release, I added [seven leaderboard tests](../../src/test/java/seedu/fitnessone/command/LeaderboardCommandTest.java), integrated JaCoCo reporting and automated the [demo commands](../demo/commands.txt) in [GitHub Actions](../../.github/workflows/gradle.yml). The check launches the packaged JAR, records a workout, restarts the app and checks the saved scores. It runs automatically on Ubuntu and Windows and [on demand on macOS](../../.github/workflows/macos.yml).
