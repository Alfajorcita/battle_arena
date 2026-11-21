package game;

import characters.Character;
import console.ConsolePrinter;
import services.CharacterService;
import services.ComputerOpponent;
import utils.CountDownService;

import java.util.Scanner;

    public class BattleManager {

        public static void chooseCharacter(Scanner scanner) {
            CharacterService characterService = new CharacterService();
            characterService.createCharacters();

            ConsolePrinter.printCharacterMenu();

            int choice = readChoice(scanner, 4);
            if (choice == 4) return;

            String name = switch (choice) {
                case 1 -> "Pyro";
                case 2 -> "Coral";
                case 3 -> "Terra";
                default -> throw new IllegalStateException();
            };

            Character participant = characterService.selectCharacter(name);
            Character opponent =
                    new ComputerOpponent().makeChoice(characterService);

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