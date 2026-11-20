package main;

import game.BattleManager;
import models.User;
import services.UserService;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        UserService userService = new UserService();

        System.out.println("\n*=*=*= Battle Arena Elements *=*=*=");
        User user = null;

        while (true) {
            System.out.println("\n1. Start New Game");
            System.out.println("2. Exit Game");
            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1" -> {
                    if (user == null) {
                        System.out.println("Enter your battle alias: ");

                        String name = scanner.nextLine().trim();
                        user = new User(name);
                        userService.addUser(user);
                        System.out.println("*=*=*=" + user.getUserName() + " has been added*=*=*=");
                    }
                        BattleManager.chooseCharacter(scanner);
                    }
                case "2" -> {
                    System.out.println("Quitting game...");
                    scanner.close();
                    return;
                }
                default -> System.out.println(
                        "Invalid choice. Enter 1 or 2.");
            }
        }
    }
}