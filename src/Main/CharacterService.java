package Main;

import java.util.ArrayList;

public class CharacterService {

    private ArrayList<Character> availableCharacters;

    public CharacterService() {
        this.availableCharacters = new ArrayList<>();
    }

    public void createCharacters(){

        availableCharacters.add(new Earth("Terra", 90, 10, 15));

    }

    public ArrayList<Character> getAvailableCharacters() {
        return availableCharacters;
    }
}
