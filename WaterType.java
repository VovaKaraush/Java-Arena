public class WaterType extends Beast{
    
    WaterType(String name, String type, int maxHp, int damage) {
        super(name, "Plant", maxHp, damage);
    }

    @Override
    public void Attack(Beast target) {
        if (target.getType().equals("Fire")){
            target.currentHp -= this.damage * 2;
        } else {
            target.currentHp -= this.damage;
        }
    }

}
