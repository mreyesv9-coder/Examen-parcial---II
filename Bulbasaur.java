import java.util.HashMap;

public class Bulbasaur extends Pokemon {

    public Bulbasaur(String name) {
        super(name, 120);
        // Bulbasaur con 120 HP base
        initializeAttacks();
    }
    public void initializeAttacks() {
        attacks = new HashMap<>();
        // Ataques de Bulbasaur
        attacks.put(1, new Attack("Placaje", 15, 95, "Normal"));
        attacks.put(2, new Attack("Látigo Cepa", 20, 90, "Planta")); // Ataque único
    }

    public void receiveDamage(int damage) {
        // Lógica del daño
        this.hp -=damage;
}
}