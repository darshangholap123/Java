package Exercise;

class MinMax {
    public static void main(String[] args) {

        int a[] = {10, 5, 30, 20, 15};

        int min = a[0];
        int max = a[0];

        for (int i = 1; i < 5; i++) {
            if (a[i] < min) {
                min = a[i];
            }

            if (a[i] > max) {
                max = a[i];
            }
        }

        System.out.println("Minimum = " + min);
        System.out.println("Maximum = " + max);
    }
}
