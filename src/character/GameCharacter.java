package character;

import strategy.AttackStrategy;

public abstract class GameCharacter {
    private final String name;
    private AttackStrategy attackStrategy;

    private int level = 1;
    private int experience = 0;

    private int health;
    private int maxHealth;

    private int stamina;
    private int mana;

    public GameCharacter(String name, AttackStrategy attackStrategy, int health, int stamina, int mana) {
        this.name = name;
        this.attackStrategy = attackStrategy;
        this.health = health;
        this.maxHealth = health;
        this.stamina = stamina;
        this.mana = mana;
    }

    public void attack(GameCharacter target) {
        int damage = attackStrategy.attack(this);
        System.out.println(name + " attacks " + target.getName() + " for " + damage + " damage!");
        target.takeDamage(damage);
    }

    public synchronized void takeDamage(int amount) {
        if (amount <= 0) return;
        health -= amount;
        if (health < 0) health = 0;
        System.out.println(name + " now has " + health + "/" + maxHealth + " HP");
    }

    public synchronized void heal(int amount) {
        if (amount <= 0) return;
        health += amount;
        if (health > maxHealth) health = maxHealth;
        System.out.println(name + " heals " + amount + " HP!");
    }
    // level up
    public synchronized void gainExperience(int xp) {
        if (xp <= 0) return;
        experience += xp;
        System.out.println(name + " gains " + xp + " XP!");
        while (experience >= level * 100) {
            experience -= level * 100;
            level++;
            maxHealth += 20;
            health = maxHealth;
            System.out.println(name + " leveled up to level " + level + "!");
        }
    }

    // -set strategy-
    public void setAttackStrategy(AttackStrategy newStrategy) {
        this.attackStrategy = newStrategy;
        System.out.println(name + " has changed attack strategy!");
    }

    public String getName() {
        return name;
    }

    public synchronized int getLevel() {
        return level;
    }

    public synchronized int getHealth() {
        return health;
    }

    public synchronized int getMaxHealth() {
        return maxHealth;
    }

    public synchronized int getStamina() {
        return stamina;
    }

    public synchronized int getMana() {
        return mana;
    }

    public synchronized boolean consumeStamina(int amount) {
        if (amount <= 0) return true;
        if (stamina < amount) return false;
        stamina -= amount;
        return true;
    }


    public synchronized boolean consumeMana(int amount) {
        if (amount <= 0) return true;
        if (mana < amount) return false;
        mana -= amount;
        return true;
    }

    public synchronized void restoreStamina(int amount) {
        if (amount <= 0) return;
        stamina += amount;
    }

    public synchronized void restoreMana(int amount) {
        if (amount <= 0) return;
        mana += amount;
    }

    // -display helper-
    public void printStats() {
        System.out.println("[" + name + "] LVL " + getLevel() +
                " | HP: " + getHealth() + "/" + getMaxHealth() +
                " | STA: " + getStamina() +
                " | MANA: " + getMana() +
                " | EXP: " + experience);
    }
}
