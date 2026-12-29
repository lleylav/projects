package room;

import game.GameEntity;

import java.util.*;

public class Room {
    private String name;
    private ArrayList<Room> accessibleRooms;
    private LinkedHashMap<String, GameEntity> map = new LinkedHashMap<String, GameEntity>();

    public Room (String name) {
        this.name = name;
        this.accessibleRooms = new ArrayList<Room>();
    }

    public ArrayList<String> getAccessibleRoomNames () {
        ArrayList<String> roomNames = new ArrayList<String>();
        for (Room rm : this.accessibleRooms) {
            roomNames.add(rm.name);
        }
        return roomNames;
    }

    public String getName () {
        return this.name;
    }

    public void addAccessibleRoom (Room room) {
        this.accessibleRooms.add(room);
    }

    public Room getAccessibleRoom (String roomName) throws Exception{
        for (Room rm : this.accessibleRooms) {
            if (rm.name.equals(roomName)) {
                return rm;
            }
        }
        throw new Exception("such room does not exist");
    }

    public static void connectRooms (Room room1, Room room2) {
        room1.addAccessibleRoom(room2);
        room2.addAccessibleRoom(room1);
    }

    public void placeInRoom (GameEntity entity) {
        map.put(entity.getName(), entity);
    }

    public GameEntity findInRoom (String name) {
        if (!map.containsKey(name)) {
            return null;
        }
        return map.get(name);
    }

    public ArrayList<String> getGameEntityNames () {
        ArrayList<String> gameEntityNames = new ArrayList<String>();
        for (String key : map.keySet()) {
            gameEntityNames.add(key);
        }
        return gameEntityNames;
    }
}

