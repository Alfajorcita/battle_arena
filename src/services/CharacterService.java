package services;

import characters.Character;
import characters.types.Earth;
import characters.types.Fire;
import characters.types.Water;

import java.util.ArrayList;
import java.util.List;

public class CharacterService {

    private final ArrayList<Character> availableCharacters;

    public CharacterService() {
        this.availableCharacters = new ArrayList<>();
    }

    public void createCharacters() {
        availableCharacters.clear();

        availableCharacters.add(new Earth("Terra", 85, 14, 20));
        availableCharacters.add(new Fire("Pyro", 75, 16, 26));
        availableCharacters.add(new Water("Coral", 95, 12, 18));
    }

    public ArrayList<Character> getAvailableCharacters() {
        return availableCharacters;
    }

    public Character selectCharacter(String name) {

        for (Character character : availableCharacters) {
            if (character.getName().equalsIgnoreCase(name)) {
                availableCharacters.remove(character);
                return character;
            }
        }

        return null;
    }
}
