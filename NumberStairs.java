public class NumberStairs {
    public static void main(String[] args) {
        int i; //initialize i
        for (i = 1; i < 11; i++) { //outer loop counts for the rows
            int j; //initialize j
            for (j = 1; j < i+1; j++) { //inner loop does 1 up to i
                System.out.print(j);
            }
            System.out.println(); //moves to next line
        }
    }
}
