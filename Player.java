public class Player {

    public String name;
    public int gold;
    public Beastiary bestiary;

    public void ChangeGold(int amount) {
        this.gold = this.gold + amount;
        System.out.println("You now have " + this.gold + " gold");
    }
    
}
