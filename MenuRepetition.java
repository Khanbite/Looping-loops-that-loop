import java.util.Scanner;

public class MenuRepetition {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Hello, welcome to the menu!");
        System.out.println("|Say Hello| (Enter 1)");
        System.out.println("|Favorite color| (Enter 2)");
        System.out.println("|Exit the menu| (Enter 3)");
        System.out.println("What do you want to do?: ");
        int userNum = input.nextInt();

        do {
            if (userNum == 1) {
                System.out.println("Hi!!!");
            } else if (userNum == 2) {
                System.out.println("My favorite color is red");
            }
            System.out.println("What do you want to do?: ");
            userNum = input.nextInt();
        } while (userNum != 3); //when user enters 3, loop finishes
    }
}
