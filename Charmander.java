import java.util.HashMap;

public class Charmander extends Pokemon {

    // Constructor que llama al constructor de la clase padre (Pokemon)
    public Charmander(String name) {
        super(name, 100);
        // 100 es su HP máximo
        initializeAttacks();
    }


    public void initializeAttacks() {
        attacks = new HashMap<>();
        // Añade los ataques específicos de Charmander
        attacks.put(1, new Attack("Arañazo", 15, 95, "Normal"));
        attacks.put(2, new Attack("Ascuas", 20, 90, "Fuego"));
        // Ataque único
    }

    public void receiveDamage(int damage) {
        // Lógica del daño
        this.hp -=damage;
}
}