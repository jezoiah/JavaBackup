import java.util.Scanner;

public class SteakHouseTest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        SteakHouse s = new SteakHouse();
        int terminal;

        boolean isRunning = true;

        while (isRunning){
            System.out.println("Steak Menu: ");
            System.out.println("1) Beef Tenderloin - $11");
            System.out.println("2) Ribeye Steak - $26");
            System.out.println("3) Chuckeye Steak - $22");     
            System.out.println("4) Porterhouse Steak - $ ");     
            System.out.println("5) New York Strip Steak");
            System.out.println("6) Close Menu"); 


            System.out.print("Select a number: ");
            s.setSteak(terminal = input.nextInt());
            
        if (terminal == 1) {
            System.out.println("Steak Doneness:");
            System.out.println("1) Rare");
            System.out.println("2) Medium Rare");
            System.out.println("3) Medium");
            System.out.println("4) Well Done");

            System.out.print("Select a number: ");
            s.setDoneness(input.nextInt());
            s.checkSteak();
            s.checkDoneness();

        } else if (terminal == 2) {
            System.out.println("Steak Doneness:");
            System.out.println("1) Rare");
            System.out.println("2) Medium Rare");
            System.out.println("3) Medium");
            System.out.println("4) Well Done");

            System.out.print("Select a number: ");
            s.setDoneness(input.nextInt());
            s.checkSteak();
            s.checkDoneness();

        } else if (terminal == 3) {
            System.out.println("Steak Doneness:");
            System.out.println("1) Rare");
            System.out.println("2) Medium Rare");
            System.out.println("3) Medium");
            System.out.println("4) Well Done");

            System.out.print("Select a number: ");
            s.setDoneness(input.nextInt());
            s.checkSteak();
            s.checkDoneness();

        } else if (terminal == 4) {
            System.out.println("Steak Doneness:");
            System.out.println("1) Rare");
            System.out.println("2) Medium Rare");
            System.out.println("3) Medium");
            System.out.println("4) Well Done");

            System.out.print("Select a number: ");
            s.setDoneness(input.nextInt());
            s.checkSteak();
            s.checkDoneness();

        } else if (terminal==5) {
            System.out.println("Steak Doneness:");
            System.out.println("1) Rare");
            System.out.println("2) Medium Rare");
            System.out.println("3) Medium");
            System.out.println("4) Well Done");

            System.out.print("Select a number: ");
            s.setDoneness(input.nextInt());
            s.checkSteak();
            s.checkDoneness();

        } else if (terminal==6) {
            isRunning = false;

        } else {
            System.out.println("Invalid input!");

        }
    }
}