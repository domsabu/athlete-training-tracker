package logic;

import java.util.ArrayList;
import model.*;

public class WorkoutLog 
{
    private ArrayList<Workout> workoutLog = new ArrayList<>(); 

    public void addToWorkoutLog(Workout workout)
    {
        workoutLog.add(workout);
    }
    
    public ArrayList<Workout> getWorkoutLog()
    {
        return workoutLog;
    }


    public ArrayList<Workout> findWorkout(String date)
    {
        ArrayList<Workout> matchesFound = new ArrayList<>();  // There can be multiple workouts on the same day
        for (Workout i : workoutLog)
        {
            if (i.getDate().equals(date))
            {
                matchesFound.add(i);
            }

            else if(matchesFound.isEmpty())
            {
                System.out.println("No workouts could be found");
            }
        }

        return matchesFound;
    }
}
