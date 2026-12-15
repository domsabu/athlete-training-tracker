package model;

import java.time.LocalDate;

/* This class is abstract because a Workout will always either be Strength or Cardio. So it only holds data that they both share.
    toString method is abtract as each type of workout needs to describe itself in different ways, which is polymorphism */
public abstract class Workout {

    private LocalDate date;
    private int duration;

    public Workout(LocalDate date, int duration) {
        this.date = date;
        this.duration = duration;
    }

    public LocalDate getDate() {
        return date;
    }

    public int getDuration() {
        return duration;
    }

    public abstract String toString();
}
