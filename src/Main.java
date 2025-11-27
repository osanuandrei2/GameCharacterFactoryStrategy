import character.GameCharacter;
import factory.CharacterFactory;
import factory.CharacterType;
import strategy.MagicAttack;

public class Main {
    public static void main(String[] args) {

        GameCharacter warrior = CharacterFactory.createCharacter(CharacterType.WARRIOR, "Andrei");
        GameCharacter mage = CharacterFactory.createCharacter(CharacterType.MAGE, "Gandalf");

        System.out.println("\n_INITIAL STATS_");
        warrior.printStats();
        mage.printStats();

        System.out.println("\n_BATTLE STARTS_");
        warrior.attack(mage);
        mage.attack(warrior);

        System.out.println("\nAndrei CHANGES STRATEGY");
        warrior.setAttackStrategy(new MagicAttack());
        warrior.attack(mage);

        System.out.println("\n--- LEVELING UP ---");
        warrior.gainExperience(120);
        warrior.printStats();

        System.out.println("\n--- HEALING ---");
        mage.heal(30);
        mage.printStats();
    }
}
