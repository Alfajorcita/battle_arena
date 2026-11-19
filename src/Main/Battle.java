package Main;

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
            System.out.println( participant.getName() +  " starts!" );
            return participant;
        } else {
            System.out.println("Computer starts!");
            return opponent;
        }
    }

    public void startBattle() {

        Character currentPlayer = chooseFirstPlayer();
        int round = 1;

        while (participant.isAlive() && opponent.isAlive()) {
            System.out.println("____________________________________________________________________");
            System.out.println("ROUND " + round);

            for (int turn = 0; turn < 2; turn++) {
                Character defender = (currentPlayer == participant) ? opponent : participant;
                System.out.println("\n--- " + currentPlayer.getName() + "'s turn ---");
                int choice = (currentPlayer == participant) ? GameManager.turnMenu(scanner) : new Random().nextInt(1, 3);

                if (choice == 1) {
                    System.out.println(currentPlayer.getName() + " chose Attack");
                    int hpBefore = defender.getHp();
                    int damage = currentPlayer.attack();
                    defender.takeDamage(damage);
                    int actualDamage = hpBefore - defender.getHp();

                    currentPlayer.attackPrint(actualDamage);
                } else if (choice == 2) {
                    System.out.println(currentPlayer.getName() + " chose Specialability");
                    currentPlayer.specialAbility();
                }

                if (!defender.isAlive()) {
                    break;
                }
                currentPlayer = defender;
            }

            // Skriv ut bådas HP i slutet av rundan
            System.out.println("____________________________________________________________________");
            System.out.println(participant.getName() + " current HP: " + participant.getHp());
            System.out.println(opponent.getName() + " current HP: " + opponent.getHp());
            round++;
        }

        System.out.println("____________________________________________________________________");
        System.out.println("\n---Battle has ended---");
        System.out.println("*=*=* " + currentPlayer.getName() + " wins the battle! *=*=*");

        if (!participant.isAlive()) {
            System.out.println("Game over! Try again!");
            SoundFX sound_FX = new SoundFX();
            SoundFX.gameOverSound();
        } else {
            SoundFX sound_FX = new SoundFX();
            SoundFX.winningSound();
        }
    }
}








