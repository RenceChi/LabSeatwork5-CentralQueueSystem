import java.util.Scanner;

public class PagIbigSystem {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        CentralQueue queue = CentralQueue.getInstance();

        while (true) {
            System.out.println("\nPag-ibig Centralized Queuing System ");
            System.out.println("1. Serve next (Help Desk 1)");
            System.out.println("2. Serve next (Help Desk 2)");
            System.out.println("3. Serve next (Help Desk 3)");
            System.out.println("4. Show current queue number");
            System.out.println("5. Reset queue");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            int choice = scan.nextInt();

            switch (choice) {
                case 1 -> System.out.println("Help Desk 1 serving queue number: " + queue.getNextNumber());
                case 2 -> System.out.println("Help Desk 2 serving queue number: " + queue.getNextNumber());
                case 3 -> System.out.println("Help Desk 3 serving queue number: " + queue.getNextNumber());
                case 4 -> System.out.println("Current queue number: " + queue.getCurrentNumber());
                case 5 -> {
                    System.out.print("Enter new starting number: ");
                    int reset = scan.nextInt();
                    queue.resetNumber(reset);
                }
                case 6 -> {
                    System.out.println("System exited.");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
