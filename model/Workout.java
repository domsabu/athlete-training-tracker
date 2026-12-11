package model;

public abstract class Workout 
{
    private String date;
    private int duration;


    public Workout(String date, int duration)
    {
        this.date = date;
        this.duration = duration;
    }

    public String getDate()
    {
       return date;
    }

    public int getDuration()
    {
       return duration;
    }

    public abstract  String toString(); // a workout is always cardio/strength, never created on its own.
}


