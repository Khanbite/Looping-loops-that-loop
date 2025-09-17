import java.util.Scanner;

public class RightAlignedStairs {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a single character: ");
        char userChar = scanner.next().charAt(0);

        System.out.print("Enter an integer: ");
        int userNum = input.nextInt();

        int i;
        for (i = 1; i <= userNum; i++) { //same as the number stairs
            int x;
            for (x = 1; x <= (userNum - i); x++) { //need to put spaces BEFORE the chars so if userNum 5, then the first row is 5 - 1 because 1 char. Then 5 - 2, 5 - 3, so on
                System.out.print(" ");
            }
            int j;
            for (j = 1; j <= i; j++) { //same as number stairs
                System.out.print(userChar);
            }

            System.out.println();
        }
    }
}
