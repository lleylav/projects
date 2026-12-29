package game_character.player_character;

import game_character.GameCharacter;

public class Mage extends PlayerCharacter{
    private int magic;
    public Mage (String name) {
        super(name, 35, 2);
        this.magic = 20;
    }

    public int getMagic () {
        return this.magic;
    }

    @Override
    public void attack (GameCharacter target) {
        int health = target.getHealth();
        if (target.getHealth()<=getMagic()) {
            target.decreaseHealth(health);
            this.magic -= health;
        } else {
            target.decreaseHealth(getMagic());
            this.magic = 0;
        }
    }

    @Override
    public String attackAction () {
        return "casts magic on";
    }
}
