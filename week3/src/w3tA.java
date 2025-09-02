import java.util.Scanner;
public class w3tA {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("input integer:");
        int a = scanner.nextInt();
        if(a>0){
            System.out.println("a is positive");
        } else if(a< 0){
            System.out.println("a is negative");
        } else {
            System.out.println("a is Zero");
        }
        scanner.close();

    }
}
