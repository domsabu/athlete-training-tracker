package model;
import java.time.LocalDate;
import java.util.ArrayList;


public class StrengthWorkout extends Workout
{
    
    private ArrayList<Exercise> singleWorkout = new ArrayList<>(); 
    
    

    public StrengthWorkout(LocalDate date,int duration)
    {
        super(date, duration);
    }

    public void addExercise(Exercise exercise)
    {
        singleWorkout.add(exercise);
    }

    public double calculateTotalWeight()
    {
        double total = 0;

        for (int i = 0; i < singleWorkout.size(); i++)
        {
            total = total + singleWorkout.get(i).totalWeightForExercise();
        }

        return total;
    }

    public double calculateTotalSets()
    {
        int total = 0;

        for (int i = 0; i < singleWorkout.size(); i++)
        {
            total = total + singleWorkout.get(i).getSets();
        }

        return total;
    }



    @Override
    public String toString()
    {
        return "Date: " + super.getDate() + "\n" + "Duration: " + super.getDuration() + "\n" + singleWorkout + "\n Total weight lifted: " + calculateTotalWeight() + "\n Total Sets: " + calculateTotalSets();
    }
}
