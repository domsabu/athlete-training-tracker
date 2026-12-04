import java.util.ArrayList;

public class StrengthWorkout 
{
    private String date;
    private String duration;
    private ArrayList<Exercise> singleWorkout = new ArrayList<>(); 
    

    public StrengthWorkout(String date, String duration)
    {
        this.date = date;
        this.duration = duration;
    }

    public void addExercise(Exercise exercise)
    {
        singleWorkout.add(exercise);
    }


    public String toString()
    {
        return date + duration + singleWorkout;
    }
}
