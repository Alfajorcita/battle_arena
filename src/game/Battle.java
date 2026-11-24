package game;

import characters.Character;
import console.ConsolePrinter;
import utils.SoundFX;
import java.util.Random;
import java.util.Scanner;

public class Battle {

    private Character participant;
    private Character opponent;
    private Scanner scanner;
    private String name;

    public Battle(Character participant, Character opponent, Scanner scanner, String name) {
        this.participant = participant;
        this.opponent = opponent;
        this.scanner = scanner;
        this.name = name;
    }

    public Character chooseFirstPlayer() {
        Random random = new Random();
        int randomCharacter = random.nextInt(2);

        if (randomCharacter == 0) {
            ConsolePrinter.printFirstPlayer(participant.getName());
            return participant;
        } else {
            ConsolePrinter.printFirstPlayer(opponent.getName());
            return opponent;
        }
    }

    public void startBattle() {
        Character currentPlayer = chooseFirstPlayer();
        Character defender = (currentPlayer == participant) ? opponent : participant;
        int round = 1;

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
        ConsolePrinter.printTurn(currentPlayer.getName());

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
        Character winner = participant.isAlive() ? participant : opponent;

        if (participant.isAlive()) {
            ConsolePrinter.printBattleResult(winner.getName(), name);
            SoundFX.winningSound();
        } else {
            ConsolePrinter.printBattleResult(winner.getName(), opponent.getName());
            ConsolePrinter.printGameOver();
            SoundFX.gameOverSound();
        }
    }

}




