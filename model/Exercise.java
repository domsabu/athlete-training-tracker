package model;
// A single exercise

public class Exercise {

    private String exerciseName;
    private double weight;
    private int reps;
    private int sets;

    public Exercise(String exerciseName, double weight, int reps, int sets) {
        this.exerciseName = exerciseName;
        this.weight = weight;
        this.reps = reps;
        this.sets = sets;
    }

    public double totalWeightForExercise() {
        return weight * reps * sets;
    }

    public int getSets() {
        return sets;
    }

    public String toString() {
        return "Exercise: " + exerciseName + ": " + " sets: " + sets + " reps: " + reps + " Weight:  " + weight + "\n";
    }
}
