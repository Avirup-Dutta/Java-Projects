import java.util.Scanner;
import java.util.Random;

public class Main{
    static double balance = 100.00;

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("****************************");
        System.out.println("Welcome to the Slot Machine!");
        System.out.println("****************************");

        String[] slots = {"🍒", "🍋", "🔔", "💎", "7️⃣"};

        System.out.println("These are the options: ");
        for(String slot : slots) System.out.print(slot + " ");
        System.out.println();

        System.out.printf("Your current balance is: %.2f.\n", balance);
        System.out.println("Do you want to play the game?");
        String choice = scanner.nextLine();

        if(choice.equalsIgnoreCase("no")){
            System.out.print("Hope to see you soon, sir.");
            System.exit(0);
        }

        while(balance > 0){
             int slot1 = random.nextInt(0, 5);
             int slot2 = random.nextInt(0, 5);
             int slot3 = random.nextInt(0, 5);

             System.out.println("How much do you want to bet: ");
             double bet = scanner.nextDouble();
             scanner.nextLine();
             balance -= bet;

             System.out.println("Spinning....");
             printSlots(slots[slot1], slots[slot2], slots[slot3]);

            if(slots[slot1].equals(slots[slot2]) && slots[slot2].equals(slots[slot3])){
                 threeMatch(slots[slot1], bet);
             }
             else if(slots[slot1].equals(slots[slot2])) {
                twoMatch(slots[slot1], bet);
            }
             else System.out.print("You lose!\n");

             System.out.printf("Your current balance is: %.2f.\n", balance);
             System.out.println("Do you wish to continue to play the game?");
             choice = scanner.nextLine();

             if(choice.equalsIgnoreCase("no")) break;
        }

        boolean loan = (balance < 0) ? true : false;
        if(loan) System.out.print("You are indebted to us! When will you pay our loans?");
        else System.out.print("Hope to see you soon, sir.");

        scanner.close();
    }

    static void printSlots(String s1, String s2, String s3){
        System.out.println("*************");
        System.out.println(s1 + " | " + s2 + " | " + s3);
        System.out.println("*************");
    }

    static void threeMatch(String slot, double bet){
        switch(slot){
            case "🍒" -> {
                System.out.println("CHERRY BOMB!");
                balance += (bet * 5);
            }
            case "🍋" -> {
                System.out.println("ZESTY WIN!");
                balance += (bet * 10);
            }
            case "🔔" -> {
                System.out.println("LIBERTY BELLS!");
                balance += (bet * 20);
            }
            case "💎" -> {
                System.out.println("DIAMOND FEVER!");
                balance += (bet * 50);
            }
            case "7️⃣" -> {
                System.out.println("JACKPOT!");
                balance += (bet * 100);
            }
        }
    }

    static void twoMatch(String slot, double bet){
        switch(slot){
            case "🍒" -> {
                System.out.println("CHERRY PAIR!");
                balance += bet;
            }
            case "🍋" -> {
                System.out.println("LEMON LINE!");
                balance += (bet * 2);
            }
            case "🔔" -> {
                System.out.println("RING-IN!");
                balance += (bet * 3);
            }
            case "💎" -> {
                System.out.println("SHIMMER PAIR!");
                balance += (bet * 5);
            }
            case "7️⃣" -> {
                System.out.println("LUCKY START!");
                balance += (bet * 10);
            }
        }
    }
}
