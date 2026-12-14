import java.util.Scanner;

public class StudentMarks {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter marks of Subject 1: ");
            int s1 = sc.nextInt();
            
            System.out.print("Enter marks of Subject 2: ");
            int s2 = sc.nextInt();
            
            System.out.print("Enter marks of Subject 3: ");
            int s3 = sc.nextInt();
            
            System.out.print("Enter marks of Subject 4: ");
            int s4 = sc.nextInt();
            
            System.out.print("Enter marks of Subject 5: ");
            int s5 = sc.nextInt();
            
            System.out.print("Enter marks of Subject 6: ");
            int s6 = sc.nextInt();
            
            int total = s1 + s2 + s3 + s4 + s5 + s6;
            
            double percentage = (total / 600.0) * 100;
            
            System.out.println("Total Marks = " + total);
            System.out.println("Percentage = " + percentage + "%");
        }
    }
}