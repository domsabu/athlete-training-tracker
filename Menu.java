
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Menu
{

private static Scanner scanner = new Scanner(System.in); // only need one scanner so it is public
private ArrayList<StrengthWorkout> workoutLog = new ArrayList<>(); 

public void main() 

{
    System.out.println("What is your Name?");
    String name = scanner.nextLine();

    String proceedMenu;

    
    do  // Used a do while loop to continiously display the Menu until the user has finished
    {
        System.out.println("You have 4 choices " + name + "\n");
        System.out.println("Option 1: Add a new workout");
        System.out.println("Option 2: Display Workout Summary");
        System.out.println("Option 3: Display Weekly Summary");
        System.out.println("Option 4: Display Personal Records");

        int menuChoice = Intinputreader("choose option (1-4)");
        
        // Input validation for the menuChoice number in the Menu to prevent syntax error

        while (menuChoice < 1 || menuChoice > 4)
        {
            System.out.println("Invalid range, please choose between option 1-4");
            menuChoice = scanner.nextInt();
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
            allTimeSummary();
        }

        System.out.println("Do you want to continue? Y/N");
        proceedMenu = scanner.nextLine();

 
    }

    while (proceedMenu.equals("Y"));

}

public static int Intinputreader(String userQuestion)
{   
    Boolean valid = false;
    int number = 0;
    
while (!valid)
{
    try
    {
        System.out.println(userQuestion);
        number = scanner.nextInt();
        scanner.nextLine();
        valid = checkPositiveInt(number);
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




public void newWorkout()
{
    
    System.out.println("Enter the date of the workout");
    String date = scanner.nextLine();

    System.out.println("Enter the duration of the workout");
    String duration = scanner.nextLine();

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

        int weight = Intinputreader("Weight (kg): ");

        int sets = Intinputreader("Sets: ");
    
        int reps = Intinputreader("Reps: ");

        
        Exercise exercise = new Exercise(exerciseName, weight, reps, sets);  
        strengthWorkout.addExercise(exercise);
        

        System.out.println("Do you need to add another exercise? Y/N");
        proceedAddingExercise = scanner.nextLine();

        } 
        
        while (proceedAddingExercise.equals("Y"));

        workoutLog.add(strengthWorkout);
    }

    else if(workoutType.equals("Cardio"))
    {
        
    }
}
   


public  void workoutSummary()
{
    System.out.println(workoutLog);
}

private static void allTimeSummary()
{
    
}

}


   

