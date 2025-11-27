package character;

import strategy.AttackStrategy;

public class Mage extends GameCharacter {
    public Mage(String name, AttackStrategy attackStrategy) {
        super(name, attackStrategy, 50, 50, 200);
    }
}
