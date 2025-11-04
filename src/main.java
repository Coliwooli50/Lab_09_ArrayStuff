import java.util.Random;
import java.util.Scanner;

public class main {

    public static double getAverage(int values[]) {
        int sum = 0;
        for (int i = 0; i < values.length; i++) {
            sum+= values[i];
        }
        return sum/values.length;
    }
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        Random rand = new Random();
        int[] dataPoints = new int[100];
        int sum = 0;
        int count = 0;
        int secondVal = 0;
        int position = 0;
        int min = dataPoints[0];
        int max = dataPoints[0];

        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rand.nextInt(100) + 1;
        }
        for (int i = 0; i < dataPoints.length; i++) {
            if (i == dataPoints.length - 1) {
                System.out.print(dataPoints[i]);
            } else {
                System.out.print(dataPoints[i] + " | ");
            }
        }
        for (int i = 0; i < dataPoints.length; i++) {
            sum += dataPoints[i];
        }
        double average = (double) sum / dataPoints.length;
        System.out.println();
        System.out.println("The average of the random array dataPoints is : " + average);

        int userValue = Safeinput.getRangedInt(in, "Enter an integer between 1 and 100", 1, 100);
        System.out.println("You entered: " + userValue);

        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == userValue) {
                count++;
            }
        }
        if (count > 1 || count == 0) {
            System.out.println("Your integer (" + userValue + ") appeared: " + count + " times in the array");
        }
        else{
            System.out.println("Your integer (" + userValue + ") appeared: " + count + " time in the array");
        }

        int secondValue = Safeinput.getRangedInt(in, "Enter an integer between 1 and 100", 1, 100);
        System.out.println("You entered: " + secondValue);

        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == secondValue) {
                position = i;
                break;
            }
        }
        if (position != 0) {
            System.out.println("The value "+ secondValue + " was found at array index " + position + ".");
        } else {
            System.out.println("The value " + secondValue + " was not found in the array.");
        }

        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] > max) {
                max = dataPoints[i];
            }
            if (dataPoints[i] < min) {
                min = dataPoints[i];
            }
        }
        System.out.println("The greatest integer is: " + max);
        System.out.println("The smallest integer is: " + min);
            }
        }

