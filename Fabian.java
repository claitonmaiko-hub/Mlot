import java.util.Scanner;

public class Fabian {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter a number : ");
        int number = input.nextInt();
        for (int i = 1; i <= number; i++) {
            if(i % 7 == 0){
                break;
            }
            System.out.println("the numbers are :" + i);
        }


        input.close();
    }
}
