import java.util.Scanner;

public class SentinelSumCalc {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter an integer: ");
        int userNum = input.nextInt();

        int sum = 0; // initializes the counter for the sum
        while (userNum != 0) {
            sum += userNum; //adds each user input to the sum for every iteration

            System.out.println("Enter an integer: ");
            userNum = input.nextInt();
        }

        System.out.println("The sum is: " + sum);
    }
}
