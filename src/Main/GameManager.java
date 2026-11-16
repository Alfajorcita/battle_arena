package Main;

import java.util.Scanner;

public class GameManager {

    public static void chooseCharacter(Scanner scanner) {
        CharacterService characterService = new CharacterService();
        characterService.createCharacters();
        Character participant;

        while (true) {
            System.out.println("Choose your character:");
            System.out.println("1. Pyro • 90 HP • Fireball");
            System.out.println("2. Coral • 85 HP • Healing Tide");
            System.out.println("3. Terra • 95 HP • Defend");
            System.out.println("4. Back to menu");

            if (!scanner.hasNextInt()) {
                System.out.println("Enter a number between 1 and 4.");
                scanner.nextLine();
                continue;  // Börjar om while-loopen och visar menyn igen.

            }

            int charChoice = scanner.nextInt();
            scanner.nextLine();
            String characterName;  // Sparar namnet på vaalda karaktären

            switch (charChoice) {
                case 1:  //Skapa en metod för detta?
                    participant = characterService.getAvailableCharacters().remove(1);
                    //Hämtar karaktär i listan utifrån index samt tar bort från listan, blir låst till användare. Karaktär sparas i participant
                    // datorn har resterande karaktärer kvar att välja mellan.
                    characterName = participant.getName();

                    //Pyro
                    break;
                case 2:
                    participant = characterService.getAvailableCharacters().remove(2);
                    characterName = participant.getName();

                    //Coral
                    break;
                case 3:
                    participant = characterService.getAvailableCharacters().remove(0);
                    characterName = participant.getName();

                    //Terra
                    break;
                case 4: // Programmet fortsätter där metoden anropades.

                    return;
                default:
                    System.out.println("Invalid choice. Choose 1, 2, 3, or 4.");
                    continue;
                    //Börjar om while-loop
            }

            System.out.println("You chose: " + characterName);

            // Skapar objektet som hanterar datorns karaktärsval.
            ComputerOpponent computer = new ComputerOpponent();

            /* Skickar in samma characterService som spelaren använde,
            makeChoice väljer slumpmässigt bland återstående karaktärer,
            tar bort den valda karaktären från listan och returnerar den. Datorns karaktär sparas i opponent.

             */

            Character opponent = computer.makeChoice(characterService);
            System.out.println("Computer chose: " + opponent.getName());

            startGame(scanner, participant, opponent);
            return;

        }

    }


    public static void startGame(Scanner scanner, Character participant,
                                 Character opponent) {
        while (true) {
            System.out.println("1. Start Battle");
            System.out.println("2. Go back to menu");

            if (!scanner.hasNextInt()) {
                System.out.println("Choose your move. Enter 1 or 2.");
                scanner.nextLine();
                continue;
            }

            int menuChoice = scanner.nextInt();
            scanner.nextLine();

            switch (menuChoice) {
                case 1:
                    // Start battle, här ska det vara metod för nedräkning "3, 2, 1 Battle Starts now!" Få in thread
                    //  Sedan metod för att slumpmässigt välja vem som börjar först och därefter metod för spelarens tur

                    return;

                case 2:
                   // Avslutar startGame och går tillbaka till huvudmenyn
                    continue;

                default:
                    System.out.println("Invalid choice. Choose 1 or 2.");
            }
        }
    }


    /* Flytta till annan klass?

    public static void turnMenu(Scanner scanner) {
        while (true) {
            System.out.println("1. Attack");
            System.out.println("2. Special ability");

            if (!scanner.hasNextInt()) {
                System.out.println("Enter a number between 1 and 2.");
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
                    System.out.println("Invalid choice. Enter a number between 1 and 2.");
            }
        }
    }

     */

}




