package Exercise;


import java.util.Scanner;

class Search {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a[] = {10, 20, 30, 40, 50};

        System.out.print("Enter number to search: ");
        int n = sc.nextInt();

        int found = -1;

        for (int i = 0; i < 5; i++) {
            if (a[i] == n) {
                found = i;
                break;
            }
        }

        if (found != -1) {
            System.out.println("Element found at index " + found);
        } else {
            System.out.println("Element not found");
        }
    }
}