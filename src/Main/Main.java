package Main;

import java.util.Scanner;
import java.util.logging.Logger;

public class Main {

    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {

            Scanner scanner = new Scanner(System.in);
            UserService userService = new UserService();

            while (true) {
                System.out.println("\n--- Game name ---");
                System.out.println("1. Enter your battle alias");
                System.out.println("2. Choose your character");
                System.out.println("3. Quit game");

                if (!scanner.hasNextInt()) {
                    logger.warning("Invalid choice. Enter a number between 1 and 3. ");
                    scanner.nextLine();
                    continue;
                }

                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:  //Ändra om sedan till en metod och ska kopplas ihop med loggar + client/service/matchhistorik
                        System.out.print("Enter your battle alias: ");
                        String name = scanner.nextLine();

                        User user = new User(name);
                        userService.addUser(user);

                        logger.info(user.getUserName() + " has been added.");
                        break;

                    case 2:
                        GameManager.chooseCharacter(scanner);  //Koppla ihop med battle alias

                        break;

                    case 3:
                        logger.info("Quitting game...");
                        scanner.close();
                        return;

                    default:
                        logger.warning("Invalid choice. Enter a number between 1 and 3. ");
                }
            }
        }
    }

