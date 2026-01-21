import java.util.Locale;
import java.util.Scanner;

public class Game {
    
    private final Scanner scanner = new Scanner(System.in);

    public void GameStart() {
        System.out.println();
        System.out.println("---------------Welcome to Dark Arena!---------------");
        System.out.println("-----------------Chose an option :------------------");
        System.out.println("1: Load a saved game");
        System.out.println("2: Start a new Game");
        System.out.println("3: Exit the game :(");
        System.out.println("4: Report a bug");
        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume the newline left in the buffer
        switch(choice){
            case 1:
                System.out.println("Sorry, not yet implemented!");
            case 2:
                startNewGame();
            case 3:
                break;
            case 4:
                EasterEgg();
            default:
                System.out.println("Choose a valid option, please!");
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
        scanner.nextLine();
        System.out.println("Welcome new player!");
        System.out.println("Choose your name:");
        String name = scanner.nextLine();
        System.out.println("Choose your starting Fighter");
        System.out.println("1: Pyro Butcher");
        System.out.println("2: Drowning Whip");
        System.out.println("3: Rotbloom");
        int monster = scanner.nextInt();
        System.out.println("Are you sure?");
        String resp = scanner.nextLine().trim().toLowerCase();
        if (resp.equals("yes")) {
            CharacterCreate();
        } else if (resp.equals("no")) {
            GameStart();
        } else {
            System.out.println("Type YES or NO! Don't be dumb");
        }
    }

    public void MenuPrincipal() {
        while(true){

        }
    }

    public void EasterEgg(){
        System.out.println("Really? You found one? And you wanna report it?");
        if (scanner.next().trim().toLowerCase().equals("yes")) {
            System.out.println("No shit? You serious? How about I show you all the fucks I give?");
            if (scanner.next().trim().toLowerCase().equals("yes") || scanner.next().trim().toLowerCase().equals("ok")) {

            }
        } else if (scanner.next().trim().toLowerCase().equals("no")) {

        } else {
            System.out.println("What the fuck is that supposed to mean? Is that you writing or a rabid monkey?");

        }
    }
}
