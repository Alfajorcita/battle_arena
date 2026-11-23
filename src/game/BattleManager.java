package game;

import characters.Character;
import console.ConsolePrinter;
import services.CharacterService;
import java.util.ArrayList;
import services.ComputerOpponent;
import utils.CountDownService;

import java.util.ArrayList;
import java.util.Scanner;

    public class BattleManager {

        public static void chooseCharacter(Scanner scanner) {
            CharacterService characterService = new CharacterService();
            characterService.createCharacters();
            ArrayList<Character> characters = characterService.getAvailableCharacters();

            ConsolePrinter.printCharacterMenu(characters);

            int backOption = characters.size() + 1;
            int choice = readChoice(scanner, backOption);
            if (choice == backOption) return;

            String selectedName = characters.get(choice - 1).getName();

            Character participant = characterService.selectCharacter(selectedName);
            Character opponent = new ComputerOpponent().makeChoice(characterService);

            ConsolePrinter.printCharacterSelection(
                    participant.getName(), opponent.getName()
            );

            startGame(scanner, participant, opponent);
        }

        public static void startGame(Scanner scanner,
                                     Character participant,
                                     Character opponent) {

            ConsolePrinter.printStartBattleMenu();

            if (readChoice(scanner, 2) == 1) {
                Battle battle = new Battle(participant, opponent, scanner);
                CountDownService.countDown();
                battle.startBattle();
            }
        }

        public static int turnMenu(Scanner scanner) {
            ConsolePrinter.printTurnMenu();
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

                ConsolePrinter.printInvalidChoice(max);
            }
        }
    }