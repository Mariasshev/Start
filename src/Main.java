import java.util.*;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        //Task 1
        //Given an integer, N, perform the following conditional actions:

        //If N is odd, print Weird
        //If N is even and in the inclusive range of 2 to 5, print Not Weird
        //If N is even and in the inclusive range of 6 to 29, print Weird
        //If N is even and greater than 20, print Not Weird
        //Complete the stub code provided in your editor to print whether or not N is weird.

        //Resolve

        int N = scanner.nextInt();
        scanner.skip("(\r\n|[\n\r\u2028\u2029\u0085])?");

        scanner.close();

        if(N % 2 != 0){
            System.out.println("Weird");
        } else if(N % 2 == 0 && N >= 2 && N <= 5){
            System.out.println("Not Weird");
        } else if(N % 2 == 0 && N >= 6 && N <= 20){
            System.out.println("Weird");
        } else if(N % 2 == 0 && N > 20){
            System.out.println("Not Weird");
        }


        //Task 2
        // Write the following code in the unlocked portion of your editor:

        // Create an array, , capable of holding  integers.
        // Modify the code in the loop so that it saves each sequential value
        // to its corresponding location in the array.
        // For example, the first value must be stored in , the second value must be stored in , and so on.


        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int[]a = new int[n];

        for(int i  = 0; i < n; i++){
            a[i] =  scan.nextInt();
        }

        scan.close();

        for (int i = 0; i < a.length; i++) {
            System.out.println(a[i]);
        }


    }

}
