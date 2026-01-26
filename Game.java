import java.util.Locale;
import java.util.Scanner;

public class Game {
    
    private final Scanner scanner = new Scanner(System.in);

    public void GameStart() {
        while (true) {
            System.out.println();
            System.out.println("---------------Welcome to Dark Arena!---------------");
            System.out.println("-----------------Chose an option :------------------");
            System.out.println("1: Load a saved game");
            System.out.println("2: Start a new Game");
            System.out.println("3: Exit the game :(");
            int choice = scanner.nextInt();// Consume the newline left in the buffer
            switch(choice){
                case 1:
                    System.out.println("Sorry, not yet implemented!");
                    break;
                case 2:
                    startNewGame();
                case 3:

                default:
                    System.out.println("Choose a valid option, please!");
            }
        }
    }

    public void startNewGame() {
        System.out.println("Be aware! You will LOSE any previously saved data if you start a New Game!");
        System.out.println("Do you wish to continue? Yes or No");
        String resp = scanner.nextLine().trim().toLowerCase();
        if (resp.equals("yes")) {
            CharacterCreate();
        } else if (resp.equals("no")) {
            GameStart();
        } else {
            System.out.println("Type YES or NO! Dont be a dumbo");
        }
    }

    public void CharacterCreate() {
        while (true) {
            scanner.nextLine();
            System.out.println("Welcome new player!");
            System.out.println("Choose your name:");
            String name = scanner.nextLine();
            System.out.println("Choose your starting Fighter");
            System.out.println("1: Pyro Butcher");
            System.out.println("2: Drowning Whip");
            System.out.println("3: Rotbloom");
            int monster = scanner.nextInt();
            System.out.println("Are you sure? YES or NO");
            String resp = scanner.nextLine().trim().toLowerCase();
            scanner.nextLine();
            if (resp.equals("yes")) {
                // THIS IS WHERE I HAVE STOPPED
            } else if (resp.equals("no")) {
                GameStart();
            } else {
                System.out.println("Type YES or NO! Don't be dumb");
            }
        }
    }

    public void MenuPrincipal(Player player) {
        while(true){
            
        }
    }

}
