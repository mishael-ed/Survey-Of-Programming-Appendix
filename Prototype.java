public class Prototype {
    public class ScopePrototype {
    public static void main(String[] args) {

        if (true) {
            int x = 10;
            System.out.println("Inside block: " + x);
        }

        
        System.out.println("Outside block: " + x);
    }
}
}
