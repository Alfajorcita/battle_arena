package Main;

import java.util.ArrayList;

public class CharacterService {

    private ArrayList<Character> availableCharacters;

    public CharacterService() {
        this.availableCharacters = new ArrayList<>();
    }

    public void createCharacters(){//kanske by byter namn
        availableCharacters.add(new Earth("Terra", 90, 10, 15));
        availableCharacters.add(new Fire("Pyro", 100, 5,15));
        availableCharacters.add(new Water("Coral", 85, 4,12));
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
