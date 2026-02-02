import java.util.Scanner;

public class Mage {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("THE OPTIONS ARE :\n ");

        System.out.println("\nSay Hello ");
        System.out.println("Show Current Year ");
        System.out.println("Exit ");
        String choice = " ";
        do {
            System.out.println("Chose a collect word : " );
            System.out.println("Enter Exist as a correct choise");
             choice = input.nextLine();
        } while (!choice.equals("Exit"));

        System.out.println("Enter you choice : " + choice);


        input.close();
    }
}
