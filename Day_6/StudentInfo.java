import java.util.Scanner;

public class StudentInfo {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Student name: ");
       String name = scanner.nextLine();

        System.out.print("Enter Roll No:");
        int rollNo= scanner.nextInt();

        System.out.print("Enter Marks:");
        double marks = scanner.nextDouble();

        System.out.println("Name:"+ name);
        System.out.println("RollNo:"+ rollNo);
        System.out.println("Marks:"+ marks);

        scanner.close();
}
}