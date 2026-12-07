public class array{

    public static void main(String[] args) {

        int a = 2, b = 5;

        int size = b - a + 1;

        int mask = 0;

        // Step 1: Set bits
        for (int i = a; i <= b; i++) {

            if (i % 2 == 0 || i % 5 == 0) {

                mask = mask | (1 << (i - a));
            }
        }

        // Step 2: Check bits
        System.out.println("Multiples of 2 or 5:");

        for (int i = a; i <= b; i++) {

            if ((mask & (1 << (i - a))) != 0) {

                System.out.println(i);
            }
        }
    }
}