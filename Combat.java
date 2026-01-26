import java.util.InputMismatchException;
import java.util.Scanner;

public class Combat {
    
    private final Scanner scanner = new Scanner(System.in);
    protected Beast fighter;

    public Combat() {
        this.fighter = createRandomEnemyBeast();
    }
    
    public Beast createRandomEnemyBeast() {
        int randomType = (int)(Math.random() * 3) + 1;
        int randomStats = (int)(Math.random() * 5) + 1; // Vary stats slightly
        
        switch(randomType) {
            case 1:
                return new FireType("Pyro Butcher", "Fire", 45 + randomStats * 2, 8 + randomStats);
            case 2:
                return new WaterType("Drowning Whip", "Water", 50 + randomStats * 2, 6 + randomStats);
            case 3:
                return new PlantType("Rotbloom", "Plant", 40 + randomStats * 2, 10 + randomStats);
            default:
                return new FireType("Pyro Butcher", "Fire", 45 + randomStats * 2, 8 + randomStats);
        }
    }

    public void Battle(Player player) {
        Beast enemyBeast = createRandomEnemyBeast();
        Beast userBeast = player.GetActiveBeast();
        
        // !!!!!!!!!!POUR LE PROF!!!!!!!!!!
        // ce systeme a ete fait a moitié avec ia, les commentaires y ont étés rajoutes car cela etait demandé dans la prompte de l'ia
        
        System.out.println("\n=============== BATTLE START ===============");
        System.out.println("Enemy: " + enemyBeast.getName() + " (HP: " + enemyBeast.currentHp + ")");
        System.out.println("Your Beast: " + userBeast.getName() + " (HP: " + userBeast.currentHp + ")\n");
        
        // Battle loop continues until someone wins or player escapes
        while (!userBeast.ko && !enemyBeast.ko) {
            displayBattleMenu();
            
            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline
                
                switch (choice) {
                    case 1:
                        // ATTACK: Player's beast attacks enemy
                        handleAttack(userBeast, enemyBeast);
                        
                        // Check if enemy is defeated
                        if (enemyBeast.isKo()) {
                            handleVictory(player, userBeast);
                            return;
                        }
                        
                        // Enemy counter-attacks
                        System.out.println("\n[Enemy Turn]");
                        handleAttack(enemyBeast, userBeast);
                        
                        // Check if player's beast is defeated
                        if (userBeast.isKo()) {
                            handleDefeat(userBeast);
                            return;
                        }
                        break;
                        
                    case 2:
                        // SWITCH BEAST: Let player choose a different beast
                        Beast newBeast = selectNewBeast(player, userBeast);
                        if (newBeast != null) {
                            userBeast = newBeast;
                            player.activeBeast = player.bestiary.getBeasts().indexOf(newBeast);
                            System.out.println("\nYou switched to " + userBeast.getName() + "!\n");
                        }
                        break;
                    case 3:
                        userBeast.currentHp += 30;
                        player.potionAmount -= 1;
                        System.out.println("You used a potion on " + userBeast.getName() + ". Current HP : " + userBeast.getHp());
                        break;
                    case 4:
                        // ESCAPE: Exit the battle and return to menu
                        System.out.println("\nYou escaped from the battle!\n");
                        return;
                        
                    default:
                        System.out.println("Invalid choice! Please enter 1, 2, or 3.\n");
                }
                
            } catch (InputMismatchException e) {
                scanner.nextLine(); // Clear invalid input
                System.out.println("Invalid input! Please enter a number.\n");
            }
        }
    }
    
    // IMPROVEMENT 1: Separate method for battle menu display
    // WHY: Reduces code duplication and makes menu changes easier
    private void displayBattleMenu() {
        System.out.println("=====================================");
        System.out.println("1: Attack");
        System.out.println("2: Switch Beast");
        System.out.println("3: Use potion on current Beast");
        System.out.println("4: Escape");
        System.out.println("=====================================\n");
    }
    
    // IMPROVEMENT 2: Separate method for attack logic
    // WHY: Makes attack handling cleaner and easier to modify damage mechanics
    private void handleAttack(Beast attacker, Beast defender) {
        System.out.println(attacker.getName() + " attacks " + defender.getName() + "!");
        attacker.Attack(defender);
        System.out.println(defender.getName() + " HP: " + defender.currentHp + "/" + defender.maxHp);
    }
    
    // IMPROVEMENT 3: Beast selection with validation
    // WHY: Allows players to switch beasts mid-battle and only shows alive beasts
    private Beast selectNewBeast(Player player, Beast currentBeast) {
        while (true) {
            player.bestiary.listBeasts();
            System.out.println("Enter the number of the beast to switch to (0 to cancel):");
            
            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline
                
                if (choice == 0) {
                    return null; // Cancel selection
                }
                
                Beast selected = player.bestiary.getBeast(choice - 1); // Convert to 0-indexed
                
                if (selected == currentBeast) {
                    System.out.println("That's already your active beast!\n");
                    continue;
                }
                
                if (selected.isKo()) {
                    System.out.println("That beast is knocked out! Choose another.\n");
                    continue;
                }
                
                return selected;
                
            } catch (IndexOutOfBoundsException e) {
                System.out.println("Invalid beast number!\n");
            } catch (InputMismatchException e) {
                scanner.nextLine(); // Clear invalid input
                System.out.println("Please enter a valid number.\n");
            }
        }
    }
    
    // IMPROVEMENT 4: Victory handling with rewards
    // WHY: Gives players progression and motivation to win battles
    private void handleVictory(Player player, Beast victor) {
        int goldReward = 50 + (int)(Math.random() * 50); // 50-100 gold
        player.ChangeGold(goldReward);
        
        System.out.println("\n=============== VICTORY ===============");
        System.out.println("Your " + victor.getName() + " won the battle!");
        System.out.println("Reward: " + goldReward + " gold");
        System.out.println("========================================\n");
    }
    
    // IMPROVEMENT 5: Defeat handling
    // WHY: Properly ends battle when player loses, heals beast for next battle
    private void handleDefeat(Beast defeatedBeast) {
        System.out.println("\n=============== DEFEAT ===============");
        System.out.println("Your " + defeatedBeast.getName() + " was knocked out!");
        System.out.println("You lost the battle...");
        System.out.println("=====================================\n");
        
        // Heal the beast when returning to menu (optional)
        defeatedBeast.currentHp = defeatedBeast.maxHp;
    }

}
