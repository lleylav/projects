package game;

import game_character.GameCharacter;
import item.Item;
import room.Room;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

public class GameData {
    private LinkedHashMap<String, Room> rooms = new LinkedHashMap<String, Room>();
    private LinkedHashMap<String, GameCharacter> characters = new LinkedHashMap<String, GameCharacter>();
    private LinkedHashMap<String, Item> items = new LinkedHashMap<String, Item>();

    public void addRoom (Room room) {
        rooms.put(room.getName(), room);
    }

    public Room getRoom (String name) {
        return rooms.get(name);
    }

    public List<String> getRoomNames () {
        List<String> roomNames = new ArrayList<String>();
        for (String key : rooms.keySet()) {
            roomNames.add(key);
        }
        return roomNames;
    }

    public void addCharacter (GameCharacter character) {
        characters.put(character.getName(), character);
    }

    public GameCharacter getCharacter(String name) {
        return characters.get(name);
    }

    public List<String> getCharacterNames() {
        List<String> characterNames = new ArrayList<String>();
        for (String key : characters.keySet()) {
            characterNames.add(key);
        }
        return characterNames;
    }

    public void addItem (Item item) {
        items.put(item.getName(), item);
    }

    public Item getItem(String name) {
        return items.get(name);
    }

    public List<String> getItemNames() {
        List<String> itemNames = new ArrayList<String>();
        for (String key : items.keySet()) {
            itemNames.add(key);
        }
        return itemNames;
    }
}
