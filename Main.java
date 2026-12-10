import java.util.Scanner;
/** this is the main class it runs the program */

public class Main {
    
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);
        GameLibrary library = new GameLibrary("My Library");
        
        
        for (Game g : LibraryData.getSampleGames()) {
            library.addGame(g);
        }
        
        int choice = 0;
        
        while (choice != 4) {
            System.out.println(" Game Library Menu ");
            System.out.println("1. List all games");
            System.out.println("2. Log a game session");
            System.out.println("3. View game sessions");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            
            choice = userInput.nextInt();
            userInput.nextLine(); 
            
            if (choice == 1) {
                for (Game g : library.listGames()) {
                    System.out.println(g);
                }
            } else if (choice == 2) {
                System.out.print("Enter game name: ");
                String name = userInput.nextLine();
                System.out.print("Enter start time: ");
                String time = userInput.nextLine();
                System.out.print("Enter minutes played: ");
                int mins = userInput.nextInt();
                userInput.nextLine();
                
                GameSession session = new GameSession(library, name, time, mins);
                library.addSession(session);
                System.out.println("Session added!");
            } else if (choice == 3) {
                for (GameSession s : library.getSessions()) {
                    System.out.println(s);
                }
            } else if (choice == 4) {
                System.out.println("Goodbye!");
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }
}
