
import java.util.ArrayList;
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
        System.out.println("You have 4 choices " + name + ", choose option (1-4) \n");
        System.out.println("Option 1: Add a new workout");
        System.out.println("Option 2: Display Workout Summary");
        System.out.println("Option 3: Display Weekly Summary");
        System.out.println("Option 4: Display Personal Records");

        int menuChoice = scanner.nextInt();
        System.out.println(""); // Make output cleaner
        scanner.nextLine();
        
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
            ;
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

public Boolean IntinputRetrieval(String userQuestion)
{
    boolean valid = false;
    int number;

   while(!valid)
   {
    System.out.println(userQuestion);
    number = scanner.nextInt();

    ;

    
    
   }
   return true;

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

        System.out.println("Weight (kg): ");
        int weight = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Sets: ");
        int sets = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Reps: ");
        int reps = scanner.nextInt();
        scanner.nextLine();

        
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


   

