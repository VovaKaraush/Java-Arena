public class FireType extends Beast{

    FireType(String name, String type, int maxHp, int damage) {
        super(name, "Fire", maxHp, damage);
    }

    @Override
    public void Attack(Beast target) {
        if (target.getType().equals("Plant")){
            target.currentHp -= this.damage * 2;
        } else {
            target.currentHp -= this.damage;
        }
    }

}