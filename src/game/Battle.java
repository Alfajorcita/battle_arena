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

    public Battle(Character participant, Character opponent, Scanner scanner) {
        this.participant = participant;
        this.opponent = opponent;
        this.scanner = scanner;
    }

    public Character chooseFirstPlayer() {

        Random random = new Random();
        int randomCharacter = random.nextInt(2);

        if (randomCharacter == 0) {
            ConsolePrinter.printFirstPlayer(participant.getName());
            return participant;
        } else {
            ConsolePrinter.printFirstPlayer("Computer");
            return opponent;
        }
    }

    public void startBattle() {

        Character currentPlayer = chooseFirstPlayer();
        int round = 1;

        while (participant.isAlive() && opponent.isAlive()) {

            ConsolePrinter.printRound(round);

            for (int turn = 0; turn < 2; turn++) {

                Character defender =
                        (currentPlayer == participant) ? opponent : participant;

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

                if (!defender.isAlive()) {
                    break;
                }

                currentPlayer = defender;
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

        Character winner = participant.isAlive() ? participant : opponent;

        ConsolePrinter.printBattleResult(winner.getName());

        if (!participant.isAlive()) {
            ConsolePrinter.printGameOver();
            SoundFX.gameOverSound();
        } else {
            SoundFX.winningSound();
        }
    }
}





