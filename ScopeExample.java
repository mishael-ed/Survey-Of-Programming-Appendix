public class ScopeExample {
    public static void main(String[] args) {
        if (true) {
            int x = 10;
            System.out.println(x);
        }
        // System.out.println(x); // Compile-time error: x out of scope
    }
}

//In this example, the variable x exists only within the if block and is destroyed once the block ends.

