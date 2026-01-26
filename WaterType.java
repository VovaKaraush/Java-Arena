public class WaterType extends Beast{
    
    WaterType(String name, String type, int maxHp, int damage) {
        super(name, "Water", maxHp, damage);
    }

    @Override
    public void Attack(Beast target) {
        switch (target.getType()) {
            case "Fire":
                target.currentHp -= this.damage * 2;
            default:
                target.currentHp -= this.damage;
        }
    }

}
