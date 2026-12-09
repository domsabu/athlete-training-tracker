package model;

public class Workout 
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

    public String displaySummary()
    {
        return "";
    }
}


