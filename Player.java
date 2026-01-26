public class Player {

    public String name;
    public int gold;
    public int potionAmount;
    public Bestiary bestiary;
    public int activeBeast;

    public void ChangeGold(int amount) {
        this.gold = this.gold + amount;
        System.out.println("You now have " + this.gold + " gold");
    }

    public Beast GetActiveBeast() {
        return bestiary.getBeast(activeBeast);
    }

    public int getPotions(){
        return this.potionAmount;
    }
    
}
