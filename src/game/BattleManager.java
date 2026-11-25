package game;

import characters.Character;
import console.ConsolePrinter;
import services.CharacterService;
import java.util.ArrayList;
import services.ComputerOpponent;
import utils.CountDownService;

import java.util.List;
import java.util.Scanner;

    public class BattleManager {

       private static  List<Battle> matches  = new ArrayList<>();

        public static List<Battle> getMatches() {
            return matches;
        }

        public static void chooseCharacter(Scanner scanner, String name) {
            CharacterService characterService = new CharacterService();
            characterService.createCharacters();
            ArrayList<Character> characters = characterService.getAvailableCharacters();

            ConsolePrinter.printCharacterMenu(characters);

            int backOption = characters.size() + 1;
            int choice = readChoice(scanner, backOption);
            if (choice == backOption) return;

            String selectedName = characters.get(choice - 1).getName();

            Character participant = characterService.selectCharacter(selectedName);

            ComputerOpponent computer = new ComputerOpponent();
            computer.makeChoice(characterService);

            ConsolePrinter.printCharacterSelection(
                    participant.getName(), computer.getCharacter().getName()
            );

            startGame(scanner, participant, computer, name);
        }

        public static void startGame(Scanner scanner,
                                     Character participant,
                                     ComputerOpponent computer,
                                     String name) {

            ConsolePrinter.printStartBattleMenu();

            if (readChoice(scanner, 2) == 1) {
                Battle battle = new Battle(participant, computer, scanner, name);
                CountDownService.countDown();
                battle.startBattle();
                matches.add(battle);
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