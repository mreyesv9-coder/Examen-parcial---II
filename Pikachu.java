import java.util.HashMap;

public class Pikachu extends Pokemon {

    public Pikachu(String name) {
        super(name, 90); // Pikachu con 90 HP base
        initializeAttacks();
    }


    public void initializeAttacks() {
        attacks = new HashMap<>();
        // Ataques de Pikachu
        attacks.put(1, new Attack("Impactrueno", 25, 95, "Electrico"));
        attacks.put(2, new Attack("Ataque Rápido", 10, 100, "Normal"));
        // Ataque único
    }


    public void receiveDamage(int damage) {
        // Lógica de daño
        this.hp -=damage;
}
}