import java.util.Scanner;
public class w2ps1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String userName = scanner.nextLine(); // userName is the variable (identifier), input is the value
        System.out.print("Enter your age: ");
        int userAge = scanner.nextInt(); // userAge is the variable, input is the value
        System.out.println("\n--- User Information ---");
        System.out.println("Name: " + userName);
        System.out.println("Age: " + userAge);
        scanner.close();
    }
}