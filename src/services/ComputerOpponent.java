package services;

import characters.Character;

import java.util.Random;

public class ComputerOpponent {

    private Character character;
    private Random random;
    private String name = "Computer";

    public ComputerOpponent() {
        this.random = new Random();
    }

    public Character makeChoice(CharacterService
                                        characterService) {

        var available = characterService.getAvailableCharacters();

        if (available.isEmpty()) {
            throw new IllegalStateException("There is no more characters to chose!");
        }

        int randomIndex = random.nextInt(available.size());
        this.character = available.remove(randomIndex);
        return this.character;
    }

    public Character getCharacter() {
        return character;
    }

    public String getName() {
        return name;
    }
}
