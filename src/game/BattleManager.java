package game;

import characters.Character;
import services.CharacterService;
import services.ComputerOpponent;
import utils.CountDownService;
import java.util.ArrayList;
import java.util.Scanner;

public class BattleManager {

    public static void chooseCharacter(Scanner scanner) {
        CharacterService characterService = new CharacterService();
        characterService.createCharacters();

        ArrayList<Character> characters = characterService.getAvailableCharacters();

        System.out.println("\nChoose your character: ");
        for (int i = 0; i < characters.size(); i++) {
            Character character = characters.get(i);
            System.out.println((i + 1) + ". " + character.getName() +
                    " • " + character.getHp() + " HP" +
                    " • Damage: " + character.getMinDamage() + "-" + character.getMaxDamage() +
                    " • " + character.getAbility());
        }
        int backOption = characters.size() + 1;
        System.out.println(backOption + ". Back to menu");

        int choice = readChoice(scanner, backOption);
        if (choice == backOption) return;

        String selectedName = characters.get(choice - 1).getName();

        Character participant = characterService.selectCharacter(selectedName);

        Character opponent = new ComputerOpponent().makeChoice(characterService);

        System.out.println("─".repeat(40));
        System.out.println("You chose: " + participant.getName());
        System.out.println("Computer chose: " + opponent.getName());
        System.out.println("─".repeat(40));


        startGame(scanner, participant, opponent);
    }

    public static void startGame(Scanner scanner,
                                 Character participant,
                                 Character opponent) {

        System.out.println("1. Start Battle");
        System.out.println("2. Go back to menu");

        if (readChoice(scanner, 2) == 1) {
            Battle battle = new Battle(participant, opponent, scanner);
            CountDownService.countDown();  //countdown 321 battle starts now!
            battle.startBattle();
        }
    }

    public static int turnMenu(Scanner scanner) {
        System.out.println("1. Attack");
        System.out.println("2. Special ability");

        return readChoice(scanner, 2);
    }

    private static int readChoice(Scanner scanner, int max) {
        while (true) {
            String input = scanner.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);
                if (choice >= 1 && choice <= max) {
                    return choice;
                }
            } catch (NumberFormatException e) {

            }
            System.out.println("Invalid choice. Enter 1 to " + max + ".");
        }
    }
}
