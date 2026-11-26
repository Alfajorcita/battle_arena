package game;

import characters.Character;
import console.ConsolePrinter;
import utils.SoundFX;
import java.util.Random;
import java.util.Scanner;
import services.ComputerOpponent;

public class Battle {

    private Character participant;
    private ComputerOpponent computer;
    private Scanner scanner;
    private String name;
    private int round = 1;
    private Character winner;

    public Battle(Character participant, ComputerOpponent computer, Scanner scanner, String name) {
        this.participant = participant;
        this.computer = computer;
        this.scanner = scanner;
        this.name = name;
    }

    public Character getWinner() {
        return winner;
    }

    public Character getParticipant() {
        return participant;
    }

    public Character getOpponent() {
        return computer.getCharacter();
    }

    public String getName() {
        return name;
    }

    public int getRound() {
        return round - 1;
        // - 1 för att round++ är i slutet av loopen i startBattle vilket blir en runda för mycket som resultat
    }

    public String  getComputerName() {
        return computer.getName();
    }

    public Character chooseFirstPlayer() {
        Random random = new Random();
        int randomCharacter = random.nextInt(2);
        Character opponent = computer.getCharacter();
        if (randomCharacter == 0) {
            ConsolePrinter.printFirstPlayer(participant.getName());
            return participant;
        } else {
            ConsolePrinter.printFirstPlayer(opponent.getName());
            return opponent;
        }
    }

    public void startBattle() {
        Character opponent = computer.getCharacter();
        Character currentPlayer = chooseFirstPlayer();
        Character defender = (currentPlayer == participant) ? opponent : participant;

        while (participant.isAlive() && opponent.isAlive()) {

            ConsolePrinter.printRound(round);
            playTurn(currentPlayer, defender);

            if (defender.isAlive()) {
                playTurn(defender, currentPlayer);
            }

            ConsolePrinter.printLine();
            ConsolePrinter.printCurrentHp(
                    participant.getName(), participant.getHp()
            );
            ConsolePrinter.printCurrentHp(
                    opponent.getName(), opponent.getHp()
            );

            round++;
        }
        finishBattle();
    }

    public void playTurn(Character currentPlayer, Character defender) {
        String turnName = (currentPlayer == participant) ? name : computer.getName();
        ConsolePrinter.printTurn(turnName);

        int choice = (currentPlayer == participant)
                ? BattleManager.turnMenu(scanner)
                : new Random().nextInt(1, 3);

        if (choice == 1) {
            ConsolePrinter.printAttackChoice(currentPlayer.getName());

            int hpBefore = defender.getHp();
            int damage = currentPlayer.attack();

            defender.takeDamage(damage);

            int actualDamage = hpBefore - defender.getHp();

            currentPlayer.attackPrint(actualDamage);

        } else if (choice == 2) {

            ConsolePrinter.printSpecialChoice(currentPlayer.getName());
            currentPlayer.specialAbility();
        }
    }

    public void finishBattle() {
        Character opponent = computer.getCharacter();
        Character winner = participant.isAlive() ? participant : opponent;

        if (participant.isAlive()) {
            ConsolePrinter.printBattleResult(winner.getName(), name);
            this.winner = participant;  // om användaren vinner sparas den som winnerName
            SoundFX.winningSound();
        } else {
            ConsolePrinter.printBattleResult(winner.getName(), computer.getName());
            ConsolePrinter.printGameOver();
            this.winner = opponent;  // om computer vinner sparas den som winnerName
            SoundFX.gameOverSound();
        }
    }

    public void sendResultToServer() {  //Lägga in slutet av startbattle Så det skickas vidare till client när spelet är slut?
        String winner = participant.isAlive() ? getName() : getComputerName();

        String matchResult = matchResult(
                getName(),
                getParticipant().getName(),
                getComputerName(),
                getOpponent().getName(),
                winner,
                getRound());

        // Anropa Clientmetod med matchresultatet så att klienten skickar det till servern.
    }

    public static String matchResult(String playerName,String characterName,
                                     String computerName, String computerCharacter,
                                     String winner, int round ) {

        return playerName + " (" + characterName + ") vs "
                + computerName + " (" + computerCharacter + ")"
                + " | Winner: " + winner
                + " | Rounds: " + round;
    }
}




