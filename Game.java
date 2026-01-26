import java.io.IOException;
import java.util.InputMismatchException;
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
            System.out.println("3: Exit the game :(\n");
            try {
                int choice = scanner.nextInt();// Consume the newline left in the buffer
                switch(choice){
                    case 1:
                        try {
                            Player loaded = SaveSystem.loadGame();
                            System.out.println("Welcome back, " + loaded.name + "!");
                            MenuPrincipal(loaded);
                        } catch (IOException e) {
                            System.out.println("No save file found!");
                        }
                        break;
                    case 2:
                        startNewGame();
                        break;
                    case 3:
                        System.exit(0);
                    default:
                        System.out.println("Choose a valid option, please!\n");
                        break;
                }
            } catch (InputMismatchException e) {
                scanner.nextLine(); // Clear the invalid input from buffer
                System.out.println("Please enter a number!\n");
            }
        }
    }

    public void startNewGame() {
        System.out.println("\nBe aware! You will LOSE any previously saved data if you start a New Game!");
        System.out.println("Do you wish to continue? Yes or No");
        System.out.println("1: YES");
        System.out.println("2: NO");
        try {
            int resp = scanner.nextInt();
            switch (resp) {
                case 1:
                    CharacterCreate();
                    break;
                case 2:
                    GameStart();
                    break;
                default:
                    GameStart();
                    break;
            }
        } catch (InputMismatchException e) {
            System.out.println("Please enter a number!\n");
            startNewGame();
        }
    }

    public void CharacterCreate() {
        while (true) {
            scanner.nextLine();
            System.out.println("\nWelcome new player!");
            System.out.println("Choose your name:");
            String name = scanner.nextLine();
            System.out.println("\nChoose your starting Fighter");
            System.out.println("1: Pyro Butcher");
            System.out.println("2: Drowning Whip");
            System.out.println("3: Rotbloom");
            int monster = scanner.nextInt();
            System.out.println("Are you sure? YES(1) or NO(2)");
            try {
                int resp = scanner.nextInt();
                switch (resp) {
                    case 1:
                        Player player = new Player();
                        player.name = name;
                        player.gold = 100;
                        player.potionAmount = 5;
                        player.bestiary = new Bestiary(10);
                        player.activeBeast = 0;
                        // Add the starting beast
                        Beast startingBeast;
                        switch(monster) {
                            case 1:
                                startingBeast = new FireType("Pyro Butcher", "Fire", 50, 10);
                                player.bestiary.addBeast(startingBeast);
                                break;
                            case 2:
                                startingBeast = new WaterType("Drowning Whip", "Water", 55, 8);
                                player.bestiary.addBeast(startingBeast);
                                break;
                            case 3:
                                startingBeast = new PlantType("Rotbloom", "Plant", 45, 12);
                                player.bestiary.addBeast(startingBeast);
                                break;
                            case 69: 
                                Beast startingBeast1 = new FireType("Pyro Butcher", "Fire", 50, 10);
                                Beast startingBeast2 = new WaterType("Drowning Whip", "Water", 55, 8);
                                Beast startingBeast3 = new PlantType("Rotbloom", "Plant", 45, 12);
                                player.bestiary.addBeast(startingBeast1);
                                player.bestiary.addBeast(startingBeast2);
                                player.bestiary.addBeast(startingBeast3);
                                break;
                            default:
                                startingBeast = new FireType("Pyro Butcher", "Fire", 50, 10);
                                player.bestiary.addBeast(startingBeast);
                                break;
                        }
                        MenuPrincipal(player);
                        break;
                    case 2:
                        GameStart();
                        break;
                    default:
                        System.out.println("Type 1 for YES and 2 for NO");
                }
            } catch (InputMismatchException e) {
                System.out.println("Please enter a number!\n");
                CharacterCreate();
            }
        }
    }

    public void ExitMenu(Player player) {
        System.out.println("1: Save and Exit");
        System.out.println("2: Exit without Saving");
        System.out.println("3: Cancel");
        try {
            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    try {
                        SaveSystem.saveGame(player);
                        System.out.println("Game Saved! See ya!");
                        System.exit(0);
                    } catch (IOException e) {
                        System.out.println("An error occured while saving: " + e.getMessage());
                    }
                    break;
                case 2:
                    System.out.println("Are you sure?");
                    System.out.println("1: YES");
                    System.out.println("2: NO");
                    int resp = scanner.nextInt();
                    if (resp == 1){
                        System.exit(0);
                    } else {
                        ExitMenu(player);
                    }
                    break;
                case 3 :
                    MenuPrincipal(player);
                    break;
                default:
                    MenuPrincipal(player);
                    break; 
            }
        } catch (InputMismatchException e) {
            System.out.println("Please enter a number!");
            ExitMenu(player);
        }
    }

    public void ManageBestiary(Player player){
        player.bestiary.listBeasts();
        while (true) { 
            System.out.println("\n1: Delete a Beast");
            System.out.println("2: Go back\n");
            try {
                int choice = scanner.nextInt();
                switch(choice){
                    case 1:
                        System.out.println("Which one do you want to delete?");
                        player.bestiary.listBeasts();
                        try {
                            int resp = scanner.nextInt();
                            player.bestiary.removeBeast(resp-1);
                        } catch (InputMismatchException e) {
                            System.out.println("Error saving: " + e.getMessage());
                        }
                    case 2:
                        return;
                    default:
                        return;
                }
            } catch (InputMismatchException e) {
                System.out.println("Error saving: " + e.getMessage());
            }
        }
    }
    
    public void MerchantsShop(Player player){
        while (true) {
            System.out.println("\nYou have "+ player.potionAmount + " potions");
            System.out.println("You have " + player.gold + " Gold");
            System.out.println("\n1: Buy a potion?");
            System.out.println("2: Go back");
            try {
                int choice = scanner.nextInt();
                if (choice == 1){
                    if (player.gold >= 10){
                        player.potionAmount += 1;
                        player.gold -= 10;
                    }
                } else {
                    System.out.println("You're too poor, fuck off.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Please enter a number!\n");
            }
        }
    }

    public void MenuPrincipal(Player player) {
        while(true){
            System.out.println("\n1: Go to the ARENA!");
            System.out.println("2: Manage bestiary");
            System.out.println("3: Checkout merchant's charet");
            System.out.println("4: Save");
            System.out.println("5: Exit the game");
            try {
                int choice = scanner.nextInt();
                switch (choice) {
                    case 1:
                        Combat combat = new Combat();
                        combat.Battle(player);
                        break;
                    case 2:{ManageBestiary(player);}
                    case 3:
                        MerchantsShop(player);
                        break;
                    case 4:
                        try {
                            SaveSystem.saveGame(player);
                            System.out.println("Game saved!\n");
                            MenuPrincipal(player);
                            return;
                        } catch (IOException e) {
                            System.out.println("Error saving: " + e.getMessage());
                        }
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Please enter a number!\n");
                MenuPrincipal(player);
            }
        }
    }

}
