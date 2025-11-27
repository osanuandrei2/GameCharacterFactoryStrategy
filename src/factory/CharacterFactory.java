package factory;

import character.*;
import strategy.*;

public class CharacterFactory {
    // create character dinamically calling constructor for each case
    public static GameCharacter createCharacter(CharacterType type, String name) {
        return switch (type) {
            case WARRIOR -> new Warrior(name, new MeleeAttack());
            case MAGE    -> new Mage(name, new MagicAttack());
            case ARCHER  -> new Archer(name, new RangedAttack());
        };
    }
}
