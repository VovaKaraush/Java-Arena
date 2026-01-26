public abstract class Beast {
    
    private String name;
    private String type;
    protected int level;
    protected int xp;
    protected int maxHp;
    protected int currentHp;
    protected int damage;

    public Beast(String name, String type, int maxHp, int damage) {
        this.name = name;
        this.type = type;
        this.level = 1;
        this.xp = 0;
        this.maxHp = maxHp;
        this.currentHp = maxHp;
        this.damage = damage;
    }

    public abstract void Attack(Beast b);

    public String getStats(){
        return name + " | Type : " + type + " | Health : " + currentHp + "hp/" + maxHp + "hp" + "\n";
    }
    
    public String getHp() {
        return currentHp + "hp/" + maxHp + "hp";
    }
    public String getName() { return name; }
    public String getType() { return type; }

}
