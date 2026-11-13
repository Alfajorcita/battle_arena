package Main;

import java.util.Random;

public class ComputerOpponent {

    private Character character;
    private Random random;

    public ComputerOpponent() {
        this.random = new Random();
    }

    public Character makeChoice(CharacterService characterService) {

        var available = characterService.getAvailableCharacters();

        if (available.isEmpty()) {
            throw new IllegalStateException("Det finns inga karaktärer kvar att välja!");
        }

        int randomIndex = random.nextInt(available.size()); // tar fram en random index från storleken på listan

        this.character = available.remove(randomIndex); // hämtar och tar bort karaktären från listan så den är "låst" till datorn

        return this.character;
    }

    public Character getCharacter() {
        return character;
    }

//
}
