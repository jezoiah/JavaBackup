import java.util.Scanner;

public class SteakHouse {
    private int steak;
    private int doneness;
    private boolean running = true;

    public void setSteak(int s) {
        steak = s;
    }

    public void setDoneness(int d) {
        doneness = d;
    }

    public boolean isRunning() {
        return running;
    }

    public void pause(Scanner input) {
        System.out.print("\nPress Enter to Continue... ");
        input.nextLine();
        input.nextLine();
    }

    public void checkDoneness(){
      if (doneness == 1) {
          System.out.println("Selected Doneness : Rare");
      } else if (doneness == 2) {
          System.out.println("Selected Doneness : Medium Rare");
      } else if (doneness == 3) {
          System.out.println("Selected Doneness : Medium");
      } else if (doneness == 4) {
          System.out.println("Selected Doneness : Well Done");
      } else {
          System.out.print("Didn't select an existing item!");
      }
    }

    public void checkSteak(){
      if (steak == 1) {
          System.out.println("Selected Steak : Beef Tenderloin");
      } else if (steak == 2) {
          System.out.println("Selected Steak : Ribeye Steak");
      } else if (steak == 3) {
          System.out.println("Selected Steak : Chuckeye Steak");
      } else if (steak == 4) {
          System.out.println("Selected Steak : Porterhouse Steak");
      } else if (steak == 5) {
          System.out.println("Selected Steak : New York Strip Steak");
      } else if (steak == 6) {
          System.out.println("\nThank you and come again!\n");
          this.running = false;

      } else {
        System.out.println("Didn't select an existing item!");
      }
    }
}