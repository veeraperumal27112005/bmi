import java.util.Scanner;

public class BMICalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("BMI Calculator");
        System.out.println("--------------");
        
        // Get weight input
        System.out.print("Enter your weight (in kilograms): ");
        double weight = scanner.nextDouble();
        
        // Get height input
        System.out.print("Enter your height (in meters): ");
        double height = scanner.nextDouble();
        
        // Calculate BMI
        double bmi = calculateBMI(weight, height);
        
        // Display BMI
        System.out.printf("\nYour BMI is: %.1f%n", bmi);
        System.out.println("Category: " + getBMICategory(bmi));
        
        scanner.close();
    }
    
    public static double calculateBMI(double weight, double height) {
        return weight / (height * height);
    }
    
    public static String getBMICategory(double bmi) {
        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi < 25) {
            return "Normal weight";
        } else if (bmi < 30) {
            return "Overweight";
        } else {
            return "Obese";
        }
    }
}