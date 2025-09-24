import java.util.Random;
import java.util.Scanner;
import exceptions.AttackMissedException;
import exceptions.InvalidChoiceException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Game {

    private final Scanner scanner = new Scanner(System.in);
    private final Random random = new Random();

    // Listado para almacenar el historial de daño
    private final List<Integer> damageLog = new ArrayList<>();

    // Interfaz funcional para calcular el daño
    private final DamageRule damageRule = (baseDamage, attackerType, defenderType) -> {
        // Lógica simple para bonificación de tipo. Puedes expandirla.
        if (attackerType.equals("Fuego") && defenderType.equals("Planta")) {
            return (int) (baseDamage * 1.5);
        }
        return baseDamage;
    };

    public static void main(String[] args) {
        new Game().startGame();
    }

    public void startGame() {
        System.out.println("¡Bienvenido al minijuego de Pokémon!");
        System.out.print("Ingresa tu nombre: ");
        String playerName = scanner.nextLine();
        System.out.println("Hola, " + playerName + "!\n");

        Pokemon playerPokemon = selectPokemon();
        Pokemon cpuPokemon = selectCpuPokemon(playerPokemon);

        System.out.println("¡Tu oponente es " + cpuPokemon.getName() + "!");

        //  Bucle para la Batalla
        while (!playerPokemon.isDefeated() && !cpuPokemon.isDefeated()) {
            playerTurn(playerPokemon, cpuPokemon);
            if (cpuPokemon.isDefeated()) break;

            cpuTurn(cpuPokemon, playerPokemon);
        }

        // Mostrar el siguiente ganador y su resumen.
        System.out.println("\n La batalla ha terminado");
        if (playerPokemon.isDefeated()) {
            System.out.println("¡" + cpuPokemon.getName() + " ha ganado!");
        } else if (cpuPokemon.isDefeated()) {
            System.out.println("¡Has ganado, " + playerName + "!");
        } else {
            System.out.println("¡Ha sido un empate!");
        }

        showBattleSummary();
    }

    private Pokemon selectPokemon() {
        while (true) {
            try {
                System.out.println("Selecciona tu Pokémon inicial:");
                System.out.println("1. Charmander");
                System.out.println("2. Squirtle");
                System.out.println("3. Bulbasaur");
                System.out.println("4. Pikachu");
                System.out.print("Opción: ");

                int choice = scanner.nextInt();
                if (choice < 1 || choice > 4) {
                    throw new InvalidChoiceException("Opción no válida. Ingresa un número entre 1 y 4.");
                }
                scanner.nextLine();

                switch (choice) {
                    case 1: return new Charmander("Charmander");
                    case 2: return new Squirtle("Squirtle");
                    case 3: return new Bulbasaur("Bulbasaur");
                    case 4: return new Pikachu("Pikachu");
                }
            } catch (InvalidChoiceException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private Pokemon selectCpuPokemon(Pokemon playerPokemon) {
        List<Pokemon> availablePokemon = List.of(
                new Charmander("Charmander"),
                new Squirtle("Squirtle"),
                new Bulbasaur("Bulbasaur"),
                new Pikachu("Pikachu")
        );

        // Seleccionar un Pokémon de la CPU al azar, asegurándose de que no sea el mismo que el jugador
        Pokemon cpuPokemon = availablePokemon.get(random.nextInt(availablePokemon.size()));
        while (cpuPokemon.getName().equals(playerPokemon.getName())) {
            cpuPokemon = availablePokemon.get(random.nextInt(availablePokemon.size()));
        }
        return cpuPokemon;
    }

    private void playerTurn(Pokemon player, Pokemon cpu) {
        System.out.println("\nTurno de " + player.getName() + " ---");
        System.out.println("HP de " + player.getName() + ": " + player.getHp() + " | HP de " + cpu.getName() + ": " + cpu.getHp());
        System.out.println("Tus ataques:");

        // Mostrar tus ataques usando Streams
        player.getAttacks().entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(entry -> {
                    Attack attack = entry.getValue();
                    System.out.println(entry.getKey() + ". " + attack.getName() + " (Daño: " + attack.getBaseDamage() + ", Precisión: " + attack.getAccuracy() + "%)");
                });

        try {
            System.out.print("Elige un ataque: ");
            int choice = scanner.nextInt();
            Attack chosenAttack = player.getAttacks().get(choice);

            if (chosenAttack == null) {
                throw new InvalidChoiceException("El ataque elegido no existe.");
            }

            // Lógica de precisión
            if (random.nextInt(100) > chosenAttack.getAccuracy()) {
                throw new AttackMissedException(player.getName() + " falló su ataque.");
            }

            int damage = damageRule.calculateDamage(chosenAttack.getBaseDamage(), chosenAttack.getType(), "Normal"); // Simplificado
            cpu.receiveDamage(damage);
            damageLog.add(damage);
            System.out.println("¡" + player.getName() + " usó " + chosenAttack.getName() + "!");
            System.out.println("¡Infligió " + damage + " de daño!");

        } catch (InvalidChoiceException | AttackMissedException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            scanner.nextLine();
        }
    }

    private void cpuTurn(Pokemon cpu, Pokemon player) {
        System.out.println("\nTurno de la CPU (" + cpu.getName() + ")");
        System.out.println("HP de " + player.getName() + ": " + player.getHp() + " | HP de " + cpu.getName() + ": " + cpu.getHp());

        //elige un ataque al azar
        int cpuChoice = random.nextInt(cpu.getAttacks().size()) + 1;
        Attack cpuAttack = cpu.getAttacks().get(cpuChoice);

        try {
            if (random.nextInt(100) > cpuAttack.getAccuracy()) {
                throw new AttackMissedException(cpu.getName() + " falló su ataque.");
            }

            int damage = damageRule.calculateDamage(cpuAttack.getBaseDamage(), cpuAttack.getType(), "Normal");
            player.receiveDamage(damage);
            System.out.println("¡" + cpu.getName() + " usó " + cpuAttack.getName() + "!");
            System.out.println("¡Infligió " + damage + " de daño!");

        } catch (AttackMissedException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void showBattleSummary() {
        // Estadísticas con Streams
        if (damageLog.isEmpty()) {
            System.out.println("No se registraron daños durante la batalla.");
            return;
        }

        System.out.println("\n Resumen de la Batalla");

        // Total de daño infligido
        int totalDamage = damageLog.stream().mapToInt(Integer::intValue).sum();
        System.out.println("Total de daño infligido: " marjori reyes+ totalDamage);

        // Promedio de daño
        double averageDamage = damageLog.stream().mapToInt(Integer::intValue).average().orElse(0.0);
        System.out.printf("Daño promedio por golpe: %.2f\n", averageDamage);

        // Top 3 golpes más fuertes
        List<Integer> top3Hits = damageLog.stream()
                .sorted((d1, d2) -> Integer.compare(d2, d1))
                .limit(3)
                .collect(Collectors.toList());

        System.out.println("Top 3 golpes más fuertes: " + top3Hits);
}
}