
import java.util.ArrayList;
import java.util.Scanner;

public class Menu
{
// declared in class level so other methods can access
private static Scanner scanner = new Scanner(System.in);
private ArrayList<StrengthExercise> workoutLog = new ArrayList<>(); 
public void main() 

{

    System.out.println("What is your Name?");
    String name = scanner.nextLine();
    

    String proceed;
    int Choice;

    do  // Used a do while loop to continiously display the Menu until the user has finished
    {
        System.out.println("You have 4 choices " + name + ", choose option (1-4)");
        System.out.println("Option 1: Add a new workout");
        System.out.println("Option 2: Display Workout Summary");
        System.out.println("Option 3: Display Weekly Summary");
        System.out.println("Option 4: Display Personal Records");

        Choice = scanner.nextInt();
        scanner.nextLine();
        
        // Input validation for the Choice number in the Menu to prevent syntax error

        while (Choice < 1 || Choice > 4)
        {
            System.out.println("Invalid range, please choose between option 1-4");
            Choice = scanner.nextInt();
            scanner.nextLine();
        }


        if (Choice == 1)
        {
            newWorkout();
        }

        

        else if (Choice == 2)
        {
           workoutSummary();
        }

        else if(Choice == 3)
        {
            allTimeSummary();
        }

        

        System.out.println("Do you want to continue");
        proceed = scanner.nextLine();

 
    }

    while (proceed.equals("Yes"));

}


private void newWorkout()

{
    System.out.println("Enter the date of the workout");
    String Date = scanner.nextLine();

    System.out.println("Enter the duration of the workout");
    int duration = scanner.nextInt();
    scanner.nextLine();
    
    System.out.println("Was the workout Cardio or Strength based?");
    String workoutType = scanner.nextLine();
    

    if (workoutType.equals("Strength"))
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

        StrengthExercise firstWorkout = new StrengthExercise(exerciseName, weight, reps, sets);
        workoutLog.add(firstWorkout);
    }

    else if(workoutType.equals("Cardio"))
    {
        ;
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


   

