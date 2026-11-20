package services;

import characters.Character;
import characters.types.Earth;
import characters.types.Fire;
import characters.types.Water;
import characters.abilities.SpecialAbility;

import java.util.ArrayList;

public class CharacterService {

    private ArrayList<Character> availableCharacters;

    public CharacterService() {
        this.availableCharacters = new ArrayList<>();
    }

    public void createCharacters() {//kanske by byter namn
        availableCharacters.add(new Water("Coral", 85, 14, 20, SpecialAbility.HEALING_TIDE));
        availableCharacters.add(new Fire("Pyro", 75, 16, 26, SpecialAbility.FIRE_ESCAPE));
        availableCharacters.add(new Earth("Terra", 95, 12, 18, SpecialAbility.EARTH_ABSORB));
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
