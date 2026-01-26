public class PlantType extends Beast{
    
    PlantType(String name, String type, int maxHp, int damage) {
        super(name, "Plant", maxHp, damage);
    }

    @Override
    public void Attack(Beast target) {
        if (target.getType().equals("Water")){
            target.currentHp -= this.damage * 2;
        } else {
            target.currentHp -= this.damage;
        }
    }

}
