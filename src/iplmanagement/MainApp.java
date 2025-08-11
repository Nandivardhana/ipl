package iplmanagement;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PlayerView view = new PlayerView();
        PlayerController controller = new PlayerController(view);

        while (true) {
            System.out.println("\n=== IPL Player Management System ===");
            System.out.println("1. Add Player");
            System.out.println("2. Update Player Stats");
            System.out.println("3. Display All Players");
            System.out.println("4. Display Top Scorer");
            System.out.println("5. Display Top Wicket Taker");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Player ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Team: ");
                    String team = sc.nextLine();
                    System.out.print("Enter Role: ");
                    String role = sc.nextLine();
                    System.out.print("Enter Runs: ");
                    int runs = sc.nextInt();
                    System.out.print("Enter Wickets: ");
                    int wickets = sc.nextInt();

                    controller.addPlayer(new Player(id, name, team, role, runs, wickets));
                    System.out.println("✅ Player added successfully!");
                    break;

                case 2:
                    System.out.print("Enter Player ID to update: ");
                    int updateId = sc.nextInt();
                    System.out.print("Enter New Runs: ");
                    int newRuns = sc.nextInt();
                    System.out.print("Enter New Wickets: ");
                    int newWickets = sc.nextInt();

                    controller.updatePlayerStats(updateId, newRuns, newWickets);
                    System.out.println("✅ Player stats updated!");
                    break;

                case 3:
                    controller.displayAllPlayers();
                    break;

                case 4:
                    controller.displayTopScorer();
                    break;

                case 5:
                    controller.displayTopWicketTaker();
                    break;

                case 6:
                    System.out.println("Exiting... Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("❌ Invalid choice! Please try again.");
                    break;
            } // end switch
        } // end while
    } // end main
} // end class
