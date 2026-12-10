package model;


public class CardioWorkout extends Workout
{
    private double distance;
    private CardioType cardioType;



    public CardioWorkout(String date,int duration, double distance, CardioType cardioType)
    {   
        super(date, duration);
        this.distance = distance;
        this.cardioType = cardioType;
    }

    public double calculatePace()
    {
        if (distance == 0)
        {
            return 0;
        }
        return super.getDuration()/distance;

        
    }

    @Override
    public String toString()
    {
        return "Date: " + super.getDate() + "\n" + "Type: " + cardioType + "\n" + "Distance (km): " + distance + "\n" + "Duration: " + super.getDuration();
    }
}
