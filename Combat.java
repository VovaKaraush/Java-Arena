import java.util.InputMismatchException;
import java.util.Scanner;

public class Combat {
    
    private final Scanner scanner = new Scanner(System.in);
    protected Beast fighter;

    public Combat(){
        this.fighter = createRandomEnemyBeast();
    }
    
    public Beast createRandomEnemyBeast() {
        int randomType = (int)(Math.random() * 3) + 1;
        int randomStats = (int)(Math.random() * 5) + 1; // Vary stats slightly
        
        switch(randomType) {
            case 1:
                return new FireType("Pyro Butcher " + randomStats, "Fire", 45 + randomStats * 2, 8 + randomStats);
            case 2:
                return new WaterType("Drowning Whip " + randomStats, "Water", 50 + randomStats * 2, 6 + randomStats);
            case 3:
                return new PlantType("Rotbloom " + randomStats, "Plant", 40 + randomStats * 2, 10 + randomStats);
            default:
                return new FireType("Pyro Butcher " + randomStats, "Fire", 45 + randomStats * 2, 8 + randomStats);
        }
    }

    public void Battle(Player player) {
        while (true) {
            Beast ennemyBeast = createRandomEnemyBeast();
            Beast userBeast = player.GetActiveBeast();
            System.out.println("You are fighting against : " + ennemyBeast.getName());
            System.out.println("You are using : " + userBeast.getName());
            System.out.println("1: Attack");
            System.out.println("2: Escape");
            try {
                int resp = scanner.nextInt();
                switch (resp) {
                    case 1:
                        System.out.println("Your Beast " + userBeast.getName() + " Attacks the enemy Beast" + ennemyBeast.getName());
                        userBeast.Attack(ennemyBeast);
                        System.out.println("Ennemy Beast : " + ennemyBeast.getStats());
                        System.out.println("Your Beast : " + userBeast.getStats());
                        System.out.println("The ennemy beast attacks you!");
                        System.out.println("press ENTER to continue");
                        scanner.nextLine();
                        ennemyBeast.Attack(userBeast);
                        System.out.println("Your Beast : " + userBeast.getStats());
                    case 2:
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Input a number please");
            }
        }
    }

}
