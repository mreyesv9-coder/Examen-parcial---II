@FunctionalInterface
public interface DamageRule {
    int calculateDamage(int baseDamage, String attackerType, String defenderType);
}

