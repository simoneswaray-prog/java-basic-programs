import java.util.Scanner;

public class CaloriesCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter running time (minutes): ");
        int runningMinutes = sc.nextInt();

        System.out.print("Enter push-up time (minutes): ");
        int pushupMinutes = sc.nextInt();

        System.out.print("Enter plank time (minutes): ");
        int plankMinutes = sc.nextInt();

        int runningCalories = (runningMinutes / 5) * 60;
        int pushupCalories = (pushupMinutes / 30) * 200;
        int plankCalories = plankMinutes * 5;

        int totalCalories = runningCalories + pushupCalories + plankCalories;

        System.out.println("Calories burned from running: " + runningCalories);
        System.out.println("Calories burned from push-ups: " + pushupCalories);
        System.out.println("Calories burned from planks: " + plankCalories);
        System.out.println("Total calories burned: " + totalCalories);

        sc.close();
    }
}
