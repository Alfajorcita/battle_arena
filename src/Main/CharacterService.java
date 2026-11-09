package Main;

import java.util.ArrayList;

public class CharacterService {

    ArrayList <Character> characterList = new ArrayList<>();

    public void createCharacters(){

        characterList.add(new Earth("Terra Stonebreaker", 90, 10, 15));

    }


}
