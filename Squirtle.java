import java.util.HashMap;

public class Squirtle extends Pokemon {

    public Squirtle(String name) {
        super(name, 110); // Squirtle con 110 HP base
        initializeAttacks();
    }

    @Override
    public void initializeAttacks() {
        attacks = new HashMap<>();
        // Ataques de Squirtle
        attacks.put(1, new Attack("Placaje", 15, 95, "Normal"));
        attacks.put(2, new Attack("Pistola Agua", 25, 90, "Agua")); // Ataque único
    }

    @Override
    public void receiveDamage(int damage) {
        // Lógica de daño, sin modificadores de tipo por ahora
        this.hp -=damage;
}
}