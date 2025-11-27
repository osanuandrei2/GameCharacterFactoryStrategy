package strategy;

import character.GameCharacter;

public class MagicAttack implements AttackStrategy {
    private static final int BASE = 30;
    private static final int LEVEL_MULT = 8;
    private static final int MANA_COST = 20;

    @Override
    public int attack(GameCharacter attacker) {
        if (!attacker.consumeMana(MANA_COST)) {
            System.out.println(attacker.getName() + " doesn’t have enough mana!");
            return 0;
        }
        int damage = BASE + attacker.getLevel() * LEVEL_MULT;
        return damage;
    }
}
