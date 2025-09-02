import java.util.Scanner; // Import Scanner for user input
// Java program to demonstrate literals and variables
//从控制台或输入源读取用户输入的数据
public class w2ps2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Create Scanner object
        // Integer literal (Fixed number of students)
        //不一定要命名为scanner，任意名字只要是Scanner类均可
        int students = 50;
// Floating-point literal (Price of a book)
        System.out.print("Enter book price: ");
        //print与println区别在于换行，1/ln自动换行，2/无输入，ln输出空行，print报错
        float bookPrice = scanner.nextFloat();
        // User input for book price
// Character literal (Grade)
        //不吸收换行符，下次读取可能读取到空字符串
        System.out.print("Enter grade (A, B, C, etc.): ");
        char grade = scanner.next().charAt(0); // Read single character input
// String literal (Student name)
        scanner.nextLine(); // Consume the newline character left after char input
        //吸收换行符
        System.out.print("Enter student name: ");
        String studentName = scanner.nextLine(); // User input for name
// Display the values
        System.out.println("\n--- Student Information ---");
        System.out.println("Number of Students: " + students);
        System.out.println("Book Price: $" + bookPrice);
        System.out.println("Grade: " + grade);
        System.out.println("Student Name: " + studentName);
        System.out.println("This submission belongs to 550130363, PengCheng Liu" );
        scanner.close(); // Close scanner
    }
}

