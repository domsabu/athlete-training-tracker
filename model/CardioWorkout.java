package model;

import java.time.LocalDate;


public class CardioWorkout extends Workout
{
    private double distance;
    private CardioType cardioType;



    public CardioWorkout(LocalDate date,int duration, double distance, CardioType cardioType)
    {   
        super(date, duration);
        this.distance = distance;
        this.cardioType = cardioType;
    }

    public String calculatePace()
    {
        if (distance == 0)
        {
            return "0";
        }
        return super.getDuration()/distance + " min/km";

        
    }

    @Override
    public String toString()
    {
        return "Date: " + super.getDate() + "\n" + "Type: " + cardioType + "\n" + "Distance (km): " + distance + "\n" + "Duration: " + super.getDuration() + "Pace: " + calculatePace();
    }
}
