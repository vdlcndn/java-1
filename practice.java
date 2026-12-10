// Kumbaga sa python ito yung sa user para maka type ng input sheshh.
// kaso need sa java ng mga nextInt() saka mahabang syntax shesh

import java.util.Scanner;

public class practice {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Combining two ages shsehs:");
        System.out.println(" 1st age: ");
            int age_1 = scan.nextInt();

        System.out.println(" 2nd age: ");
            int age_2 = scan.nextInt();

        int combined_age = age_1 + age_2;
        System.out.println(" The combined age is: " + combined_age);

        scan.close();
    }
}