import java.util.Scanner;

public class UserInputDemo {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
       String name = scanner.nextLine();

        System.out.print("Enter age:");
        int age= scanner.nextInt();

        System.out.print("Enter percentage:");
        double percentage = scanner.nextDouble();

        System.out.println("Name:"+ name);
        System.out.println("Age:"+ age);
        System.out.println("Percentage:"+ percentage);

        scanner.close();
}
}


