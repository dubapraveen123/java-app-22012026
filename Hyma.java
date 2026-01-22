import java.util.Scanner;
class Hyma {
    public static void main (String[] args) {
        Scanner Scanner = new Scanner(System.in);
        System.out.println("Enter Your Name:");
        String name = Scanner.next();
        System.out.println("Enter Your Age:");
        int age = Scanner.nextInt();
        System.out.println("Your name is " + name);
        System.out.println("Your age is " + age);
    }
}
