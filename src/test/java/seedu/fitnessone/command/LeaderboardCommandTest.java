package seedu.fitnessone.command;

import org.junit.jupiter.api.Test;
import seedu.fitnessone.controller.Coach;
import seedu.fitnessone.exception.ExerciseLimitReachedException;
import seedu.fitnessone.exception.InvalidAthleteException;
import seedu.fitnessone.exception.InvalidCommandException;
import seedu.fitnessone.exception.InvalidSessionException;
import seedu.fitnessone.model.Athlete;
import seedu.fitnessone.model.Exercise;
import seedu.fitnessone.model.Session;
import seedu.fitnessone.ui.Ui;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LeaderboardCommandTest {
    private final Coach coach = new Coach();
    private final CaptureUi ui = new CaptureUi();

    private static class CaptureUi extends Ui {
        private String result = "";

        @Override
        public void divider() {
            // Only the help text is relevant here.
        }

        @Override
        public void println(String text) {
            result += text + System.lineSeparator();
        }

        @Override
        public void printWithDivider(String text) {
            result = text;
        }
    }

    private Session addAthlete(String id, String name) {
        Athlete athlete = new Athlete(id, name);
        Session session = new Session(1, "Strength");
        athlete.addSession(session);
        coach.addAthlete(athlete);
        return session;
    }

    // Compare data rows without coupling the assertions to column padding or platform line endings.
    private List<String> rows() throws InvalidCommandException {
        new LeaderboardCommand("/leaderboard").execute(coach, ui);
        return ui.result.lines().skip(2).filter(line -> !line.isBlank())
                .map(line -> line.trim().replaceAll("\\s+", " ")).toList();
    }

    @Test
    void emptyRoster_printsGuidanceAndKeepsRunning() throws InvalidCommandException {
        LeaderboardCommand command = new LeaderboardCommand("/leaderboard");
        command.execute(coach, ui);
        assertTrue(ui.result.contains("No athletes found"));
        assertFalse(command.isExit());
    }

    @Test
    void mixedActivity_sortsDescendingAndCountsOnlyCompletions()
            throws InvalidCommandException, ExerciseLimitReachedException {
        addAthlete("0001", "Maya").addExercise("Row", 1, 10);
        addAthlete("0002", "Leo").setCompleted();
        Session session = addAthlete("0003", "Jo");
        session.addExercise("Squats", 3, 10).setCompleted();
        session.setCompleted();
        assertEquals(List.of("Jo 0003 2", "Leo 0002 1", "Maya 0001 0"), rows());
        assertEquals("Maya", coach.getAthletes().get(0).getAthleteName());
    }

    @Test
    void equalScores_keepRosterOrderEvenForDuplicateNames() throws InvalidCommandException {
        addAthlete("0003", "Sam").setCompleted();
        addAthlete("0001", "Sam").setCompleted();
        assertEquals(List.of("Sam 0003 1", "Sam 0001 1"), rows());
    }

    @Test
    void repeatedQueriesAndUndo_recomputeWithoutDoubleCounting()
            throws InvalidCommandException, ExerciseLimitReachedException {
        Session session = addAthlete("0001", "Maya");
        Exercise exercise = session.addExercise("Row", 2, 8);
        exercise.setCompleted();
        assertEquals(List.of("Maya 0001 1"), rows());
        assertEquals(List.of("Maya 0001 1"), rows());
        exercise.setNotCompleted();
        assertEquals(List.of("Maya 0001 0"), rows());
    }

    @Test
    void sessionDeletion_removesItsExerciseAndSessionPoints()
            throws InvalidCommandException, ExerciseLimitReachedException,
            InvalidAthleteException, InvalidSessionException {
        Session first = addAthlete("0001", "Maya");
        first.setCompleted();
        first.addExercise("Squats", 1, 12).setCompleted();
        Session second = new Session(2, "Mobility");
        coach.getAthletes().get(0).addSession(second);
        second.setCompleted();
        assertEquals(List.of("Maya 0001 3"), rows());
        coach.deleteSessionFromAthlete("0001", "001");
        assertEquals(List.of("Maya 0001 1"), rows());
    }

    @Test
    void help_showsNoArgumentSyntax() {
        new LeaderboardCommand("/leaderboard").help(ui);
        assertTrue(ui.result.lines().anyMatch(line -> line.equals("Usage: /leaderboard")));
        assertTrue(ui.result.lines().anyMatch(line -> line.equals("Example: /leaderboard")));
    }

    @Test
    void extraArguments_rejectedBeforePrintingScores() {
        LeaderboardCommand command = new LeaderboardCommand("/leaderboard 0001");
        assertThrows(InvalidCommandException.class, () -> command.execute(coach, ui));
        assertEquals("", ui.result);
    }
}
