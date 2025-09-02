import java.util.Scanner;

public class w2cs1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Create Scanner object
        // Integer literal (Fixed number of students)
        //不一定要命名为scanner，任意名字只要是Scanner类均可

        System.out.print("Enter Name of Employee: ");
        String employeeName = scanner.nextLine();
        System.out.print("Enter Age of Employee: ");
        int employeeAge = scanner.nextInt();
        System.out.print("Enter Salary of Employee: ");
        float employeeSalary = scanner.nextFloat();
        final String COMPANY_NAME = "APPLE";

        System.out.println("Name of Emploee: " + COMPANY_NAME);
        System.out.println("Name of Employee: " + employeeName);
        System.out.println("Age of Employee" + employeeAge);
        System.out.printf("alary of Employee：%.2f %n", employeeSalary);
        System.out.println("This submission belongs to 550130363, PengCheng Liu" );
        scanner.close(); // Close scanner


    }
}


