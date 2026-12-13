package logic;

import java.time.LocalDate;
import java.util.ArrayList;
import model.*;

public class WorkoutLog 
{
    private ArrayList<Workout> workoutLog = new ArrayList<>(); 
    private int weeklyTarget = 0;

    public void addToWorkoutLog(Workout workout)
    {
        workoutLog.add(workout);
    }

    public void setWeeklyTarget(int target)
    {
        weeklyTarget = target;
    }

    public int getWeeklyTarget()
    {
        return weeklyTarget;
    }

    
    public ArrayList<Workout> getWorkoutLog()
    {
        return workoutLog;
    }

    public int countTotalWorkouts()
    {
        LocalDate today = LocalDate.now();
        LocalDate oneWeekAgoDate = today.minusDays(6);
        int count = 0;

        for (Workout i : workoutLog)
        {
            if (!i.getDate().isBefore(oneWeekAgoDate) && (!i.getDate().isAfter(today)))
            {
                count++;
            }
        }

        return count;
    }

    public String getTrainingStatus()
    {
        int totalWorkouts = countTotalWorkouts();
        String targetMessage = "";

        if (totalWorkouts == weeklyTarget)
        {
            targetMessage = "On target";
        }

        else if(totalWorkouts < weeklyTarget)
        {
            targetMessage = "Not on target";
        }

        else if(totalWorkouts > weeklyTarget)
        {
            targetMessage = "Over target";
        }

        return targetMessage;
    }

    public ArrayList<Workout> findWorkout(LocalDate date)
    {
        ArrayList<Workout> matchesFound = new ArrayList<>();  // There can be multiple workouts on the same day
        for (Workout i : workoutLog)
        {
            if (i.getDate().equals(date))
            {
                matchesFound.add(i);
            }
        }

        return matchesFound;
    }
}
