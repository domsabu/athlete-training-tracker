package menu;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;
import logic.WorkoutLog;
import model.*;

public class Menu {

    private static Scanner scanner = new Scanner(System.in); // only need one scanner so it is public
    WorkoutLog workoutLogObject = new WorkoutLog();

    public void main() {
        String name = textInputReader("What is your Name?");

        int weeklyTargetSessions = intInputReader("How many workouts are you aiming for this week?", 1, 30);
        workoutLogObject.setWeeklyTarget(weeklyTargetSessions);

        Boolean proceedMenu;

        do // Used a do while loop to continiously display the Menu until the user has finished
        {
            System.out.println("You have 3 choices " + name + "\n");

            String menuChoiceList = (" Option 1: Add a new workout \n Option 2: Display Workout Summary \n Option 3: Display Weekly Summary");
            System.out.println(menuChoiceList);
            int menuChoice = intInputReader("choose option (1-3)", 1, 3);

            // Input validation for the menuChoice number in the Menu to prevent syntax error
            if (menuChoice == 1) {
                newWorkout();
            } else if (menuChoice == 2) {
                workoutSummary();
            } else if (menuChoice == 3) {
                weeklySummary();
            }

            proceedMenu = yesNoInputReader("Do you want to continue to the Menu? Y/N");

        } while (proceedMenu);

    }

    public boolean yesNoInputReader(String question) {

        while (true) {

            System.out.println(question);
            String userChoice = scanner.nextLine();
            if (userChoice.equalsIgnoreCase("y")) {
                return true;
            } else if (userChoice.equalsIgnoreCase("n")) {
                return false;
            }

        }

    }

    public LocalDate dateInputReader(String question) {
        LocalDate dateInput = null;
        boolean validDate = false;

        while (validDate == false) {
            System.out.println(question);
            String date = scanner.nextLine().trim();

            if (date.trim().isEmpty()) {
                validDate = false;
            }

            try {
                dateInput = LocalDate.parse(date);
                validDate = true;
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date, use YYYY-MM-DD");
                validDate = false;
            }
        }

        return dateInput;

    }

    public String textInputReader(String userQuestion) {
        boolean valid = false;
        String userChoice = null;

        while (valid == false) {
            System.out.println(userQuestion);
            userChoice = scanner.nextLine().trim();
            if (userChoice.trim().isEmpty()) {
                System.out.println("Please try again \n");
            } else {
                valid = true;
            }

        }

        return userChoice;
    }

    public static int intInputReader(String userQuestion, int min, int max) {
        Boolean valid = false;
        int number = 0;

        while (!valid) {

            System.out.println(userQuestion);
            if (scanner.hasNextInt()) {
                number = scanner.nextInt();
                scanner.nextLine();
                valid = checkPositiveInt(number, min, max);
                if (valid == false) {
                    System.out.println("Out of range, please try again");
                }
            } else if (scanner.hasNextDouble()) {
                scanner.nextLine();
                System.out.println("Whole numbers only, please try again");
                valid = false;

            } else if (scanner.hasNext(String)) {
                valid = false;
            } else {
                scanner.nextLine();
                System.out.println("Enter a valid number");
                valid = false;
            }

        }

        return number;
    }

    public static double doubleInputReader(String userQuestion, double min, double max) {
        Boolean valid = false;
        double number = 0;

        while (!valid) {
            try {
                System.out.println(userQuestion);
                if (scanner.hasNextDouble()) {
                    number = scanner.nextDouble();
                    scanner.nextLine();
                    valid = checkPositiveDouble(number, min, max);
                    if (valid == false) {
                        System.out.println("Out of range, please try again");
                    }
                }

            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid integer");
                scanner.nextLine();
            }

        }

        return number;
    }

    public static boolean checkPositiveInt(int number, int min, int max) {
        return number >= 0 && number >= min && number <= max;
    }

    public static boolean checkPositiveDouble(double doubleNumber, double min, double max) {
        return doubleNumber >= 0 && doubleNumber >= min && doubleNumber <= max;
    }

    public void newWorkout() {

        LocalDate date = dateInputReader("Enter the date of the workout in format YYYY-MM-DD");
        int duration = intInputReader("Enter the duration of the workout in minutes", 1, 240);
        int workoutType = intInputReader("1. Strength or 2. Cardio Workout?", 1, 2);

        if (workoutType == 1) {
            StrengthWorkout strengthWorkout = new StrengthWorkout(date, duration);

            boolean proceedAddingExercise = false; // asking user if they want to add more exercises 

            do {

                String exerciseName = textInputReader("Exercise name: ");

                double weight = doubleInputReader("Weight (kg): ", 0.1, 2500.0);

                int sets = intInputReader("Sets: ", 1, 100);

                int reps = intInputReader("Reps: ", 1, 500);

                strengthWorkout.addExercise(new Exercise(exerciseName, weight, reps, sets));

                proceedAddingExercise = yesNoInputReader("Do you need to add another exercise? Y/N");

            } while (proceedAddingExercise);

            workoutLogObject.addToWorkoutLog(strengthWorkout);

        } else if (workoutType == 2) {

            int count = 0;
            for (CardioType cardioTypes : CardioType.values()) {
                count++;
                System.out.println(count + ". " + cardioTypes);
            }

            int choice = intInputReader("Choose your cardio type", 1, CardioType.values().length);

            CardioType finalCardioChoice = CardioType.values()[choice - 1]; // Index starts at 0

            double distance = doubleInputReader("Enter distance (km)", 0.1, 1000);

            CardioWorkout cardio = new CardioWorkout(date, duration, distance, finalCardioChoice);
            workoutLogObject.addToWorkoutLog(cardio);

        }
    }

    public void workoutSummary() {
        LocalDate date = dateInputReader("Input the date (YYYY-MM-DD)");
        ArrayList<Workout> workoutsFound = workoutLogObject.findWorkout(date);

        if (workoutsFound.isEmpty()) {
            System.out.println("No workouts found");
        } else {
            System.out.println(workoutsFound);
        }

    }

    public void weeklySummary() {
        System.out.println("Workouts this week: " + workoutLogObject.countTotalWorkouts() + "\n" + "Weekly Target: " + workoutLogObject.getWeeklyTarget() + "\n" + "Weekly Status: " + workoutLogObject.getTrainingStatus());
    }

}
