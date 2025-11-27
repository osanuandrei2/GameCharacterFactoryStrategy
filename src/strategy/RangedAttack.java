package strategy;

import character.GameCharacter;

public class RangedAttack implements AttackStrategy {
    private static final int BASE = 18;
    private static final int LEVEL_MULT = 4;
    private static final int STAMINA_COST = 10;

    @Override
    public int attack(GameCharacter attacker) {
        if (!attacker.consumeStamina(STAMINA_COST)) {
            System.out.println(attacker.getName() + " is too tired to shoot!");
            return 0;
        }
        int damage = BASE + attacker.getLevel() * LEVEL_MULT;
        return damage;
    }
}
