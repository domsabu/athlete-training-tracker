package menu;

import java.util.InputMismatchException;
import java.util.Scanner;
import logic.WorkoutLog;
import model.*;

public class Menu
{

private static Scanner scanner = new Scanner(System.in); // only need one scanner so it is public
WorkoutLog workoutLogObject = new WorkoutLog();
public void main() 

{
    System.out.println("What is your Name?");
    String name = scanner.nextLine();
    String proceedMenu;

    
    do  // Used a do while loop to continiously display the Menu until the user has finished
    {
        System.out.println("You have 4 choices " + name + "\n");

        String menuChoiceList = (" Option 1: Add a new workout \n Option 2: Display Workout Summary \n Option 3: Display Weekly Summary");
        System.out.println(menuChoiceList);
        int menuChoice = intInputReader("choose option (1-4)");
        
        // Input validation for the menuChoice number in the Menu to prevent syntax error

        while (menuChoice < 1 || menuChoice > 4)
        {
            System.out.println("Invalid range, please choose between option 1-4");
            System.out.println(menuChoiceList);
            menuChoice = intInputReader("choose option (1-4)");
            scanner.nextLine();
        }


        if (menuChoice == 1)
        {
            newWorkout();
        }

        

        else if (menuChoice == 2)
        {
            workoutSummary();
        }

        else if(menuChoice == 3)
        {
            weeklySummary();
        }

        System.out.println("Do you want to continue? Y/N");
        proceedMenu = scanner.nextLine();

 
    }

    while (proceedMenu.equals("Y"));

}

public static int intInputReader(String userQuestion)
{   
    Boolean valid = false;
    int number = 0;
    
while (!valid)
{
    try
    {
        System.out.println(userQuestion);
        if (scanner.hasNextInt())
        {
            number = scanner.nextInt();
            scanner.nextLine();
            valid = checkPositiveInt(number);
        }

        else if(scanner.hasNextDouble())
        {
            scanner.nextLine();
            System.out.println("Whole numbers only, please try again");
            valid = false;
        }

        
        
    }


    

    catch (InputMismatchException e)
    {
        System.out.println("Please enter a valid integer");
        scanner.nextLine();
    }
    
}

    return number;
}


public static double Doubleinputreader(String userQuestion)
{   
    Boolean valid = false;
    double number = 0;
    
while (!valid)
{
    try
    {
        System.out.println(userQuestion);
        if (scanner.hasNextDouble())
        {
            number = scanner.nextDouble();
            scanner.nextLine();
            valid = checkPositiveDouble(number);
        }
        
        
    }

    catch (InputMismatchException e)
    {
        System.out.println("Please enter a valid integer");
        scanner.nextLine();
    }
    
}

    return number;
}

public static Boolean checkPositiveInt(int number)
{
    return number >= 0;
}

public static Boolean checkPositiveDouble(double doubleNumber)
{
    return doubleNumber >= 0;
}




public void newWorkout()
{
    
    System.out.println("Enter the date of the workout");
    String date = scanner.nextLine();

    int duration = intInputReader("Enter the duration of the workout in minutes");

    System.out.println("Was the workout Cardio or Strength based?");
    String workoutType = scanner.nextLine();
    
    if (workoutType.equals("Strength"))
    {
        StrengthWorkout strengthWorkout = new StrengthWorkout(date, duration);

        String proceedAddingExercise; // asking user if they want to add more exercises 

        do 
        { 

        System.out.print("Exercise name: ");
        String exerciseName = scanner.nextLine();

        double weight = Doubleinputreader("Weight (kg): ");

        int sets = intInputReader("Sets: ");
    
        int reps = intInputReader("Reps: ");

        
        Exercise exercise = new Exercise(exerciseName, weight, reps, sets);  
        strengthWorkout.addExercise(exercise);
        

        System.out.println("Do you need to add another exercise? Y/N");
        proceedAddingExercise = scanner.nextLine();

        } 
        
        while (proceedAddingExercise.equals("Y"));

        workoutLogObject.addToWorkoutLog(strengthWorkout);
    }

    else if(workoutType.equals("Cardio"))
    {
        
        int count = 0;
        for (CardioType cardioTypes : CardioType.values())
        {
            count ++;
            System.out.println(count + ". " + cardioTypes);
        } 

        int choice = intInputReader("Choose your cardio type");
        while (choice < 1 || choice > CardioType.values().length)
        {
            choice = intInputReader("Choose your cardio type"); // Index starts at 0
        } 

        CardioType finalCardioChoice = CardioType.values()[choice-1]; // Index starts at 0

        double distance = Doubleinputreader("Enter distance (km)");

        CardioWorkout cardio = new CardioWorkout(date, duration, distance, finalCardioChoice);
        workoutLogObject.addToWorkoutLog(cardio);

        


    }
}
   


public  void workoutSummary()
{
    System.out.println("Input the date of the workout");
    String date = scanner.nextLine();

    if (workoutLogObject.findWorkout(date).isEmpty())
    {
        System.out.println("No workouts found");
    }

    else
    {
        System.out.println(workoutLogObject.findWorkout(date));
    }
}

public void weeklySummary()
{
    ;
}

}


   

