package game_character;

import game.GameEntity;

public abstract class GameCharacter implements GameEntity {
    private String name;
    private int maxHealth;
    private int health;
    private int strength;

    public GameCharacter (String name, int maxHealth, int strength) {
        this.name = name;
        this.maxHealth = maxHealth;
        this.health = maxHealth;
        this.strength = strength;
    }

    public String getName () {
        return this.name;
    }

    public int getHealth () {
        return this.health;
    }

    public int getMaxHealth () {
        return this.maxHealth;
    }

    public int getStrength () {
        return this.strength;
    }

    public boolean isVanquished () {
        return (this.health==0);
    }

    public void decreaseHealth (int amount) {
        if (this.health-amount>=0) {
            this.health -= amount;
        } else {
            this.health = 0;
        }
    }

    public void increaseHealth (int amount) {
        if (this.health+amount<=this.maxHealth) {
            this.health += amount;
        } else {
            this.health = maxHealth;
        }
    }

    public void attack (GameCharacter target) {
        target.decreaseHealth(this.strength);
    }

    public String attackAction () {
        return "punches";
    }

    public abstract boolean isUndead();

    public void drinkHealthPotion () {
        if (isUndead()) {
            decreaseHealth(20);
        } else {
            increaseHealth(20);
        }
    }
}
