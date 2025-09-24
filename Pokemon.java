import java.util.Map;

// La clase abstracta Pokemon sirve como plantilla para todos los tipos de Pokemon.
public abstract  class Pokemon {

    // Atributos protegidos para que las subclases puedan acceder a ellos
    protected String name;
    protected int hp;
    protected int maxHp;
    protected Map<Integer, Attack> attacks; // Usa un Map para asociar un número de opción a cada ataque

    public Pokemon(String name, int maxHp) {
        this.name = name;
        this.maxHp = maxHp;
        this.hp = maxHp;
    }

    // Métodos abstractos que cada subclase debe implementar.
    // Esto es un ejemplo de abstracción.
    public abstract void initializeAttacks();
    public abstract void receiveDamage(int damage);

    // Getters y Setters para encapsulamiento
    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public Map<Integer, Attack> getAttacks() {
        return attacks;
    }

    public boolean isDefeated() {
        return hp<=0;
}
}