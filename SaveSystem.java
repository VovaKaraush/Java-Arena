import java.io.*;

public class SaveSystem {
    private static final String SAVE_FILE = "game_save.csv";

    public static void saveGame(Player player) throws IOException {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(SAVE_FILE))) {
            w.write(player.name + "," + player.gold + "," + player.potionAmount + "\n");
            for (Beast beast : player.bestiary.getBeasts()) {
                w.write(beast.getClass().getSimpleName() + "," + beast.getName() + "," + 
                        beast.getType() + "," + beast.maxHp + "," + beast.currentHp + "," + beast.damage + "\n");
            }
        }
    }

    public static Player loadGame() throws IOException {
        Player player = new Player();
        try (BufferedReader r = new BufferedReader(new FileReader(SAVE_FILE))) {
            String[] data = r.readLine().split(",");
            player.name = data[0];
            player.gold = Integer.parseInt(data[1]);
            player.potionAmount = Integer.parseInt(data[2]);
        }
        player.bestiary = new Bestiary(10);
        
        try (BufferedReader r = new BufferedReader(new FileReader(SAVE_FILE))) {
            r.readLine(); // Skip player line
            String line;
            while ((line = r.readLine()) != null) {
                String[] data = line.split(",");
                Beast beast = createBeast(data[0], data[1], data[2], Integer.parseInt(data[3]), Integer.parseInt(data[4]), Integer.parseInt(data[5]));
                player.bestiary.addBeast(beast);
            }
        }
        return player;
    }

    private static Beast createBeast(String type, String name, String beastType, int maxHp, int currentHp, int damage) {
        Beast beast = switch(type) {
            case "FireType" -> new FireType(name, beastType, maxHp, damage);
            case "WaterType" -> new WaterType(name, beastType, maxHp, damage);
            case "PlantType" -> new PlantType(name, beastType, maxHp, damage);
            default -> new FireType(name, beastType, maxHp, damage);
        };
        beast.currentHp = currentHp;
        return beast;
    }
}