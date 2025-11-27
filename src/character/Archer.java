package character;

import strategy.AttackStrategy;

public class Archer extends GameCharacter {
    public Archer(String name, AttackStrategy attackStrategy) {
        super(name, attackStrategy, 60, 100, 100);
    }
}
