import java.util.Scanner;

public class WorkshopRegistration
{
    public static void main(String[] args)
    {
        try (Scanner sc = new Scanner(System.in)) {
            String name;
            char early, choice = 0;
            int seats, category;
            double rate, subtotal;
            double earlyDiscount, groupDiscount;
            double taxableAmount, gst, finalAmount;
            do
            {
                System.out.println("\n===== WORKSHOP REGISTRATION =====");
                
                // Input participant name
                System.out.print("Enter participant name: ");
                name = sc.nextLine();
                
                if (name.trim().isEmpty())
                {
                    System.out.println("Invalid name!");
                    continue;
                }
                
                // Input seats
                System.out.print("Enter number of seats (1-20): ");
                seats = sc.nextInt();
                
                if (seats < 1 || seats > 20)
                {
                    System.out.println("Invalid seat count!");
                    sc.nextLine();
                    continue;
                }
                
                // Input category
                System.out.println("1. Student");
                System.out.println("2. Professional");
                System.out.print("Enter ticket category: ");
                category = sc.nextInt();
                
                switch (category)
                {
                    case 1 -> rate = 1200;
                    
                    case 2 -> rate = 2000;
                    
                    default -> {
                        System.out.println("Invalid category!");
                        sc.nextLine();
                        continue;
                    }
                }
                
                // Early bird status
                System.out.print("Early bird registration? (Y/N): ");
                early = sc.next().charAt(0);
                
                if (early != 'Y' && early != 'y' &&
                        early != 'N' && early != 'n')
                {
                    System.out.println("Invalid Y/N value!");
                    sc.nextLine();
                    continue;
                }
                
                // Calculate subtotal
                subtotal = seats * rate;
                
                // Early bird discount
                earlyDiscount = 0;
                
                if (early == 'Y' || early == 'y')
                {
                    earlyDiscount = subtotal * 0.10;
                }
                
                // Group discount
                groupDiscount = 0;
                
                if (seats >= 5)
                {
                    groupDiscount =
                            (subtotal - earlyDiscount) * 0.05;
                }
                
                // Taxable amount
                taxableAmount = subtotal -
                        earlyDiscount -
                        groupDiscount;
                
                // GST calculation
                gst = taxableAmount * 0.18;
                
                // Final amount
                finalAmount = taxableAmount + gst;
                
                // Print invoice
                System.out.println("\n======= WORKSHOP INVOICE =======");
                
                System.out.println("Participant Name : " + name);
                
                if (category == 1)
                    System.out.println("Category         : Student");
                else
                    System.out.println("Category         : Professional");
                
                System.out.println("Number of Seats  : " + seats);
                
                System.out.printf("Subtotal         : Rs. %.2f%n", subtotal);
                System.out.printf("Early Discount   : Rs. %.2f%n", earlyDiscount);
                System.out.printf("Group Discount   : Rs. %.2f%n", groupDiscount);
                System.out.printf("Taxable Amount   : Rs. %.2f%n", taxableAmount);
                System.out.printf("GST (18%%)        : Rs. %.2f%n", gst);
                System.out.println("--------------------------------");
                
                System.out.printf("Final Payable    : Rs. %.2f%n", finalAmount);
                
                System.out.println("================================");
                
                // Continue registration
                System.out.print("\nAnother registration? (Y/N): ");
                choice = sc.next().charAt(0);
                sc.nextLine();
                
            } while (choice == 'Y' || choice == 'y');
            System.out.println("\nThank you for registration!");
        }
    }
}