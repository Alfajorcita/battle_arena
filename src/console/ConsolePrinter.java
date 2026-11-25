package console;

import java.util.ArrayList;
import java.util.List;

import game.Battle;
import services.CharacterService;
import characters.Character;
import services.ComputerOpponent;

public class ConsolePrinter {

    private static final String RED = "\u001B[31m";
    private static final String RESET = "\u001B[0m";

    public static String printSeparator() {
        return "*=*=*=";
    }

    public static void printWelcome() {
        System.out.println(printSeparator() + "Battle Arena Elements" + printSeparator());
    }

    public static void printMainMenu() {
        System.out.println("\n1. Start New Game");
        System.out.println("2. Show Match History");
        System.out.println("3. Exit Game");
    }

    public static void printAliasPrompt() {
        System.out.println("Enter your battle alias: ");
    }

    public static String defaultName(){
        return "Player 1";
    }

    public static void dividingLine() {
        System.out.println("------------------------------------");
    }

    public static void printGoodbye() {
        System.out.println("Quitting game...");
    }

    public static void printInvalidChoice() {
        System.out.println("Invalid choice. Enter 1 or 2.");
    }

    public static void printCharacterMenu(ArrayList<Character> characters) {

        System.out.println("\nChoose your character: ");
        for (int i = 0; i < characters.size(); i++) {
            Character character = characters.get(i);
            System.out.println((i + 1) + ". " + character.getName() +
                    " • " + character.getHp() + " HP" +
                    " • Damage: " + character.getMinDamage() + "-" + character.getMaxDamage() +
                    " • " + character.getAbility());
        }
        int backOption = characters.size() + 1;
        System.out.println(backOption + ". Back to menu");
    }

    public static void printCharacterSelection(String participantName, String opponentName) {
        printLine();
        System.out.println("You chose: " + participantName);
        System.out.println("Computer chose: " + opponentName);
        printLine();
    }

    public static void printStartBattleMenu() {
        System.out.println("1. Start Battle");
        System.out.println("2. Go back to menu");

    }

    public static void printTurnMenu() {
        System.out.println("1. Attack");
        System.out.println("2. Special ability");
    }

    public static void printInvalidChoice(int max) {
        System.out.println("Invalid choice. Enter 1 to " + max + ".");
    }

    public static void printLine() {
        System.out.println("─".repeat(40));
    }

    public static void printGameOver() {
        System.out.println(RED + "Game over! Try again!" + RESET);
    }

    public static void printUserAdded(String name) {
            System.out.println( printSeparator() + name  + " has been added" + printSeparator());
    }

    public static void printFirstPlayer(String name) {
        System.out.println(name + " starts!");
    }

    public static void printRound(int round) {
        printLine();
        System.out.println("ROUND " + round);
    }

    public static void printTurn(String name) {
        System.out.println("\n--- " + name + "'s turn ---");
    }

    public static void printAttackChoice(String name) {
        System.out.println(name + " chose Attack");
    }

    public static void printSpecialChoice(String name) {
        System.out.println(name + " chose Specialability");
    }

    public static void printCurrentHp(String name, int hp) {
        System.out.println(name + " current HP: " + hp);
    }

    public static void printBattleResult(String winner, String name) {
        printLine();
        System.out.println(RED + "\n--- Battle has ended ---" + RESET);
        System.out.println("*=*=* " + name +
                " wins the battle with " + winner + "! *=*=*");
    }


    public static void printMatchHistory(List<Battle> matches) {

    if (matches == null || matches.isEmpty()) {
        System.out.println(RED + "No matches found!" + RESET);
        return;
    }

    printLine();
        System.out.println(printSeparator() + " Match History " + printSeparator());

        for (int i = 0; i < matches.size(); i++) {
            Battle battleRound = matches.get(i);

            boolean playerWon = battleRound.getWinner() == battleRound.getParticipant();  // kollar om matchens vinnare är samma objekt som spelarens karaktär
            String playerBadge = playerWon ? "WINNER" : ""; // om playerWon är true/false visar den winner eller tomt
            String opponentBadge = !playerWon ? "WINNER" : ""; // samma som ovan med opponent

            String matchHeader = "MATCH " + (i + 1);
            String roundsText = battleRound.getRound() + " ROUNDS"; // hämtar antalet rundor
            String playerInfo = battleRound.getName() + " (" + battleRound.getParticipant().getName() + ")";
            String opponentInfo = battleRound.getComputerName() + " (" + battleRound.getOpponent().getName() + ")";

            System.out.printf("%n%-32s %10s%n", matchHeader, roundsText); // skriver ut första raden, 32 tecken bred, rounds 10 tecken bred
            System.out.println("-------------------------------------------");
            System.out.printf("%-12s %-20s %9s%n", "Player:", playerInfo, playerBadge); // skriver ut spelarens rad i tre kolumner
            System.out.printf("%-12s %-20s %9s%n", "Opponent:", opponentInfo, opponentBadge);
        }
        printLine();


    }







}


