package Main;

import java.util.Scanner;
import java.util.logging.Logger;

public class GameManager {

    private static final Logger logger = Logger.getLogger(GameManager.class.getName());

    public static void chooseCharacter(Scanner scanner) {
        CharacterService characterService = new CharacterService();
        characterService.createCharacters();
        Character participant;//to save the object the user choose (Pyro, Coral or Terra)
        //Outside While to use it after character selected.

        while (true) {
            System.out.println("Choose your character:");
            System.out.println("1. Pyro • 90 HP • Fire escape");
            System.out.println("2. Coral • 85 HP • Healing Tide");
            System.out.println("3. Terra • 95 HP • Earth Absorb");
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
                    participant = characterService.selectCharacter("Pyro");
                    break;

                case 2:
                    participant = characterService.selectCharacter("Coral");
                    break;

                case 3:
                    participant = characterService.selectCharacter("Terra");
                    break;

                case 4:
                    return;

                default:
                    logger.warning("Invalid choice. Enter a number between 1 and 4.");
                    continue;
            }

            System.out.println("_______________________________________");
            System.out.println("You chose: " + participant.getName() + " " + participant.getHp() + " HP");

            ComputerOpponent computer = new ComputerOpponent();

            Character opponent = computer.makeChoice(characterService);

// Viktigt: Vi använder samma characterService som spelaren använde.
// Eftersom selectCharacter() redan har tagit bort spelarens karaktär
// kan datorn inte välja den.

            System.out.println("Computer chose: " + opponent.getName() + " " + opponent.getHp() + " HP"); // 4. Vi loggar valet med logger.info()
            System.out.println("_______________________________________");
            startGame(scanner, participant, opponent);
            return;
        }
    }


    public static void startGame(Scanner scanner,
                                 Character participant,
                                 Character opponent) { // scanner: för att läsa användarens val.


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
                    Battle battle = new Battle(participant, opponent, scanner);// scanner: gör det möjligt att läsa spelarens val.
                    battle.startBattle();
                    return; //// 3. return avslutar startGame() när striden är slut.
                // 1. new Battle(participant, opponent) skapar ett objekt av klassen Battle
// och skickar med de två karaktärerna.

// 2. battle.startBattle() anropar metoden som vi redan har programmerat
// för att starta striden.
                    // Start battle, här ska det vara metod för nedräkning "3, 2, 1 Battle Starts now!" Få in thread
                    //  Sedan metod för att hämta vem som börjar först och då börjar spelet

                case 2:
                    // Go back to menu
                    return;

                default:
                    logger.warning("Invalid choice. Enter 1 or 2.");
            }
        }
    }


    public static int turnMenu(Scanner scanner) { //vi behöver en int, inte void
        while (true) {
            System.out.println("1. Attack");
            System.out.println("2. Special ability");

            if (!scanner.hasNextInt()) {
                System.out.println("Enter 1 or 2.");
                scanner.nextLine();
                continue;
            }

            int attackChoice = scanner.nextInt();
            scanner.nextLine();

            switch (attackChoice) {
                case 1:
                    return 1; // 1 när spelaren väljer att attackera.

                case 2:
                    return 2; // 2 när spelaren väljer att använda sin specialförmåga.

                default:
                    logger.warning("Invalid choice. Enter 1 or 2.");
            }
        }
    }
}
