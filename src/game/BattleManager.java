package game;

import characters.Character;
import services.CharacterService;
import services.ComputerOpponent;
import utils.CountDownService;

import java.util.Scanner;

public class BattleManager {

    public static void chooseCharacter(Scanner scanner) {
        CharacterService characterService = new CharacterService();
        characterService.createCharacters();

        System.out.println("\nChoose your character: ");
        System.out.println("\n1. Pyro • 90 HP • Fire Escape"); // ta bort hårdkodningen! skriva ut damage min/max?
        System.out.println("2. Coral • 85 HP • Healing Tide");
        System.out.println("3. Terra • 95 HP • Earth Absorb");
        System.out.println("4. Back to menu");

        int choice = readChoice(scanner, 4);
        if (choice == 4) return;

        String name = switch (choice) {
            case 1 -> "Pyro";
            case 2 -> "Coral";
            case 3 -> "Terra";
            default -> throw new IllegalStateException();
        };

        Character participant = characterService.selectCharacter(name);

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
