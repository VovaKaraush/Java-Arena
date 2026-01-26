public class FireType extends Beast{

    FireType(String name, String type, int maxHp, int damage) {
        super(name, "Fire", maxHp, damage);
    }

    @Override
    public void Attack(Beast target) {
        switch (target.getType()) {
            case "Plant", "Water":
                target.currentHp -= this.damage * 2;
            default:
                target.currentHp -= this.damage;
        }
    }

}