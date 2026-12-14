import java.util.Scanner;

public class KilometresConversion {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter distance in kilometres: ");
        double km = sc.nextDouble();

        double metres = km * 1000;
        double centimetres = km * 100000;

        System.out.println("Distance in metres = " + metres);
        System.out.println("Distance in centimetres = " + centimetres);

        sc.close();
    }
}