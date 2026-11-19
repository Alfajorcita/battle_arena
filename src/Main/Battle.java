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
        User user = new User(participant.getName());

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

        while (participant.isAlive() && opponent.isAlive()) {

            Character defender;

            if (currentPlayer == participant) {
                defender = opponent;
            } else {
                defender = participant;
            }

            int choice;

            if (currentPlayer == participant) {
                choice = GameManager.turnMenu(scanner);
            } else {
                choice = new Random().nextInt(1, 3);
            }

            if (choice == 1) {
                int hpBefore = defender.getHp();
                int damage = currentPlayer.attack();
                defender.takeDamage(damage);

                int actualDamage = hpBefore - defender.getHp();

                System.out.println(currentPlayer.getName()
                        + " causes " + actualDamage
                        + " damage. " + defender.getName()
                        + " has " + defender.getHp() + " HP left.");

            } else if (choice == 2) {

                currentPlayer.specialAbility();
            }

            if (!defender.isAlive()) {
                break;
            }

            currentPlayer = defender;
        }
        System.out.println("\n---Battle has ended---");
        System.out.println("*=*=*" + currentPlayer.getName() + " wins the battle! *=*=*");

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








