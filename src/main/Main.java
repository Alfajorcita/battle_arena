package main;

import console.ConsolePrinter;
import game.BattleManager;
import models.User;
import services.UserService;

import java.util.Scanner;


public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        UserService userService = new UserService();

        ConsolePrinter.printWelcome();
        User user = null;

        while (true) {

            ConsolePrinter.printMainMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1" -> {
                    if (user == null) {
                        ConsolePrinter.printAliasPrompt();
                        String name = scanner.nextLine().trim();

                        if (name.isEmpty()) {
                            name = ConsolePrinter.defaultName();
                        }
                        user = new User(name);

                        userService.addUser(user);
                        ConsolePrinter.printUserAdded(user.getUserName());
                    }

                    BattleManager.chooseCharacterAndStartGame(scanner, user.getUserName());
                }

                case "2" -> {
                    ConsolePrinter.printMatchHistory(BattleManager.getMatches());
                }


                case "3" -> {
                    ConsolePrinter.printGoodbye();
                    scanner.close();
                    return;
                }

                default -> ConsolePrinter.printInvalidChoice(3);
            }
        }
    }
}