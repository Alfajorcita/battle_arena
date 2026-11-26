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

        private static final List<MatchResult> matches = new ArrayList<>();

        public static List<MatchResult>  getMatches() {
            return matches;
        }

        public static void chooseCharacterAndStartGame(Scanner scanner, String name) {
            CharacterService characterService = new CharacterService();
            characterService.createCharacters();
            ArrayList<Character> characters = characterService.getAvailableCharacters();

            ConsolePrinter.printCharacterMenu(characters);

            int backOption = characters.size() + 1;
            int choice = readValidChoice(scanner, backOption);
            if (choice == backOption) return;

            String selectedName = characters.get(choice - 1).getName();

            Character participant = characterService.selectCharacter(selectedName);

            ComputerOpponent computer = new ComputerOpponent();
            computer.makeChoice(characterService);

            ConsolePrinter.printCharacterSelection(
                    participant.getName(), computer.getCharacter().getName()
            );

            prepareAndStartBattle(scanner, participant, computer, name);
        }

        public static void prepareAndStartBattle(Scanner scanner,
                                                 Character participant,
                                                 ComputerOpponent computer,
                                                 String name) {

            ConsolePrinter.printStartBattleMenu();

            if (readValidChoice(scanner, 2) == 1) {
                Battle battle = new Battle(participant, computer, scanner, name);
                CountDownService.countDown();
                battle.startBattle();
                matches.add(battle.getResult());
            }
        }

        public static int readTurnChoice(Scanner scanner) {
            ConsolePrinter.printTurnMenu();
            return readValidChoice(scanner, 2);
        }

        private static int readValidChoice(Scanner scanner, int max) {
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