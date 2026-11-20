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
        availableCharacters.add(new Earth("Terra", 70, 15, 25, SpecialAbility.EARTH_ABSORB));
        availableCharacters.add(new Fire("Pyro", 80, 10, 25, SpecialAbility.FIRE_ESCAPE));
        availableCharacters.add(new Water("Coral", 65, 9, 22, SpecialAbility.HEALING_TIDE));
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
