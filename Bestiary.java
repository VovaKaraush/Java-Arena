import java.util.ArrayList;
import java.util.List;

public class Bestiary {

    private List<Beast> beasts;
    private int maxSize;

    public Bestiary(int maxSize) {
        this.maxSize = 10;
        this.beasts = new ArrayList<>();
    }

    public List<Beast> getBeasts() {
        return beasts;
    }
    
    public Beast getBeast(int i){
        return beasts.get(i);
    }

    public boolean addBeast(Beast b) {
        if (beasts.size() >= maxSize) {
            System.out.println("Bestiary is full! Cannot add " + b.getName());
            return false;
        }
        beasts.add(b);
        System.out.println("\n" + b.getName() + " added to your Bestiary.\n");
        return true;
    }

    public Beast removeBeast(int index) {
        if (index < 0 || index >= beasts.size()) {
            System.out.println("Invalid index.");
            return null;
        }
        return beasts.remove(index);
    }

    public void listBeasts() {
        if (beasts.isEmpty()) {
            System.out.println("\nYour Bestiary is empty.\n");
            return;
        }
        System.out.println("\n=== Your Bestiary ===\n");
        for (int i = 0; i < beasts.size(); i++){
            System.out.println(i+1 + ": " + beasts.get(i).getStats());
        }
    }

    public String capacity(){
        return "capacity : " + beasts.size() + "/" + maxSize;
    }

}
