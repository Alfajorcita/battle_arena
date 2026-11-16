package Main;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import java.util.logging.Logger;

public class GameManager {
    ArrayList<Character> characterList = new ArrayList<>();
    static Random random = new Random();
    private static final Logger logger = Logger.getLogger(GameManager.class.getName());

    public static void chooseCharacter(Scanner scanner) {
        CharacterService characterService = new CharacterService();
        characterService.createCharacters();

        while (true) {
            System.out.println("Choose your character:");
            System.out.println("1. Pyro • 90 HP • Fireball");
            System.out.println("2. Coral • 85 HP • Healing Tide");
            System.out.println("3. Terra • 95 HP • Defend");
            System.out.println("4. Back to menu");

            if (!scanner.hasNextInt()) {
                System.out.println("Enter a number between 1 and 4.");
                scanner.nextLine();
                return;
            }

            int charChoice = scanner.nextInt();
            scanner.nextLine();
            String charName;

            switch (charChoice) {
                case 1:
                    charName = "Pyro";
                  //  characterService.getCharacter(0); <-- Behöver metod i characterService för att hämta karaktär
                    logger.info("You chose: " + charName);

                    startGame(scanner);
                    //Pyro
                    return;
                case 2:
                    charName = "Coral Tideweaver";
                 //   characterService.getCharacter(1); <-- Behöver metod i characterService för att hämta karaktär
                    logger.info("You chose: " + charName);

                    startGame(scanner);
                    //Coral
                    return;
                case 3:
                    charName = "Terra Stonebreaker";
                  //  characterService.getCharacter(2); <--  Behöver metod i characterService för att hämta karaktär
                    logger.info("You chose: " + charName);
                    startGame(scanner);
                    //Terra
                    return;
                case 4: // Tillbaka till huvudmenyn?
                    return;
                default:
                    logger.warning("Invalid choice. Enter a number between 1 and 4.");
            }


        }
    }


    public static void startGame(Scanner scanner) {
        while (true) {
            System.out.println("1. Start Battle");
            System.out.println("2. Go back to menu");

            if (!scanner.hasNextInt()) {
                System.out.println("Choose your move. Enter 1 or 2.");
                scanner.nextLine();
                return;
            }

            int menuChoice = scanner.nextInt();
            scanner.nextLine();

            switch (menuChoice) {
                case 1:
                    // Start battle, här ska det vara metod för nedräkning "3, 2, 1 Battle Starts now!" Få in thread
                    //  Sedan metod för att hämta vem som börjar först och då börjar spelet

                    return;

                case 2:
                    // Go back to menu
                    return;

                default:
                    logger.warning("Invalid choice. Enter 1 or 2.");
            }
        }
    }


    public static void turnMenu(Scanner scanner) {
        while (true) {
            System.out.println("1. Attack");
            System.out.println("2. Special ability");

            if (!scanner.hasNextInt()) {
                System.out.println("Enter 1 or 2.");
                scanner.nextLine();
                return;
            }

            int attackChoice = scanner.nextInt();
            scanner.nextLine();

            switch (attackChoice) {
                case 1:
                    // Anropa den vanliga attacken här.
                    return;

                case 2:
                    // Anropa specialförmågan här.
                    return;

                default:
                    logger.warning("Invalid choice. Enter 1 or 2.");
            }
        }
    }

}




