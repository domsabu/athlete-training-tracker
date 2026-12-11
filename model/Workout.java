package model;

import java.time.LocalDate;


public abstract class Workout 
{
    private LocalDate date;
    private int duration;


    public Workout(LocalDate date, int duration)
    {
        this.date = date;
        this.duration = duration;
    }

    public LocalDate getDate()
    {
       return date;
    }

    public int getDuration()
    {
       return duration;
    }

    public abstract  String toString(); // a workout is always cardio/strength, never created on its own.
}


