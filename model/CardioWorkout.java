package model;

import java.time.LocalDate;

// A workout that has a type and distance
public class CardioWorkout extends Workout {

    private double distance;
    private CardioType cardioType;

    public CardioWorkout(LocalDate date, int duration, double distance, CardioType cardioType) {
        super(date, duration);
        this.distance = distance;
        this.cardioType = cardioType;
    }

    // Returns 0 to avoid dividing by 0
    public String calculatePace() {
        if (distance == 0) {
            return "0";
        }
        return super.getDuration() / distance + " min/km";

    }

    @Override
    public String toString() {
        return "Date: " + super.getDate() + "\n" + "Type: " + cardioType + "\n" + "Distance (km): " + distance + "\n" + "Duration: " + super.getDuration() + "Pace: " + calculatePace();
    }
}
