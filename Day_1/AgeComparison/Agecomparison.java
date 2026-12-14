import java.util.Scanner;

public class AgeComparison {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first person's age: ");
        int age1 = sc.nextInt();

        System.out.print("Enter second person's age: ");
        int age2 = sc.nextInt();

        System.out.println("First age is greater: " + (age1 > age2));
        System.out.println("First age is smaller: " + (age1 < age2));
        System.out.println("Both ages are equal: " + (age1 == age2));
        System.out.println("Both ages are different: " + (age1 != age2));
        System.out.println("First age is greater or equal: " + (age1 >= age2));
        System.out.println("First age is smaller or equal: " + (age1 <= age2));

        sc.close();
    }
}