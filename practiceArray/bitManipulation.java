public class bitManipulation {

    public static void main(String[] args) {

        int a = 2, b = 10;

        int mask = 0;

        // Set bits
        for (int i = a; i <= b; i++) {

            if (i % 2 == 0 || i % 5 == 0) {
                mask = mask | (1 << (i - a));
            }
        }

        // Check bits
        System.out.println("MULTIPLES of 2 and 5:");

        for (int i = a; i <= b; i++) {

            if ((mask & (1 << (i - a))) != 0) {
                System.out.print(i + " ");
            }
        }
    }
}