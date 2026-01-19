import java.util.Scanner;

public class SteakHouseTest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        SteakHouse s = new SteakHouse();

        while (s.isRunning()){
            System.out.println("\n=== SteakHouse Menu ===");
            System.out.println("1) Beef Tenderloin - $11");
            System.out.println("2) Ribeye Steak - $26");
            System.out.println("3) Chuckeye Steak - $22");     
            System.out.println("4) Porterhouse Steak - $62");     
            System.out.println("5) New York Strip Steak - $17");
            System.out.println("6) Close Menu");

            System.out.print("\nSelect a number: ");
            int steakChoice = input.nextInt();
            s.setSteak(steakChoice);

            if (steakChoice == 6) {
                System.out.println("\nThank you and come again!\n");
                break;
            }

            if (steakChoice != 6) {
                System.out.println("\n=== Steak Doneness ===");
                System.out.println("1) Rare");
                System.out.println("2) Medium Rare");
                System.out.println("3) Medium");
                System.out.println("4) Well Done");

                System.out.print("\nSelect a number: ");
                s.setDoneness(input.nextInt());
                s.checkSteak();
                s.checkDoneness();
                s.pause(input);
            }
        }
    }
}