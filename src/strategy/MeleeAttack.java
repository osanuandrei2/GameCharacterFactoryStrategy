package strategy;

import character.GameCharacter;

public class MeleeAttack implements AttackStrategy {
    private static final int BASE = 20;
    private static final int LEVEL_MULT = 5;
    private static final int STAMINA_COST = 15;

    @Override
    public int attack(GameCharacter attacker) {
        if (!attacker.consumeStamina(STAMINA_COST)) {
            System.out.println(attacker.getName() + " is too tired to perform a melee attack!");
            return 0;
        }
        int damage = BASE + attacker.getLevel() * LEVEL_MULT;
        return damage;
    }
}
