public class Attack {

    private String name;
    private int baseDamage;
    private int accuracy;

    // La precisión del 0 a 100
    private String type;
    // Por ejemplo: "fuego", "agua", etc.

    public Attack(String name, int baseDamage, int accuracy, String type) {
        this.name = name;
        this.baseDamage = baseDamage;
        this.accuracy = accuracy;
        this.type = type;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getBaseDamage() {
        return baseDamage;
    }

    public int getAccuracy() {
        return accuracy;
    }

    public String getType() {
        return type;
}
}