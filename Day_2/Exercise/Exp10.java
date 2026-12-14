package Exercise;

import java.util.Scanner;

class StringAnalysis {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        System.out.println("Length = " + s.length());
        System.out.println("Uppercase = " + s.toUpperCase());
        System.out.println("Lowercase = " + s.toLowerCase());

        if (s.contains("Java")) {
            System.out.println("Contains Java");
        } else {
            System.out.println("Does not contain Java");
        }
    }
}
