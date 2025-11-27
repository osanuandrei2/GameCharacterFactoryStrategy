package character;

import strategy.AttackStrategy;

public class Warrior extends GameCharacter {
    public Warrior(String name, AttackStrategy attackStrategy) {
        super(name, attackStrategy, 180, 120, 20);
    }
}
