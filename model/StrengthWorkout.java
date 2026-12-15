package model;

import java.time.LocalDate;
import java.util.ArrayList;

// A StrengthWorkout has multiple Exercises objects (composition), so it stores these in a list 
public class StrengthWorkout extends Workout {

    private ArrayList<Exercise> singleWorkout = new ArrayList<>();

    public StrengthWorkout(LocalDate date, int duration) {
        super(date, duration);
    }

    public void addExercise(Exercise exercise) {
        singleWorkout.add(exercise);
    }

    // Each exercise has different weights, therefore it requires looping through them all and calculating the total
    public double calculateTotalWeight() {
        double total = 0;

        for (int i = 0; i < singleWorkout.size(); i++) {
            total = total + singleWorkout.get(i).totalWeightForExercise();
        }

        return total;
    }

    // Same logic as explained for the method above
    public double calculateTotalSets() {
        int total = 0;

        for (int i = 0; i < singleWorkout.size(); i++) {
            total = total + singleWorkout.get(i).getSets();
        }

        return total;
    }

    @Override
    public String toString() {
        return "Date: " + super.getDate() + "\n" + "Duration: " + super.getDuration() + "\n" + singleWorkout + "\n Total weight lifted: " + calculateTotalWeight() + "\n Total Sets: " + calculateTotalSets();
    }
}
