package test;

import java.time.LocalDate;
import logic.WorkoutLog;
import model.*;

public class WorkoutTests {

    static int passed = 0;
    static int failed = 0;

    static void check(String description, boolean condition) {
        if (condition) {
            passed++;
            System.out.println(" PASS: " + description);
        } else {
            failed++;
            System.out.println(" FAIL: " + description);
        }

    }

// Total Weight method should add weight x reps x sets for every exercise
    public static void totalWeight() {
        System.out.println("Unit Test: totalWeight");

        StrengthWorkout workout = new StrengthWorkout(LocalDate.now(), 60);

        workout.addExercise(new Exercise("Squat", 100, 5, 3));
        workout.addExercise(new Exercise("Bench", 50, 10, 2));

        double result = workout.calculateTotalWeight();

        check("Total Weight is 2500kg", result == 2500);
    }

// Edge case: a distance of 0 shouldn't divide by 0
    public static void paceWithZeroDistance() {
        System.out.println("Unit Test: paceWithZeroDistance");

        CardioWorkout workout = new CardioWorkout(LocalDate.now(), 30, 0, CardioType.Running);

        String result = workout.calculatePace();

        check("pace is 0 when distance is 0", result.equals("0"));

    }

// Edge case: a empty log should count 0 workouts, and not crash
    public static void countWithEmptyLog() {
        System.out.println("Unit Test: countWithEmptyLog");

        WorkoutLog log = new WorkoutLog();

        int result = log.countTotalWorkouts();

        check("Empty log counts 0 workouts", result == 0);
    }

// Only adds workouts from the last 7 days
    public static void countIncludesThisWeekOnly() {
        System.out.println("Unit Test: countIncludesThisWeekOnly");

        WorkoutLog log = new WorkoutLog();
        LocalDate today = LocalDate.now();

        log.addToWorkoutLog(new StrengthWorkout(today, 60));
        log.addToWorkoutLog(new StrengthWorkout(today.minusDays(6), 60));
        log.addToWorkoutLog(new StrengthWorkout(today.minusDays(7), 60));

        int result = log.countTotalWorkouts();

        check("counts todays workout and from 6 days ago, but not from 7 days ago", result == 2);

    }

    public static void main(String[] args) {
        totalWeight();
        paceWithZeroDistance();
        countWithEmptyLog();
        countIncludesThisWeekOnly();

        System.out.println();

        System.out.println("passed: " + passed + " failed: " + failed);
    }

}
