package Exercise;

class ArraySum {
    public static void main(String[] args) {

        int a[] = {10, 20, 30, 40, 50};

        int sum = 0;

        for (int i = 0; i < 5; i++) {
            sum = sum + a[i];
        }

        double avg = sum / 5.0;

        System.out.println("Sum = " + sum);
        System.out.println("Average = " + avg);
    }
}