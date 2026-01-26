public class PlantType extends Beast{
    
    PlantType(String name, String type, int maxHp, int damage) {
        super(name, "Plant", maxHp, damage);
    }

    @Override
    public void Attack(Beast target) {
        switch (target.getType()) {
            case "Water":
                target.currentHp -= this.damage * 2;
            default:
                target.currentHp -= this.damage;
        }
    }

}
