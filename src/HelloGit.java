public class HelloGit {

    public static void main(String[] args) {
        System.out.println("Hello World JavawithGit 1");

        greetUser("Monika");
        addNumbers(5, 10);
    }

    // Method to greet a user
    public static void greetUser(String name) {
        System.out.println("Welcome to Git practice, " + name + "!");
    }

    // Method to add two numbers
    public static void addNumbers(int a, int b) {
        int sum = a + b;
        System.out.println("Sum of " + a + " and " + b + " is: " + sum);
    }
}
