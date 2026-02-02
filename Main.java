import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("1. Add");
        System.out.println("2. Subtract");
        System.out.println("3. Multiply");
        System.out.println("4. Divide5");
        System.out.println("5. Exit");
        int choice;
        System.out.println("\nEnter your choice");
        choice = input.nextInt();

        if (choice == 5) {

        }
            System.out.println("Enter two num:");
            int num1 = input.nextInt();
            int num2 = input.nextInt();
            int result = 0 ;

            switch (choice) {
                case 1:
                    result = num1 + num2;
                    break;
                case 2:
                    result = num1 - num2;
                    break;
                case 3:
                    result = num1 * num2;
                    break;
                case 4:
                    result = num1 / num2;
                    break;

                default:
                    System.out.println("Wrong choice");
            }
            System.out.println("\nResult :" + result);

          input.close();

    }
}