import java.util.ArrayList;
import java.util.List;

public class Beastiary {

    private List<Beast> beasts;
    private int maxSize;

    public Beastiary(int maxSize) {
        this.maxSize = 10;
        this.beasts = new ArrayList<>();
    }

    public boolean addPokemon(Beast b) {
        if (beasts.size() >= maxSize) {
            System.out.println("Beastiary is full! Cannot add " + b.getName());
            return false;
        }
        beasts.add(b);
        System.out.println(b.getName() + " added to your Beastiary.");
        return true;
    }

    public Beast removePokemon(int index) {
        if (index < 0 || index >= beasts.size()) {
            System.out.println("Invalid index.");
            return null;
        }
        return beasts.remove(index);
    }

    public void listBeasts() {
        if (beasts.isEmpty()) {
            System.out.println("Your Beastiary is empty.");
            return;
        }
        System.out.println("=== Your Beastiary ===");
        for (int i = 0; i < beasts.size(); i++){
            System.out.println(i + ": " + beasts.get(i));
        }
    }

    public String capacity(){
        return "capacity : " + beasts.size() + "/" + maxSize;
    }
}
