package model;
import java.util.ArrayList;

public class StrengthWorkout extends Workout
{
    
    
    private ArrayList<Exercise> singleWorkout = new ArrayList<>(); 
    

    public StrengthWorkout(String date,int duration)
    {
        super(date, duration);
    }

    public void addExercise(Exercise exercise)
    {
        singleWorkout.add(exercise);
    }

    @Override
    public String displaySummary()
    {
        return "Date: " + super.getDate() + "Duration: " + super.getDuration() + "\n" + singleWorkout;
    }
}
