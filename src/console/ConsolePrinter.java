package console;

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
        System.out.println("2. Exit Game");
    }

    public static void printAliasPrompt() {
        System.out.println("Enter your battle alias: ");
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

    public static void printCharacterMenu() {
        System.out.println("\nChoose your character: ");
        System.out.println("\n1. Pyro • 90 HP • Fire Escape");
        System.out.println("2. Coral • 85 HP • Healing Tide");
        System.out.println("3. Terra • 95 HP • Earth Absorb");
        System.out.println("4. Back to menu");
    }

    public static void printCharacterSelection( String participant, String opponent) {
        printLine();
        System.out.println("You chose: " + participant);
        System.out.println("Computer chose: " + opponent);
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

    public static void printBattleResult(String winner, String user) {
        printLine();
        System.out.println("\n--- Battle has ended ---");
        System.out.println(
                "*=*=* " + winner + " wins the battle! *=*=*"
        );
    }


    }



