package game;
import game_character.GameCharacter;
import game_character.monster.*;
import game_character.player_character.*;
import item.Item;
import room.Room;

import java.io.*;
import java.nio.file.NoSuchFileException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class GameLoader {
    public static GameData loadGameData (File file) throws IOException {
        GameData gd = new GameData();
        try (Scanner lineSc = new Scanner(file)) {
            while (lineSc.hasNextLine()) {
                String line = lineSc.nextLine();
                Scanner sc = new Scanner(line);
                if (!sc.hasNext()) {
                    continue;
                }
                String word = sc.next();
                if (word.equals("ROOM")) {
                    helperRoom(sc, gd);
                } else if (word.equals("CONNECT")) {
                    helperConnect(sc, gd);
                } else if (word.equals("LEADS_TO")) {
                    helperLeadsTo(sc, gd);
                } else if (word.equals("FIGHTER") || word.equals("MAGE") || word.equals("VAMPIRE") ||
                        word.equals("SKELETON") || word.equals("SLIME")) {
                    helperCharacter(sc, gd, word);
                } else if (word.equals("ITEM")) {
                    helperItem(sc, gd);
                } else {
                    throw new IOException("Incorrect file format");
                }
            }
        } catch (NoSuchElementException e) {
            throw new IOException("Incorrect file format");
        }
        return gd;
    }

    private static String removeUnderscores (String name) {
        return name.replace('_', ' ');

    }

    private static void helperCheckEndLine (Scanner sc) throws IOException {
        if (sc.hasNext()) {
            throw new IOException("Incorrect file format");
        }
    }

    private static Room helperLookup (GameData gd, String name) throws IOException {
        Room room = gd.getRoom(name);
        if (room==null) {
            throw new IOException("Incorrect file format");
        }
        return room;
    }

    private static void helperRoom (Scanner sc, GameData gd) throws IOException {
        String name = removeUnderscores(sc.next());
        helperCheckEndLine(sc);
        gd.addRoom(new Room(name));
    }

    private static void helperConnect (Scanner sc, GameData gd) throws IOException {
        String name1 = removeUnderscores(sc.next());
        String name2 = removeUnderscores(sc.next());
        helperCheckEndLine(sc);
        Room room1 = helperLookup(gd, name1);
        Room room2 = helperLookup(gd, name2);
        Room.connectRooms(room1, room2);
    }

    private static void helperLeadsTo (Scanner sc, GameData gd) throws IOException{
        String name1 = removeUnderscores(sc.next());
        String name2 = removeUnderscores(sc.next());
        helperCheckEndLine(sc);
        Room room1 = helperLookup(gd, name1);
        Room room2 = helperLookup(gd, name2);
        room1.addAccessibleRoom(room2);
    }

    private static void helperCharacter (Scanner sc, GameData gd, String characterType) throws IOException{
        String characterName = removeUnderscores(sc.next());
        String roomName = removeUnderscores(sc.next());
        helperCheckEndLine(sc);
        GameCharacter gc = null;
        if (characterType.equals("FIGHTER")) {
            gc = new Fighter(characterName);
        } else if (characterType.equals("MAGE")) {
            gc = new Mage(characterName);
        } else if (characterType.equals("VAMPIRE")) {
            gc = new Vampire(characterName);
        } else if (characterType.equals("SKELETON")) {
            gc = new Skeleton(characterName);
        } else if (characterType.equals("SLIME")) {
            gc = new Slime(characterName);
        } else {
            throw new IOException("Incorrect file format");
        }
        Room room = helperLookup(gd, roomName);
        room.placeInRoom(gc);
        gd.addCharacter(gc);
    }

    private static void helperItem (Scanner sc, GameData gd) throws IOException{
        String nameItem = removeUnderscores(sc.next());
        String nameRoom = removeUnderscores(sc.next());
        helperCheckEndLine(sc);
        Item item = new Item(nameItem);
        Room room = helperLookup(gd, nameRoom);
        room.placeInRoom(item);
        gd.addItem(item);
    }
}
