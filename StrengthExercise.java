public class StrengthExercise 
{

    private String exerciseName;
    private int weight;
    private int reps;
    private int sets;

    public StrengthExercise(String exerciseName, int weight, int reps, int sets) 
    {
        this.exerciseName = exerciseName;
        this.weight = weight;
        this.reps = reps;
        this.sets = sets;
    }

    public String toString()
    {
        return "Exercise: " + exerciseName + ": " + " sets: " + sets + " reps: " + reps + " Weight:  " + weight + "\n";
    }

    

}
