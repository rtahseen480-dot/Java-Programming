package recursion1;

public class Recursion {

    static void print(int n) {

        if (n == 0) {  // Base Condition
            return;
        }

        System.out.println(n);

        print(n - 1);  // Recursive Call
    }

    public static void main(String[] args) {
        print(5);
    }
}
